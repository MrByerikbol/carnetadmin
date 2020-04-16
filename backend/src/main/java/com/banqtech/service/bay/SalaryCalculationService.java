package com.banqtech.service.bay;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.config.core.BanqtechClassLoader;
import com.banqtech.dto.bay.AnyWorkConfirmDTO;
import com.banqtech.dto.bay.AnyWorkPeriodDTO;
import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.bay.SalaryCalculationDetailDTO;
import com.banqtech.dto.bay.UserSalaryDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.UserSalaryCalculation;
import com.banqtech.service.core.BanqtechCoreService;

@Service
public class SalaryCalculationService {
	private static Logger logger = LogManager.getLogger(SalaryCalculationService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	ListAdditionalWorkService workService;
	@Autowired
	PvhService pvhService;
	@Autowired
	TransactionTemplate transactionTemplate;
	@PersistenceContext
    EntityManager em ;
	@Autowired
	SimpleDateFormat defaultDateFormat;
	Consumer<AnyWorkPeriodDTO> anyWorkPeriodConsumer=anyWorkPeriod->{
		
		String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
		String periodUserQuery =" select CONCAT_WS('-',firstname,phonenumber) as relUserInfo \r\n" + 
			"	from banqtechcore_user where id = ?  ";
		ListUserDTO periodUser = (ListUserDTO)coreService.getSingleObjectById(periodUserQuery, 
				new Object[] {anyWorkPeriod.getUserId()}, listUserDTOPath);
		anyWorkPeriod.setPeriodUser(periodUser);
	};
	
	@SuppressWarnings("unchecked")
	Consumer<AnyWorkConfirmDTO> anyWorkConfirmConsumer=anyWorkConfirm->{
		String anyWorkPeriodQuery = " select any_work_period_id ,user_id from bay_anywork_period where any_work_id = ?  ";
		String anyWorkPeriodDTOPath = "com.banqtech.dto.bay.AnyWorkPeriodDTO";
		List<AnyWorkPeriodDTO> anyWorkPeriods = (List<AnyWorkPeriodDTO>)coreService.findAll(anyWorkPeriodQuery,
				new Object[] {anyWorkConfirm.getAnyId()}, anyWorkPeriodDTOPath);
		
		anyWorkPeriods.parallelStream().forEach(anyWorkPeriodConsumer);
		anyWorkConfirm.setWorkPeriods( anyWorkPeriods );
		
	};
	
	@SuppressWarnings("unchecked")
	Consumer<ListUserDTO> listUserCalculationConsumer=listUserRel->{
		//for the unit calculation cost
		if(listUserRel.getIsCalculationConfirmed()==0) {
			double unitCalculationCost = getConstSalary(0, listUserRel.getRelId());
			listUserRel.setUnitCalculationCost(unitCalculationCost);
		}
		//end of unut calculation cost
		
		//for the isCalulationConfirmed for current user
			//end dr martalgui yumnuud hiigdene 
		//end the isCalculationConfirmed for current user 
		
		
		String anyWorkQuery
			= 
			"  select any_id as anyId ," +
			"  date_format(created_date,'%Y-%m-%d %H:%i:%s') as createdDate , \r\n" +
			"  confirmed_count as confirmedCount \r\n" +
				" from bay_anywork_confirm where list_id = ?  ";
		String anyWorkConfirmDTOPath = "com.banqtech.dto.bay.AnyWorkConfirmDTO";
		List<AnyWorkConfirmDTO> anyWorkConfirms = (List<AnyWorkConfirmDTO>)coreService.findAll(anyWorkQuery,
				new Object[] {listUserRel.getListUserRelId()}, anyWorkConfirmDTOPath);
		anyWorkConfirms.parallelStream().forEach(anyWorkConfirmConsumer);
		
		listUserRel.setAnyWorkConfirms(anyWorkConfirms);
	};
	
	@SuppressWarnings("unchecked")
	Consumer<ListUserDTO> workUserCalculationConsumer=workUserRel->{
		String anyWorkQuery
		= 
		"  select any_id as anyId ," +
		"  date_format(created_date,'%Y-%m-%d %H:%i:%s') as createdDate , \r\n" +
		"  confirmed_count as confirmedCount \r\n" +
			" from bay_anywork_confirm where work_id = ?  ";
		
		if(workUserRel.getIsCalculationConfirmed()==0) {
			double unitCalculationCost = getConstSalary(1, workUserRel.getWorkId());
			workUserRel.setUnitCalculationCost(unitCalculationCost);
		}
		String anyWorkConfirmDTOPath = "com.banqtech.dto.bay.AnyWorkConfirmDTO";
		List<AnyWorkConfirmDTO> anyWorkConfirms = (List<AnyWorkConfirmDTO>)coreService.findAll(anyWorkQuery,
				new Object[] {workUserRel.getWorkUserRelId()}, anyWorkConfirmDTOPath);
		anyWorkConfirms.parallelStream().forEach(anyWorkConfirmConsumer);
		workUserRel.setAnyWorkConfirms(anyWorkConfirms);
	};
	
	// zunduu zasvar heregtei
	@SuppressWarnings("unchecked")
	Consumer<ListUserDTO> pvhCalculationConsumer=pvhUserRel->{
		String anyWorkQuery
		= 
		"  select any_id as anyId ," +
		"  date_format(created_date,'%Y-%m-%d %H:%i:%s') as createdDate , \r\n" +
		"  confirmed_count as confirmedCount \r\n" +
			" from bay_anywork_confirm where pvh_id = ?  ";
		if(pvhUserRel.getIsCalculationConfirmed()==0) {
			double unitCalculationCost = getConstSalary(2, pvhUserRel.getDetailId());
			pvhUserRel.setUnitCalculationCost(unitCalculationCost);
		}
		String anyWorkConfirmDTOPath = "com.banqtech.dto.bay.AnyWorkConfirmDTO";
		List<AnyWorkConfirmDTO> anyWorkConfirms = (List<AnyWorkConfirmDTO>)coreService.findAll(anyWorkQuery,
				new Object[] {pvhUserRel.getPvhUserRelId()}, anyWorkConfirmDTOPath);
		anyWorkConfirms.parallelStream().forEach(anyWorkConfirmConsumer);
		
		pvhUserRel.setAnyWorkConfirms(anyWorkConfirms);
	};
	
	
	
	/**
	 * naagch nariin tsaling bodoh , hiisen ajluudiinhan jagsaaltiig avah 
	 * @author Byerikbol Timur 
	 * date  :  2019-04-5 Baybesik
	 * @param ctx  bootstrap vue jsiin grid component json object  
	 * @return OrderListDTO  
	 * 
	 * ymar negen aldaa garval shuud null    
	 */
	public OrderListDTO getGluerWorkList(String ctx) {
		try {
			JSONObject ctxObj = new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			long userId = ctxObj.getLong("userId");
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			String statusString="(1,2)";
			//System.out.println(beginPage + " " +perPage);
			String selectQuery = 
					"   select \r\n" + 
					"	d.id as deliveryId , \r\n" + 
					
					"	d.user_id as userId ,\r\n" + 
					"	d.del_status as delStatus ,\r\n" +
					"	d.list_status as listStatus ,\r\n" +
					"	d.is_waiting as isWaiting ,\r\n" +
					"	w.waiting_reason as waitingReason ,\r\n" +
					"	d.pvh_status as pvhStatus ,\r\n" +
					"   d.total_cost as totalProductPrice , \r\n" + 
					"   d.order_number as orderNumber , \r\n" + 
					"   date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" +  
					"	(select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 	
					"	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id " +
								" left join del_deliveryproduct_rel pr on d.id = pr.delivery_id\r\n" + 
								" left join bay_del_waiting w on w.delivery_id = d.id\r\n" +
								
								" left join bay_list_user_rel ur on pr.id = ur.del_product_id "+
								" left join bay_delproduct_rel_work wk on pr.id = wk.rel_id \r\n" +
								" left join bay_work_user_rel wur on wk.work_id = wur.work_id \r\n" +
								" left join bay_delproduct_rel_detail pvh on pr.id = pvh.rel_id \r\n "+
								" left join bay_pvh_user_rel pur on pvh.id = pur.detail_id \r\n "
								
								 
								+ " where  pvh.is_done=2 and d.del_status in "+statusString+" "
										+ " and d.list_status in (1,2) and pur.user_id="+userId+""
												+ " and date(pur.created_date)>= '"+beginDate+"' "
														+ " and date(pur.created_date) <='"+endDate+"' ";
			
			
			
			String groupQuery = " group by d.id";
			String orderQuery = "  order by d.order_number ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
		
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = query+" limit ? , ?"; 	
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        final String  delListQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQuery");
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	     
			@SuppressWarnings("unchecked")
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(delListQuery,new Object[] {
								deliveryDTO.getDeliveryId()
					}, deliveryProductClassPath);
				
				//listiig zuseheer avsan zusegchidiig settelj bna 
				deliveryProducts.parallelStream().forEach(list->{
					List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(delListUserQuery, 
							new Object[] {list.getRelId()}, listUserDTOPath);
					list.setListUsers(listUsers);
					
				});
				//edgeer ajluudad bugded n nemelt ajiliig n ugch bna 
				deliveryProducts = workService.setDelproductWorks(deliveryProducts,2,userId);
				//listduudiin pvh g setleh
				deliveryProducts=pvhService.setDelproductDetails(deliveryProducts, 2,userId);
				deliveryDTO.setDeliveryProducts(deliveryProducts);
				
			};
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("zusegchidii hiisen ajliig avah uyed aldaa garlaa  "+e.getMessage());
			return null;
		}
		
	}
	
	
	/**
	 * zusegchidiin tsaling bodoh , hiisen ajluudiinhan jagsaaltiig avah 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-25 Baybesik
	 * @param ctx  bootstrap vue jsiin grid component json object  
	 * @return OrderListDTO  
	 * 
	 * ymar negen aldaa garval shuud null    
	 */
	public OrderListDTO getOrderList(String ctx) {
		try {
			JSONObject ctxObj = new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			long userId = ctxObj.getLong("userId");
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			String statusString="(1,2)";
			//System.out.println(beginPage + " " +perPage);
			String selectQuery = 
					"   select \r\n" + 
					"	d.id as deliveryId , \r\n" + 
					
					"	d.user_id as userId ,\r\n" + 
					"	d.del_status as delStatus ,\r\n" +
					"	d.list_status as listStatus ,\r\n" +
					"	d.is_waiting as isWaiting ,\r\n" +
					"	w.waiting_reason as waitingReason ,\r\n" +
					"	d.pvh_status as pvhStatus ,\r\n" +
					"   d.total_cost as totalProductPrice , \r\n" + 
					"   d.order_number as orderNumber , \r\n" + 
					"   date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" +  
					"	(select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 	
					"	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id " +
								" left join del_deliveryproduct_rel pr on d.id = pr.delivery_id\r\n" + 
								" left join bay_del_waiting w on w.delivery_id = d.id\r\n" +
								
								" left join bay_list_user_rel ur on pr.id = ur.del_product_id "+
								" left join bay_delproduct_rel_work wk on pr.id = wk.rel_id " +
								" left join bay_work_user_rel wur on wk.work_id = wur.work_id "
								 
								+ "where d.del_status in "+statusString+" ";
			String userFilter = null;	
			userFilter=" and (case \r\n" + 
					"		when \r\n" + 
					"		 (select count(rel_id) from bay_list_user_rel where user_id="+userId+" and rel_id=ur.rel_id) > 0 \r\n" + 
					"			then\r\n" + 
					"				\r\n" + 
					"				ur.user_id = "+userId+"\r\n and ur.confirmed_done_count>0  \r\n" + 
					"					and date(ur.created_date) >= '"+beginDate+"' and date(ur.created_date)<='"+endDate+"'"+
					"			\r\n" + 
					"			else \r\n" + 
					"				wur.user_id = "+userId+"\r\n and wur.confirmed_done_work_count>0 \r\n" +
					
					"					and date(wur.created_date) >= '"+beginDate+"' and date(wur.created_date)<='"+endDate+"'"+
					
					"	end) ";
			
			if(userFilter!=null) {
				query = query+userFilter;
			}
			String groupQuery = " group by d.id";
			String orderQuery = "  order by d.order_number ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
		
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = query+" limit ? , ?"; 	
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        final String  delListQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQuery");
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	     
			@SuppressWarnings("unchecked")
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(delListQuery,new Object[] {
								deliveryDTO.getDeliveryId()
					}, deliveryProductClassPath);
				
				//listiig zuseheer avsan zusegchidiig settelj bna 
				deliveryProducts.parallelStream().forEach(list->{
					List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(delListUserQuery, 
							new Object[] {list.getRelId()}, listUserDTOPath);
					
					listUsers.parallelStream().forEach(listUserCalculationConsumer);
					
					list.setListUsers(listUsers);
					
				});
				//edgeer ajluudad bugded n nemelt ajiliig n ugch bna 
				deliveryProducts = workService.setDelproductWorks(deliveryProducts,2,userId);
				List<DeliveryProductDTO> filteredProducts = new ArrayList<DeliveryProductDTO>();
				deliveryProducts.stream().forEach(p->{
					
					p.getListUsers().stream().forEach(u->{
						if(u.getUserId()==userId) {
							filteredProducts.add(p);
						}
					});
					//herev ene listiig avaagui zuer listend hiigdsen ajliig avsan baij bolno
				
					p.getListWorks().stream().forEach(work->{
						work.getListUsers().stream().forEach(workUser->{
							if(workUser.getUserId()==userId) {
								int checkCount=filteredProducts.stream().filter(addedList->addedList.getRelId()==work.getRelId())
								.collect(Collectors.toList()).size();
								//System.out.println(checkCount);
								if(checkCount==0) {
									filteredProducts.add(p);
								}
							}
						});
					});
				});
			
				deliveryDTO.setDeliveryProducts(filteredProducts);
			};
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("zusegchidii hiisen ajliig avah uyed aldaa garlaa  "+e.getMessage());
			return null;
		}
		
	}
	// zusegch naagch nariin avah api
	public List getGluersAndSlicers() {
		String query = " select \r\n" + 
				"	u.firstname as firstName , \r\n" + 
				"	u.phonenumber as phoneNumber ,\r\n" + 
				"	u.id as userId, \r\n" + 
				"	r.name as position\r\n" + 
				"from banqtechcore_user u \r\n" + 
				"	left join banqtechcore_userrolerel ur on u.id = ur.user_id\r\n" + 
				"	left join banqtechcore_role r on ur.role_id = r.id\r\n" + 
				"where r.name in ('GLUER','SLICER') \r\n" + 
				"	group by u.id order by u.firstname  ";
		return coreService.getNativeList(query, null);
	}
	
	
	
	boolean listWorkSalaryCalculation=true;
	public boolean calculateWorkerSalary(UserSalaryDTO userSalary) {
		System.out.println("list and work salary calculation started ");
		transactionTemplate.execute(new TransactionCallbackWithoutResult() {
			@SuppressWarnings("unchecked")
			@Override
			protected void doInTransactionWithoutResult(TransactionStatus status) {
				try {
					
					long calculationId = userSalary.getCalcId();
					double byCash=userSalary.getByCash();
					double byCard=userSalary.getByCard();
					double bonusSalary=userSalary.getBonusSalary() ; // avsan bonus
					String bonusDescription = userSalary.getBonusDescription();
					double taxSalary = userSalary.getTaxSalary();
					String taxDescription = userSalary.getTaxDescription();
					long userId =userSalary.getUserId();
					double currentAssignedSalary = (byCash+byCard+bonusSalary)-taxSalary;
					String calcBeginDate = userSalary.getCalcBeginDate();
					String calcEndDate = userSalary.getCalcEndDate();
					
					
					final UserSalaryCalculation newCalc = new UserSalaryCalculation();
					newCalc.setByCard(byCard);
					newCalc.setByCash(byCash);
					newCalc.setBonusSalary(bonusSalary);
					newCalc.setBonusDescription(bonusDescription);
					newCalc.setTaxSalary(taxSalary);
					newCalc.setTaxDescription(taxDescription);
					newCalc.setUserId(String.valueOf(userId));
					newCalc.setCurrentAssignedSalary(currentAssignedSalary);
					newCalc.setCalcBeginDate(defaultDateFormat.parse(calcBeginDate));
					newCalc.setCalcEndDate(defaultDateFormat.parse(calcEndDate));
					
					if(userSalary.getSalaryDetails().size()>0) {
						if(calculationId==0)
							em.persist(newCalc);
						else
							em.merge(newCalc);
					}
					
					
					final int isConfirmed = 1;
					double totalListSalary=0;
					double totalWorkSalary=0;
					final List<Double> totalListSalaryList = new ArrayList<Double>();
					final List<Double> totalWorkSalaryList=new ArrayList<Double>();
					
					userSalary.getSalaryDetails().parallelStream().forEach(sd->{
						long itemId = sd.getItemId();
						final int salaryType = sd.getSalaryType();
						List<Double>  currentListPeriodSalaries =new ArrayList<Double>();
						List<Double>  currentWorkPeriodSalaries =new ArrayList<Double>();
						
						List<Map<String,Object>> confirms = 
								calculateTotalSalaryOfCurrentListOfCurrentUser(sd,userSalary.getUserId());
						if(confirms==null) {
							logger.error("confirmuud null butsaad irj bna ");
							listWorkSalaryCalculation=false;
							status.setRollbackOnly();
							return;
						}
						
						confirms
						.parallelStream()
						.forEach(a->{
							long anyId = Long.valueOf(a.get("anyId").toString());
							double assignedSalaryForCurrentConfirm = Double.valueOf(a.get("assignedSalary").toString());
							String anyWorkUpdateQuery = " update bay_anywork_confirm set"
									+ " assigned_salary= ? ,"
									+ " is_calculation_confirmed= ? "
									+ " where any_id = ? ";
							
							if(salaryType==0) {//herev listiin tsalin bol
								totalListSalaryList.add(assignedSalaryForCurrentConfirm);
								currentListPeriodSalaries.add(assignedSalaryForCurrentConfirm);
							}
							if(salaryType==1) {//herev nemelt ajliin tsalin bol
								totalWorkSalaryList.add(assignedSalaryForCurrentConfirm);
								currentWorkPeriodSalaries.add(assignedSalaryForCurrentConfirm);
							}
							jdbcTemplate.update(anyWorkUpdateQuery,
									new Object[] {assignedSalaryForCurrentConfirm,isConfirmed,anyId});	
							
						});
						
						double totalCurrentList = 
								currentListPeriodSalaries
								.parallelStream()
								.mapToDouble(Double::valueOf).sum(); 
						double totalCurrentWork=
								currentWorkPeriodSalaries
								.parallelStream()
								.mapToDouble(Double::valueOf)
								.sum();
						double unitCalculationCostOfCurrentStuff=getConstSalary(salaryType, itemId);
						//System.out.println("might be intrigued "+unitCalculationCostOfCurrentStuff);
						double calculatedSalary = totalCurrentList+totalCurrentWork;
						long calcId = newCalc.getCalculationId();
						String tableName = salaryType==0 ? "bay_list_user_rel" : "bay_work_user_rel";
						String columnFilter =  salaryType==0 ? " user_id=?  and del_product_id=? " : " user_id=? and work_id=? ";
						String currentUserObjectRelUpdateQuery = " update "+tableName+" set "
								
								+ " unit_calculation_cost=?, "
								+ " calculated_salary=?, "
								+ " is_calculation_confirmed=?, "
								+ " calc_id=? where "+columnFilter+" ";
						
						jdbcTemplate.update(currentUserObjectRelUpdateQuery,
								new Object[] 
										{unitCalculationCostOfCurrentStuff,calculatedSalary,1,calcId,userId,itemId});
					});
					
					if(totalListSalaryList.size()>0)
						totalListSalary=totalListSalaryList.parallelStream().mapToDouble(Double::valueOf).sum();
					if(totalWorkSalaryList.size()>0)
						totalWorkSalary=totalWorkSalaryList.parallelStream().mapToDouble(Double::valueOf).sum();
					
					if(newCalc.getCalculationId()>0 || userSalary.getSalaryDetails().size()>0) {
						double totalAssignedSalary = totalListSalary+totalWorkSalary;//avah yostoi niit tsalin
						double currentBalance = (byCard+byCash)<totalAssignedSalary ? totalAssignedSalary-(byCard+byCash) : 0;
						newCalc.setTotalAssignedSalary(totalAssignedSalary);
						newCalc.setCurrentBalance(currentBalance);
						em.merge(newCalc);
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
	 * tuhain listiig tuhain ajilchin zussen tuuhaiin avah ern ene listiig ene ajilchin yaaj hiisen gsen ug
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
				//System.out.println("found user object of work rel id "+userListRelId);
				String calcQuery = " select is_calculation_confirmed from "
						+ " bay_list_user_rel where rel_id = ? ";
				int isConfirmed = jdbcTemplate.queryForObject(calcQuery,new Object[] {userListRelId},Integer.class);
				if(isConfirmed==0) {//tootsoo hiigdeegui
					double unitCalculationCost = getConstSalary(salaryType, itemId);
					String queryForConfirmList = " select any_id as anyId , confirmed_count as confirmedDoneCount "
							+ " from bay_anywork_confirm where list_id = ? "; 			
					List<Map<String,Object>> anyWorkConfirms =jdbcTemplate.queryForList(queryForConfirmList,
							new Object[] {userListRelId}); 
				
					anyWorkConfirms.parallelStream().forEach(c->{
						long anyId = Long.valueOf(c.get("anyId").toString());
						int confirmedDoneCount = Integer.valueOf(c.get("confirmedDoneCount").toString());
						
						String memberCountQuery = " select count(any_work_period_id) from bay_anywork_period where any_work_id =? ";
						long memberCount = jdbcTemplate.queryForObject(memberCountQuery,new Object[]{
							anyId
						} ,Long.class);
						if(memberCount==0)
							memberCount=1;
						
						double assignedSalary=confirmedDoneCount*(unitCalculationCost/memberCount);
						
						Map<String,Object> anyWorkConfirm=new HashMap();
						anyWorkConfirm.put("anyId", anyId);
						anyWorkConfirm.put("assignedSalary",assignedSalary);
						anyWorkConfirm.put("salaryType",0);
						anyWorks.add(anyWorkConfirm);
					});
					
					
				}
				
			}
			if(salaryType==1) {// herev nemelt ajil baival
				String userWorkRelFinderQuery=" select work_user_rel_id from bay_work_user_rel where "
						+ " user_id =? and work_id ? ";
				
				long workUserRelId = jdbcTemplate.queryForObject(userWorkRelFinderQuery, 
						new Object[] {userId,itemId},Long.class);
				String calcQuery = " select is_calculation_confirmed from "
						+ " bay_work_user_rel where work_user_rel_id = ? ";
				int isConfirmed = jdbcTemplate.queryForObject(calcQuery,new Object[] {workUserRelId},Integer.class);
				if(isConfirmed==0) {//tootsoo hiigdeegui
					double unitCalculationCost = getConstSalary(salaryType, itemId);
					String queryForConfirmList = " select any_id as anyId , confirmed_count as confirmedCount "
							+ " where work_id = ? "; 			
					List<Map<String,Object>> anyWorkConfirms =jdbcTemplate.queryForList(queryForConfirmList,
							new Object[] {workUserRelId}); 
				
					anyWorkConfirms.parallelStream().forEach(c->{
						long anyId = Long.valueOf(c.get("anyId").toString());
						int confirmedDoneCount = Integer.valueOf(c.get("confirmedDoneCount").toString());
						
						String memberCountQuery = " select count(any_work_period_id) from bay_anywork_period where any_work_id =? ";
						long memberCount = jdbcTemplate.queryForObject(memberCountQuery,new Object[]{
							anyId
						} ,Long.class);
						if(memberCount==0)
							memberCount=1;
						double assignedSalary=confirmedDoneCount*(unitCalculationCost/memberCount);
						
						Map<String,Object> anyWorkConfirm=new HashMap();
						anyWorkConfirm.put("anyId", anyId);
						anyWorkConfirm.put("assignedSalary",assignedSalary);
						anyWorkConfirm.put("salaryType",1);
						anyWorks.add(anyWorkConfirm);
					});
					
					
				}
				
			}
					
		
			return anyWorks;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("an error occured when getting anyworkconfirms of current list");
			return null;
		}
		
	}			
			
	

	/**
	 * ajliin togtmol tsalin oloh ymar negen negj nemelt ajliin unelgee , negj naaltiin unelgee , negj zuseltiin unelgee 
	 * @author Byerikbol Timur 
	 * date  :  2019-04-11 Baybesik
	 * @param salaryType 0 list , 1 nemelmt ajil , 1 naalt  
	 * @param itemId work_id , id of delproductrel object , id of delproductdetail id   
	 * @return tuhain negj ajliin unelgeeg butsaana    
	 * 
	 * ymar negen aldaa garval -1 butsaana     
	 */			
	public double getConstSalary(int salaryType , long itemId) {
		try {
			String constSalaryQuery = null;
			if(salaryType==0) {//zuseltiin negj unelgeeg oloh
				constSalaryQuery= " select const_price from bay_const_salary \r\n" + 
						"	where product_cat_id in (select cat_id from del_delivery_product \r\n" + 
						"		where id \r\n" + 
						"			in (select \r\n" + 
						"				product_id \r\n" + 
						"					from del_deliveryproduct_rel where id = "+itemId+ " ))" ;
			}
			if(salaryType==1) {//negj nemelt ajiin huls 
				constSalaryQuery = " select \r\n" + 
						"	worker_price  \r\n" + 
						"	from bay_list_work_price\r\n" + 
						"		where id in (\r\n" + 
						"			select list_work_price_id "
						+ "  from bay_delproduct_rel_work where work_id = "+itemId+" \r\n" + 
						"		) ";
			}
			if(salaryType==2) {//negj naaltiin huls 
				constSalaryQuery=" select const_price from bay_const_salary \r\n" + 
						"	where product_cat_id in (select cat_id from del_delivery_product \r\n" + 
						"		where id \r\n" + 
						"			in (select \r\n" + 
						"				product_id \r\n" + 
						"					from bay_delproduct_rel_detail where id = "+itemId+" )) ";
			}
			if(constSalaryQuery!=null) {
				//System.out.println(constSalaryQuery);
				return jdbcTemplate.queryForObject(constSalaryQuery,Double.class);
			}
			return -1;
		}
		catch(Exception e) {
			logger.error("negj ajliin unelgeeg oloh uyed aldaa garaa" + e.getMessage());
			return -1;
		}
	}			
				
				
				
	
}
