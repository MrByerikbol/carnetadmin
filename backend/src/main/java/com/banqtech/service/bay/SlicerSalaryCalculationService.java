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
import com.google.gson.Gson;
@Service 
public class SlicerSalaryCalculationService {
	private static Logger logger = LogManager.getLogger(SlicerSalaryCalculationService.class);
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
	List<Double> totalListSalaryList = null;
	List<Double> totalWorkSalaryList=null;
	boolean confirmUpdate = true;
	public boolean updateUsersParticularWork(UserSalaryDTO userSalary,long dbCalcId) {
		totalListSalaryList = new ArrayList<Double>();
		totalWorkSalaryList=new ArrayList<Double>();
		//System.out.println("main important case might have a bug "+new Gson().toJson(userSalary.getSalaryDetails()));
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
						
						if(salaryType==0) {//herev listiin tsalin bol
							totalListSalaryList.add(assignedSalaryForCurrentConfirm);
							
						}
						if(salaryType==1) {//herev nemelt ajliin tsalin bol
							totalWorkSalaryList.add(assignedSalaryForCurrentConfirm);
							
						}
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
	public boolean calculateWorkerSalary(UserSalaryDTO userSalary) {
		
		System.out.println(" = = = list and work salary calculation started = = =");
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
					double totalListSalary=0;
					double totalWorkSalary=0;
					boolean partiularWorkUpdated=updateUsersParticularWork(userSalary,dbCalcId);
					if(!partiularWorkUpdated) {
						status.setRollbackOnly();
						return ;
					}
					System.out.println("must analyse this one "+new Gson().toJson(totalListSalaryList));
					if(totalListSalaryList.size()>0)
						totalListSalary=totalListSalaryList.parallelStream().mapToDouble(Double::valueOf).sum();
					//System.out.println("calculated total list salary "+totalListSalary);
					if(totalWorkSalaryList.size()>0)
						totalWorkSalary=totalWorkSalaryList.parallelStream().mapToDouble(Double::valueOf).sum();
					if(userSalary.getSalaryDetails().size()>0) {
						//avah yostoi niit tsalin
						double totalAssignedSalary = (totalListSalary+totalWorkSalary+bonusSalary)-taxSalary;
						
						//uldegdel
						double currentBalance = 0;
						if((byCard+byCash)<totalAssignedSalary) {
							currentBalance=totalAssignedSalary-(byCard+byCash);
						}	
						newCalc.setListSalarySum(totalListSalary);
						newCalc.setWorkSalarySum(totalWorkSalary);
						newCalc.setTotalAssignedSalary(totalAssignedSalary);
						newCalc.setCurrentBalance(currentBalance);
						System.out.println("totalListSalary "+totalListSalary+ "  totalWorkSalary " +totalWorkSalary+"");
						em.merge(newCalc);
					}
					else {
						if(calculationId>0) {
							//shineer tootsond zasalt hiigdej baigaa bdal					
							double updateSalary = byCard+byCash;
							
							double currentBalance = newCalc.getCurrentBalance()+bonusSalary;
							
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
					logger.error("list bolom nemelt ajliin uyed aldaa garlaa "+e.getMessage());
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
			System.out.println("===user salary operation is started===");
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
	
	public List getConstSalaryList() {
		return jdbcTemplate.queryForList("select \r\n"
				+ "	s.const_price_id as constId , \r\n"
				+ "	s.const_price as constPrice , \r\n"
				+ "	c.cat_name as catName ,\r\n"
				+ "	 date_format(s.modi_date,'%Y-%m-%d %H:%i') as lastModiDate\r\n"
				+ "from \r\n"
				+ "	bay_const_salary s \r\n"
				+ "		left join bay_product_category c on s.product_cat_id = c.id ");
	}
	public boolean updateConstSalaryPrice(double constSalary,long constId) {
		String updateQuery = " update bay_const_salary set const_price=?"
				+ " where const_price_id = ?  ";
		jdbcTemplate.update(updateQuery,new Object[]{constSalary,constId});
		
		return true;
	}

	/**
	 * tuhain listiig tuhain ajilchin zussen 
	 * tuuhiig avah ern ene listiig ene ajilchin yaaj hiisen gsen ug
	 *   
	 * @author Byerikbol Timur 
	 * date  :  2019-04-11 Baybesik
	 * @param salaryDetails tuhain hiisen ajluud n 
	 * @param userId tuhain tsalingiin bodoj baigaa ajilchinii id
	 * @param salaryDetail tuhain zusegdsen list esvel tuhain hiigdsen nemelt ajil   
	 * @return tuhain listiig zussen baidaliin tuuhiig butsaana list of map    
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
			if(salaryType==0) {//herev list baival
				String userListRelFinderQuery=" select rel_id from bay_list_user_rel where "
						+ " user_id = ? and del_product_id = ? ";
				long userListRelId = jdbcTemplate.queryForObject(userListRelFinderQuery, 
						new Object[] {userId,itemId},Long.class);
				double unitCalculationCost = salaryCalculationService.getConstSalary(salaryType, itemId);
				String queryForConfirmList = " select any_id as anyId , confirmed_count as confirmedDoneCount "
						+ " from bay_anywork_confirm where is_calculation_confirmed=0 and list_id = ?"; 			
				List<Map<String,Object>> anyWorkConfirms =jdbcTemplate.queryForList(queryForConfirmList,
						new Object[] {userListRelId}); 
				anyWorkConfirms.parallelStream().forEach(c->{
					long anyId = Long.valueOf(c.get("anyId").toString());
					int confirmedDoneCount = Integer.valueOf(c.get("confirmedDoneCount").toString());
					String memberCountQuery = " select count(any_work_period_id) from bay_anywork_period where any_work_id =? ";
					long memberCount = jdbcTemplate.queryForObject(memberCountQuery,new Object[]{
						anyId
					} ,Long.class);
					//System.out.println(memberCountQuery + " anyId " +anyId);
					//System.out.println("selected memberCount "+memberCount);
					memberCount=memberCount+1;
					double assignedSalary=confirmedDoneCount*(unitCalculationCost/memberCount);
					//System.out.println("the most important "+assignedSalary);
					Map<String,Object> anyWorkConfirm=new HashMap();
					anyWorkConfirm.put("anyId", anyId);
					anyWorkConfirm.put("assignedSalary",assignedSalary);
					anyWorkConfirm.put("salaryType",0);
					anyWorkConfirm.put("unitCalculationCost", unitCalculationCost);
					
					anyWorks.add(anyWorkConfirm);
				});
			}
			if(salaryType==1) {// herev nemelt ajil baival
				String userWorkRelFinderQuery=" select work_user_rel_id from bay_work_user_rel where "
						+ " user_id =? and work_id=? ";
				System.out.println("userId "+userId + " itemId "+itemId);
				long workUserRelId = jdbcTemplate.queryForObject(userWorkRelFinderQuery, 
						new Object[] {userId,itemId},Long.class);
				
				double unitCalculationCost = salaryCalculationService.getConstSalary(salaryType, itemId);
				
				String queryForConfirmList = " select any_id as anyId , confirmed_count as confirmedDoneCount "
						
						+ " from bay_anywork_confirm where is_calculation_confirmed=0 and work_id = ? "; 			
				List<Map<String,Object>> anyWorkConfirms =jdbcTemplate.queryForList(queryForConfirmList,
						new Object[] {workUserRelId}); 
			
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
					anyWorkConfirm.put("salaryType",1);
					anyWorkConfirm.put("unitCalculationCost", unitCalculationCost);
					anyWorks.add(anyWorkConfirm);
				});
			}
				
			
			return anyWorks;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("an error occured when getting anyworkconfirms of current list");
			return null;
		}
	}			
}
