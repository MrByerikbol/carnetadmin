package com.banqtech.service.bay;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.banqtech.config.core.BanqtechClassLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.banqtech.dto.bay.AnyWorkConfirmDTO;
import com.banqtech.dto.bay.AnyWorkPeriodDTO;
import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.bay.PvhKusokDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.query.bay.BackendMainQuery;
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
	BiConsumer<ListUserDTO,String[]> listUserCalculationConsumer=(listUserRel,dateRange)->{
		//for the unit calculation cost
		String beginDate = dateRange[0];
		String endDate = dateRange[1];
		
		if(listUserRel.getUnitCalculationCost()==0) {
			double unitCalculationCost = getConstSalary(0, listUserRel.getRelId());
			listUserRel.setUnitCalculationCost(unitCalculationCost);
		}
		
		String anyWorkQuery
			= 
			"  select any_id as anyId ," +
			"  (case \r\n" + 
			"		when unit_calculation_cost is null \r\n" + 
			"		then 0 \r\n" + 
			"		else unit_calculation_cost \r\n" + 
			"	end) as unitCalculationCost, \r\n" +
			"  date_format(modi_date,'%Y-%m-%d %H:%i:%s') as createdDate , \r\n" +
			"  date_format(calc_date,'%Y-%m-%d %H:%i:%s') as calcDate , \r\n" +
			"  date_format(calc_begin_date,'%Y-%m-%d') as calcBeginDate , \r\n" +
			"  date_format(calc_end_date,'%Y-%m-%d') as calcEndDate , \r\n" +
			"  is_calculation_confirmed as isCalculationConfirmed, \r\n" +
			
			"  confirmed_count as confirmedCount \r\n" +
				" from bay_anywork_confirm where date(created_date)>=? and date(created_date)<=? and list_id = ?  ";
		
		
		String anyWorkConfirmDTOPath = "com.banqtech.dto.bay.AnyWorkConfirmDTO";
		List<AnyWorkConfirmDTO> anyWorkConfirms = (List<AnyWorkConfirmDTO>)coreService.findAll(anyWorkQuery,
				new Object[] {beginDate,endDate,listUserRel.getListUserRelId()}, anyWorkConfirmDTOPath);
		anyWorkConfirms.parallelStream().forEach(anyWorkConfirmConsumer);
		
		listUserRel.setAnyWorkConfirms(anyWorkConfirms);
	};
	
	@SuppressWarnings("unchecked")
	BiConsumer<ListUserDTO,String[]> workUserCalculationConsumer=(workUserRel,dateRange)->{
		String beginDate = null;
		String endDate = null;
		if(dateRange!=null) {
			beginDate=dateRange[0];
			endDate=dateRange[1];
		}
		String anyWorkQuery
		= 
		"  select any_id as anyId ," +
				"  (case \r\n" + 
				"		when unit_calculation_cost is null \r\n" + 
				"		then 0 \r\n" + 
				"		else unit_calculation_cost \r\n" + 
				"	end) as unitCalculationCost, \r\n" +
				"  date_format(modi_date,'%Y-%m-%d %H:%i:%s') as createdDate , \r\n" +
				"  date_format(calc_date,'%Y-%m-%d %H:%i:%s') as calcDate , \r\n" +
				"  date_format(calc_begin_date,'%Y-%m-%d') as calcBeginDate , \r\n" +
				"  date_format(calc_end_date,'%Y-%m-%d') as calcEndDate , \r\n" +
				"  is_calculation_confirmed as isCalculationConfirmed, \r\n" +
				"  confirmed_count as confirmedCount \r\n" +
			" from bay_anywork_confirm   ";
		String whereQuery =  dateRange == null ? 
				" where work_id = ? " :" where date(created_date)>=? and date(created_date)<=? and work_id = ? ";
		anyWorkQuery = anyWorkQuery + whereQuery;
		
		if(workUserRel.getUnitCalculationCost()==0) {
			double unitCalculationCost = getConstSalary(1, workUserRel.getWorkId());
			workUserRel.setUnitCalculationCost(unitCalculationCost);
		}
		String anyWorkConfirmDTOPath = "com.banqtech.dto.bay.AnyWorkConfirmDTO";
		//System.out.println(anyWorkQuery);
		if(!beginDate.trim().isEmpty() && !endDate.trim().isEmpty()) {
			Object [] params = 
					dateRange==null? new Object[] {workUserRel.getWorkUserRelId()} 
						:new Object[] {beginDate,endDate,workUserRel.getWorkUserRelId()};
					
			List<AnyWorkConfirmDTO> anyWorkConfirms = (List<AnyWorkConfirmDTO>)coreService.findAll(anyWorkQuery,
					params, anyWorkConfirmDTOPath);
			
			anyWorkConfirms.parallelStream().forEach(anyWorkConfirmConsumer);
			workUserRel.setAnyWorkConfirms(anyWorkConfirms);
		}
		
	};
	
	// zunduu zasvar heregtei
	@SuppressWarnings("unchecked")
	BiConsumer<ListUserDTO,String[]> pvhCalculationConsumer=(pvhUserRel,dateRange)->{
		final String beginDate = dateRange == null ? null : dateRange[0];
		final String endDate = dateRange == null ? null : dateRange[1];
		String anyWorkQuery
		= 
		"  select any_id as anyId ," +
				"  (case \r\n" + 
				"		when unit_calculation_cost is null \r\n" + 
				"		then 0 \r\n" + 
				"		else unit_calculation_cost \r\n" + 
				"	end) as unitCalculationCost, \r\n" +
				"  date_format(modi_date,'%Y-%m-%d %H:%i:%s') as createdDate , \r\n" +
				"  date_format(calc_date,'%Y-%m-%d %H:%i:%s') as calcDate , \r\n" +
				"  date_format(calc_begin_date,'%Y-%m-%d') as calcBeginDate , \r\n" +
				"  date_format(calc_end_date,'%Y-%m-%d') as calcEndDate , \r\n" +
				"  is_calculation_confirmed as isCalculationConfirmed, \r\n" +
				"  confirmed_count as confirmedCount \r\n" +
			" from bay_anywork_confirm   ";
		String whereQuery = dateRange == null ? " where pvh_id = ? " :
			" where date(created_date)>=? and date(created_date)<=? and pvh_id = ? ";
		anyWorkQuery +=whereQuery;
		
		//ene heseg dr mash todorihoi arga hemjee avna 
		if(pvhUserRel.getUnitCalculationCost()==0) {
			double unitCalculationCost = getConstSalary(2, pvhUserRel.getDetailId());
			pvhUserRel.setUnitCalculationCost(unitCalculationCost);
		}
		String anyWorkConfirmDTOPath = "com.banqtech.dto.bay.AnyWorkConfirmDTO";
		final Object[] params = dateRange == null ?
				new Object[] {pvhUserRel.getPvhUserRelId()}
				:new Object[] {beginDate,endDate,pvhUserRel.getPvhUserRelId()};
				
		List<AnyWorkConfirmDTO> anyWorkConfirms = (List<AnyWorkConfirmDTO>)coreService.findAll(anyWorkQuery,
				params, anyWorkConfirmDTOPath);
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
												+ " and date(pur.modi_date)>= '"+beginDate+"' "
														+ " and date(pur.modi_date) <='"+endDate+"' ";
			
			
			
			String groupQuery = " group by d.id";
			String orderQuery = "  order by d.order_number ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			String recordQuery = query+" limit ? , ?"; 	
			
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
	        Map<String,String> param = new HashMap<String,String>();
			param.put("delListQuery", delListQuery);
			param.put("deliveryProductClassPath", deliveryProductClassPath);
			param.put("delListUserQuery", delListUserQuery);
			param.put("listUserDTOPath", listUserDTOPath);
			param.put("userId", String.valueOf(userId));
			param.put("beginDate",beginDate);
			param.put("endDate",endDate);
			
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(o->deliveryDTOConsumer.accept(o, param));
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
	 * naagch nariin kusok naasan tsaling bodoh , hiisen kusok ajluudiin jagsaalt avah 
	 * @author Byerikbol Timur 
	 * date  :  2019-05-10 Baybesik
	 * @param obj  bootstrap vue jsiin grid component json object  
	 * @return OrderListDTO  
	 * 
	 * ymar negen aldaa garval shuud null    
	 */
	public GridDataDTO getGluerKusokWorks (String ctx) {
		
		try {
			JSONObject ctxObj= new JSONObject(ctx);
			String pvhKusokDTOPath = "com.banqtech.dto.bay.PvhKusokDTO";
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			long userId = ctxObj.getLong("userId");
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			
			String kusokWorkQuery = " select \r\n" + 
					"  d.kusok_id as kusokId , \r\n" + 
					"  d.user_id as userId ,\r\n" + 
					
					"  d.kusok_status as kusokStatus ,\r\n" + 
					"  d.total_kusok_price as totalKusokPrice , \r\n" + 
					"  d.order_number as orderNumber , \r\n" + 
					"  date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" + 
					"  CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo\r\n" + 
					"  from bay_pvh_kusok d \r\n" + 
					"	left join banqtechcore_user u on d.user_id = u.id  	\r\n" + 
					"	left join bay_delproduct_rel_detail pvh on d.kusok_id = pvh.pvh_kusok_id \r\n" + 
					"   left join bay_pvh_user_rel pur on pvh.id = pur.detail_id \r\n" + 
					"		where  pvh.is_done=2 and \r\n" + 
					"			d.kusok_status in (1,2) \r\n" + 
					"			and pur.user_id="+userId+" 	\r\n" + 
					"			and date(pur.modi_date)>= '"+beginDate+"'  \r\n" + 
					"			and date(pur.modi_date) <='"+endDate+"'\r\n";
			
			String groupQuery = " group by d.kusok_id";
			String orderQuery = "  order by d.order_number ";
			
			kusokWorkQuery =kusokWorkQuery+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+kusokWorkQuery+") t";
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = kusokWorkQuery+" limit ? , ?"; 	
			
			Object [] params = {beginPage,perPage};
			
			List<PvhKusokDTO> pvhList =
					(List<PvhKusokDTO>)coreService.findAll(recordQuery, params, pvhKusokDTOPath);
			pvhList=pvhService.setKusokDetails(pvhList, userId, new String[] {beginDate,endDate});
			GridDataDTO gridData = new GridDataDTO(pvhList, recordCount);
			return gridData;
		}
		catch(Exception e) {
			logger.error("naagchiin kusok ajliig avah uyed aldaa garaa "+e.getMessage());
			e.printStackTrace();
			return null;
		}
	}
	
	
	@SuppressWarnings("unchecked")
	BiConsumer<DeliveryDTO,Map<String,String>> deliveryDTOConsumer = (deliveryDTO,params) -> {
		String beginDate = params.get("beginDate");
		String endDate = params.get("endDate");
		
		String delListQuery = params.get("delListQuery");
		String deliveryProductClassPath = params.get("deliveryProductClassPath");
		
		String delListUserQuery = params.get("delListUserQuery");
		String listUserDTOPath = params.get("listUserDTOPath");
		long userId = Long.valueOf(params.get("userId"));
		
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
		deliveryProducts = workService.setDelproductWorks(deliveryProducts,2,userId,null);
		
		//listduudiin pvh g setleh
		deliveryProducts=pvhService.setDelproductDetails(deliveryProducts, 2,userId,
				new String[] {beginDate,endDate});
		
		deliveryDTO.setDeliveryProducts(deliveryProducts);
		
	};
	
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
					"					and date(ur.modi_date) >= '"+beginDate+"' and date(ur.modi_date)<='"+endDate+"'"+
					"			\r\n" + 
					"			else \r\n" + 
					"				wur.user_id = "+userId+"\r\n and wur.confirmed_done_work_count>0 \r\n" +
					
					"					and date(wur.modi_date) >= '"+beginDate+"' and date(wur.modi_date)<='"+endDate+"'"+
					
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
			
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	     
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	        
			@SuppressWarnings("unchecked")
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(BackendMainQuery.slicerSalaryListQuery,new Object[] {
								beginDate,endDate,deliveryDTO.getDeliveryId()
								
					}, deliveryProductClassPath);
				
				//listiig zuseheer avsan zusegchidiig settelj bna 
				deliveryProducts.parallelStream().forEach(list->{
					List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(delListUserQuery, 
							new Object[] {list.getRelId()}, listUserDTOPath);
					
					listUsers.parallelStream().forEach(u->listUserCalculationConsumer.accept(u,new String[] {beginDate,endDate}));
					
					list.setListUsers(listUsers);
					
				});
				//edgeer ajluudad bugded n nemelt ajiliig n ugch bna 
				deliveryProducts = workService.setDelproductWorks(deliveryProducts,2,userId,new String [] {beginDate,endDate});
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
				constSalaryQuery=" SELECT worker_price from bay_work_price where id \r\n" + 
						"	in (select work_price_id from bay_delproduct_rel_detail where id = "+itemId+")  ";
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
