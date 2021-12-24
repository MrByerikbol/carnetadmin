package com.banqtech.service.bay;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.dto.bay.SalaryCalculationDetailDTO;
import com.banqtech.dto.bay.UserSalaryDTO;
import com.banqtech.model.bay.UserSalaryCalculation;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.core.BanqtechCoreService;
@Service 
public class GluerSalaryCalculationService {
	private static Logger logger = LogManager.getLogger(GluerSalaryCalculationService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionTemplate transactionTemplate;
	@PersistenceContext
    EntityManager em ;
	@Autowired
	SimpleDateFormat defaultDateFormat;
	@Autowired
	SalaryCalculationService salaryCalculationService;
	
	//begining of the salary calculation
	List<Double> totalPvhSalary = null;
	boolean confirmUpdate = true;
	public boolean updateUsersParticularWork(UserSalaryDTO userSalary,long dbCalcId) {
		totalPvhSalary = new ArrayList<Double>();
		
		userSalary.getSalaryDetails().forEach(sd->{
			
			List<Map<String,Object>> confirms = 
					calculateTotalSalaryOfCurrentListOfCurrentUser(sd,userSalary.getUserId());
			
			boolean confirmUpdated=updateParticularWorkConfirms(confirms, userSalary,sd.getSalaryType(),dbCalcId);
			
			if(!confirmUpdated) {
				//System.out.println("shuud roll back hiih nuhtsul burdeed bhad ");
				confirmUpdate=false;
				return;
			}
		});
		return confirmUpdate;
	} 
	
	boolean particularWorkConfirmResult = true;
	
	public boolean updateParticularWorkConfirms (
			List<Map<String,Object>> workConfirms,UserSalaryDTO userSalary,int salaryType,long dbCalcId) {
		
		transactionTemplate.execute(new TransactionCallbackWithoutResult() {
			@SuppressWarnings("unchecked")
			@Override
			protected void doInTransactionWithoutResult(TransactionStatus status) {
				try {
					String currentCalcDate =defaultDateFormat.format(new Date());
					long userId = userSalary.getUserId();
					String calcBeginDate = userSalary.getCalcBeginDate();
					String calcEndDate = userSalary.getCalcEndDate();
					workConfirms.parallelStream().forEach(a->{
						long anyId = Long.valueOf(a.get("anyId").toString());
						double unitCalculationCost = Double.valueOf(a.get("unitCalculationCost").toString()); 
						double assignedSalaryForCurrentConfirm = Double.valueOf(a.get("assignedSalary").toString());
						String anyWorkUpdateQuery = " update bay_anywork_confirm set"
								+ " assigned_salary= ? ,"
								+ " unit_calculation_cost=?, "
								+ " is_calculation_confirmed= ?, "
								+ " user_id= ?, "
								+ " calc_id= ?, "
								+ " calc_date= ?,"
								+ " calc_begin_date= ?,"
								+ " calc_end_date= ?"
								+ " where any_id = ? ";
						totalPvhSalary.add(assignedSalaryForCurrentConfirm);
							
						// hiisen ajliin huls n tootsogdson gseniig confirm hiij bna
						jdbcTemplate.update(anyWorkUpdateQuery,
								new Object[] 
								{
									assignedSalaryForCurrentConfirm,
									unitCalculationCost,
									1,
									userId,
									dbCalcId,
									currentCalcDate,
									calcBeginDate,
									calcEndDate,
									anyId
								});
					});
				}
				catch(Exception e) {
					logger.error("tuhain zuseltiin confirmuudiig update hiih uyed alda  garlaa "+e.getMessage());
					e.printStackTrace();
					particularWorkConfirmResult=false;
					return;
				}
			}
		});
		return particularWorkConfirmResult;
	}
	
	
	
	
	boolean listWorkSalaryCalculation=true;
	public boolean calculateGluerSalary(UserSalaryDTO userSalary) {
		
		System.out.println(" = = = pvh gluer salary calculation started = = =");
		transactionTemplate.execute(new TransactionCallbackWithoutResult() {
			@SuppressWarnings("unchecked")
			@Override
			protected void doInTransactionWithoutResult(TransactionStatus status) {
				try {
					
					final long calculationId = userSalary.getCalcId();
					double byCash=userSalary.getByCash();
					double byCard=userSalary.getByCard();
					double bonusSalary=userSalary.getBonusSalary() ; // avsan bonus
					String bonusDescription = userSalary.getBonusDescription();
					double taxSalary = userSalary.getTaxSalary();
					String taxDescription = userSalary.getTaxDescription();
					long userId =userSalary.getUserId();
					//torguulich gsen avch bgaa tsalin gsen ug
					double currentAssignedSalary = (byCash+byCard)+taxSalary;
					
					String calcBeginDate = userSalary.getCalcBeginDate();
					String calcEndDate = userSalary.getCalcEndDate();
					
					UserSalaryCalculation newCalc=null;
					if(calculationId==0) {
						newCalc= new UserSalaryCalculation();
					}
					else {
						String hql = "from UserSalaryCalculation where calculationId=?0";
						newCalc=(UserSalaryCalculation)coreService.getCurrentById(hql, calculationId);
						
					}
					
					newCalc.setByCard(newCalc.getByCard()+byCard);
					newCalc.setByCash(newCalc.getByCash()+byCash);
					newCalc.setBonusSalary(newCalc.getBonusSalary()+bonusSalary);
					if(newCalc.getBonusDescription()!=null && bonusDescription!=null && !bonusDescription.isEmpty()) {
						newCalc.setBonusDescription(newCalc.getBonusDescription()+"bbsep"+bonusDescription);
					}
					else {
						newCalc.setBonusDescription(newCalc.getBonusDescription());
					}
					newCalc.setTaxSalary(newCalc.getTaxSalary()+taxSalary);
					if(newCalc.getTaxDescription()!=null && taxDescription!=null && !taxDescription.isEmpty()) {
						newCalc.setTaxDescription(newCalc.getTaxDescription()+"bbsep"+taxDescription);
					}
					else {
						newCalc.setTaxDescription(newCalc.getTaxDescription());
					}
					newCalc.setCurrentAssignedSalary(newCalc.getCurrentAssignedSalary()+currentAssignedSalary);
					
					newCalc.setUserId(String.valueOf(userId));
					newCalc.setCalcBeginDate(defaultDateFormat.parse(calcBeginDate));
					newCalc.setCalcEndDate(defaultDateFormat.parse(calcEndDate));
					
					if(userSalary.getSalaryDetails().size()>0) {
						if(calculationId==0)//the new object will created
							em.persist(newCalc);
					}
					final long dbCalcId=newCalc.getCalculationId();
					double totalSalary=0;
					
					boolean partiularWorkUpdated
						=updateUsersParticularWork(userSalary,dbCalcId);
					if(!partiularWorkUpdated) {
						System.out.println(" tuhain naasan ajliig zasah uyed aldaa garlaa ");
						status.setRollbackOnly();
						return ;
					}
					if(totalPvhSalary.size()>0)
						totalSalary=totalPvhSalary.parallelStream().mapToDouble(Double::valueOf).sum();
					if(userSalary.getSalaryDetails().size()>0) {
						//avah yostoi niit tsalin
						double totalAssignedSalary = (totalSalary+bonusSalary)-taxSalary;
						
						//uldegdel
						double currentBalance = 0;
						if((byCard+byCash)<totalAssignedSalary) {
							currentBalance=totalAssignedSalary-(byCard+byCash);
						}	
						newCalc.setPvhSalarySum(totalSalary);
						newCalc.setTotalAssignedSalary(totalAssignedSalary);
						newCalc.setCurrentBalance(currentBalance);
						System.out.println("totalPvhSalary "+totalSalary+" ");
						em.merge(newCalc);
					}
					else {
						if(calculationId>0) {
							//shineer tootsond zasalt hiigdej baigaa bdal					
							double updateSalary = byCard+byCash;
							double currentBalance = (newCalc.getCurrentBalance()+bonusSalary)-taxSalary;
							double updateableBalance  = -1;
							double updateableAssignedSalary = -1;
							if(updateSalary>currentBalance) {
								updateableBalance = 0;
								updateableAssignedSalary=updateSalary-currentBalance;
							}
							else {
								updateableBalance=currentBalance-updateSalary;
							}
							
							if(updateableBalance!=-1) {
								newCalc.setCurrentBalance(updateableBalance);
							}
							if(updateableAssignedSalary!=-1) {
								newCalc.setTotalAssignedSalary(newCalc.getTotalAssignedSalary()+updateableAssignedSalary);
							}
							if(updateableAssignedSalary != -1 || updateableBalance!=-1)
								em.merge(newCalc);
						}
					}
				}
				catch(Exception e) {
					e.printStackTrace();
					logger.error("pvh naaltiin tsalin tootsoh uyed aldaa garlaa "+e.getMessage());
					status.setRollbackOnly();
					listWorkSalaryCalculation=false;
				}
			}
		});
		return listWorkSalaryCalculation;
	}
	
	
	/**
	 * tuhain ajliin hiisen periodiin tootsoonii intervald bagtsanaar tuhain tootsoololiig zasah
	 * zovhon balance iin uurchluh esvel nemj tsalin olgoh gsen ug
	 *   
	 * @author Byerikbol Timur 
	 * date  :  2019-05-04 Baybesik
	 * @param anyId tuhain list esvel ajliig hiisen mochlogiin id
	 * @param salaryType list esvel nemelt ajil eseh flag 0 bol zuselt 1 bol nemelt ajil // chuhal bish  
	    
	 * @return tuhain calculation objectiig butsaana     
	 * 
	 * ymar negen aldaa garval null butsaana     
	 */
	@SuppressWarnings("unchecked")
	public UserSalaryDTO getDbSalaryInfo(long anyId) {
		try {
			System.out.println("===SlicerSalaryUpdate operation is started===");
			String calcIdQuery = " select calc_id from bay_anywork_confirm where any_id = ? ";
			long calcId = jdbcTemplate.queryForObject(calcIdQuery,new Object[]{anyId},Long.class);
			String slicerSalaryInfoQuery = BackendMainQuery.slicerSalaryInfoQuery;
			String dtoClassPath = "com.banqtech.dto.bay.UserSalaryDTO";
			UserSalaryDTO userSalaryDTO = (UserSalaryDTO)coreService.getSingleObjectById(slicerSalaryInfoQuery,
					new Object[] {calcId},dtoClassPath);
			return userSalaryDTO;

		}
		catch(Exception e) {
			logger.error("zusegchiin tsaling anyId gaar shuuj avah uyed aldaa uuslee");
			e.printStackTrace();
			return null;
		}
	}


	/**
	 * tuhain listiig tuhain naagch naasan 
	 * tuuhiig avah ern ene listiig  ajilchin yaaj naasan baidalgii medeh
	 *   
	 * @author Byerikbol Timur 
	 * date  :  2019-05-09 Baybesik
	 * @param salaryDetails tuhain hiisen ajluud n 
	 * @param userId tuhain tsalingiin bodoj baigaa ajilchinii id
	 * @param salaryDetail tuhain naagdsan ajluudiin id   
	 * @return tuhain listiig naasan baidaliin tuuhiig butsaana list of map    
	 * 
	 * ymar negen aldaa garval -1 butsaana     
	 */
	@SuppressWarnings("unchecked")

	public List<Map<String,Object>> calculateTotalSalaryOfCurrentListOfCurrentUser(SalaryCalculationDetailDTO salaryDetail,
				long userId) {
		try {
			List<Map<String,Object>> anyWorks = new ArrayList<Map<String,Object>>();
			//ene bol busgui chini zurag
			int salaryType = salaryDetail.getSalaryType();// 0 list , 1 work , 2 pvh
			long itemId = salaryDetail.getItemId();
			if(salaryType==2) {//herev pvh baival
				String userListRelFinderQuery=" select pvh_user_rel_id from bay_pvh_user_rel where "
						+ " user_id = ? and detail_id = ? ";
				
				long userPvhRelId = jdbcTemplate.queryForObject(userListRelFinderQuery, 
						new Object[] {userId,itemId},Long.class);
				
				double unitCalculationCost = salaryCalculationService.getConstSalary(salaryType, itemId);
				String queryForConfirmList = " select any_id as anyId , confirmed_count as confirmedDoneCount "
						+ " from bay_anywork_confirm where is_calculation_confirmed=0 and pvh_id = ?"; 
				
				
				List<Map<String,Object>> anyWorkConfirms =jdbcTemplate.queryForList(queryForConfirmList,
						new Object[] {userPvhRelId}); 
			
				anyWorkConfirms.parallelStream().forEach(c->{
					long anyId = Long.valueOf(c.get("anyId").toString());
					int confirmedDoneCount = Integer.valueOf(c.get("confirmedDoneCount").toString());
					
					String memberCountQuery = " select count(any_work_period_id) from bay_anywork_period where any_work_id =? ";
					long memberCount = jdbcTemplate.queryForObject(memberCountQuery,new Object[]{
						anyId
					} ,Long.class);
					memberCount=memberCount+1;
					
					double assignedSalary=confirmedDoneCount*(unitCalculationCost/memberCount);
					Map<String,Object> anyWorkConfirm=new HashMap();
					anyWorkConfirm.put("anyId", anyId);
					anyWorkConfirm.put("assignedSalary",assignedSalary);
					anyWorkConfirm.put("salaryType",0);
					anyWorkConfirm.put("unitCalculationCost", unitCalculationCost);
					
					anyWorks.add(anyWorkConfirm);
				});
			}
			
			
			return anyWorks;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("tuhain listiig tuhain hereglegch yaaj naasan tuuhiig avah uyed aldaa uuslee ");
			return null;
		}
	}			
}
