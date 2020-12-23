package com.banqtech.controller.bay;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.bay.UserLoanDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.core.DeliveryProductRel;
import com.banqtech.model.core.SDelivery;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.bay.BackendOrderSearchService;
import com.banqtech.service.bay.BackendOrderService;
import com.banqtech.service.bay.ClientUserService;
import com.banqtech.service.bay.CurrentDayCalculationService;
import com.banqtech.service.bay.LoanOrderService;
import com.banqtech.service.bay.LoanService;
import com.banqtech.service.bay.SlicerService;
import com.banqtech.service.bay.WareHouseService;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;
@RestController
@RequestMapping("/admin/order")
public class BackendOrderController {
	 @Autowired
	 public BanqtechCoreService banqtechCoreService;
	 @Autowired
	 public ClientUserService clientUserService;
	 @Autowired 
	 public LoanService loanService;
	 @Autowired
	 public BackendOrderService orderService;
	 @Autowired 
	 public WareHouseService wareHouseService;
	 @Autowired
	 LoanOrderService loanOrderService ;
	 @Autowired
	 public BackendOrderSearchService orderSearchService;
	 @Autowired
	 BanqtechCoreService coreService;
	 @Autowired
	 CurrentDayCalculationService currentDayCalculationService;
	 @Autowired
	 SlicerService slicerService;
	 @Autowired
	 JdbcTemplate jdbcTemplate;
	 private static Logger logger = LogManager.getLogger(BackendOrderController.class);
	 private static String orderListQuery = "  SELECT\r\n" + 
				"		r.product_id as deliveryProductId , \r\n" + 
				"		r.delivery_id as deliveryId , \r\n" + 
				"		r.product_price as productPrice , \r\n" + 
				"		r.product_count as productCount,\r\n" +
				"		r.done_count as doneCount,\r\n" +
				"		(r.product_count-r.done_count) as leftCount,\r\n" +
				
				"		r.total_price as totalPrice , \r\n" + 
				"		r.id as relId ,\r\n" + 
				"		r.is_done as isDone ,\r\n" + 
				"		m.measure_name as measureName,\r\n" + 
				"		cl.color_name as colorName,\r\n" + 
				"		c.cat_name as catName ,\r\n" + 
				"		w.warehouse_name as wareHouseName ,\r\n" +
				"		r.warehouse_id as wareHouseId\r\n" +
				"		from del_deliveryproduct_rel r\r\n" + 
				"		left join del_delivery_product p on p.id=r.product_id\r\n" + 
				"		left join bay_product_color cl on p.color_id = cl.id\r\n" + 
				"		left join bay_product_measure m on p.measure_id=m.id\r\n" + 
				"		left join bay_product_category c on p.cat_id = c.id\r\n" + 
				"		left join del_warehouse w on w.id = r.warehouse_id\r\n" + 
				
				"			where r.delivery_id = ? group by r.id  ";
	 public static String listPvhQuery = " select \r\n" + 
				"\r\n" + 
				"	d.id as detailId , \r\n" + 
				"	d.rel_id as relId , \r\n" + 
				"	d.product_id as productId,\r\n" + 
				"	d.product_count as productCount,\r\n" + 
				"	d.product_price as productPrice ,\r\n" + 
				"	d.total_price as totalPrice ,\r\n" + 
				"	d.is_direct as isDirect ,\r\n" + 
				"	(case\r\n" + 
				"		when d.work_price_id is null \r\n" + 
				"			then 0\r\n" + 
				"			else d.work_price_id \r\n" + 
				"	end) as workPriceId, " + 
				"	(case\r\n" + 
				"		when wp.work_price is null \r\n" + 
				"			then 0\r\n" + 
				"			else wp.work_price \r\n" + 
				"	end) as workPrice, " +
				
				"	d.is_done as isDone ,\r\n" + 
				"	cl.color_name as colorName ,\r\n" + 
				"	m.measure_name as measureName , \r\n" + 
				"	c.cat_name as catName,\r\n" + 
				"	w.warehouse_name as wareHouseName, \r\n" + 
				"	d.warehouse_id as wareHouseId \r\n" + 
				"from \r\n" + 
				"	bay_delproduct_rel_detail d \r\n" + 
				"	\r\n" + 
				"	left join del_delivery_product p on p.id=d.product_id\r\n" + 
				"	left join bay_product_category c on c.id = p.cat_id\r\n" + 
				"	left join bay_product_color   cl on cl.id = p.color_id\r\n" + 
				"	left join bay_product_measure m on m.id = p.measure_id\r\n" + 
				"	left join del_warehouse w on d.warehouse_id=w.id\r\n" +
				"	left join bay_work_price wp on d.work_price_id=wp.id\r\n" +
				"	\r\n" + 
				"	where d.rel_id = ? group by d.id  ";
	 public static String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
	 public static String relDetailClassPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
	 @RequestMapping(value="/neworder",method=RequestMethod.POST)
	 public @ResponseBody DeliveryDTO getDeliveryForm(@RequestBody String reqJSON) {
		 DeliveryDTO delivery=null;
		 try {
			 //System.out.println(listPvhQuery);
			 long id = new JSONObject(reqJSON).getLong("deliveryId");
			 //System.out.println("this is super "+id);	
			 if(id==0) {
				 delivery = new DeliveryDTO();
				 //sDelivery.setDeliveryShopId(String.valueOf(1));
			 }
			 else {
				 String hql = " from SDelivery where id=?0 ";
				 SDelivery uDelivery = (SDelivery)banqtechCoreService.getCurrentById(hql,id);
				 delivery = new DeliveryDTO(uDelivery);
			 }
			 
			 return delivery;
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the delivery form problem  "+ e.getMessage());
			 return delivery;
		 }
		 
	 }
	 /**
	  * tuhain zahialga ugch baigaa client baazad baigaa esehiin shalgan bhgui bol shuud null butsana baival 
	  * zeeleer esehiin shalgaad zeel avch boloh esehiin shalgaad ugui bol butsaana tiim bol zahialga burtgegdene 
	  * 
	  * */
	 @RequestMapping(value="/postorder",method=RequestMethod.POST)
	 public String addNewDelivery(@RequestBody DeliveryDTO newDelivery ) throws Exception{
		 //System.out.println(new Gson().toJson(newDelivery));
		 
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 long dbId = newDelivery.getDeliveryId();
		 orderService.saveOrUpdateOrder(newDelivery);
		 //herev zasch baival 
		 if(dbId>0) {
			//herev zasch baigaa tohioldold eronhii zahialgiin status shalgah heregtei
			String hql = " from SDelivery where id=?0 ";
			SDelivery dbDelivery = (SDelivery)banqtechCoreService.getCurrentById(hql,dbId);
			
			if(dbDelivery.getId()>0) {
				//System.out.println("always came");
				Map<String,Integer> map = slicerService.getDeliveryStatus(dbDelivery.getId());
				if(map.containsKey("fullStatus")) {
					int result = map.get("fullStatus");
					if(result==2) {
						System.out.println("conditional came");
						dbDelivery.setDelStatus(result);
						dbDelivery.setPvhStatus(result);
						dbDelivery.setListStatus(result);
					}
				}
				//list status
				if(map.containsKey("deliveryStatus")) {
					int result = map.get("deliveryStatus");
					dbDelivery.setListStatus(result);	
				}
				//pvh status
				if(map.containsKey("pvhStatus")) {
					int result = map.get("pvhStatus");
					dbDelivery.setPvhStatus(result);
					
				}
				coreService.updateObject(dbDelivery);
				
			}
		 }
		 return "success";
	 } 
	 
	 /**
	  * zahialgiin list
	  * @param orderStatus 0 shine , 2 hiigdej baigaa , 3 duussan 
	  * @param ctx
	  * @version 1.0
	  * @Return List<DeliveryDTO> g json string ruu hurvuulj ybuulna 
	  * 
	  * */
	 @RequestMapping(value="/orderlist",method=RequestMethod.POST)
	 public String getOrderList(@RequestBody String ctx) {
		 try {
			 System.out.println(ctx);
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
				 return "norole";
		 	 }
			 
			 JSONObject ctxObj = new JSONObject(ctx);
			 
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 int delStatus = 0;
			 String orderType = ctxObj.getString("orderType");
			 if(orderType.equals("progress")) {
				 delStatus=1;
			 }
			 if(orderType.equals("done")) {
				 delStatus=2;
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String selectQuery = 
					"  select \r\n" + 
					"  d.id as deliveryId , \r\n" + 
					"  d.is_loan as isLoan ,\r\n" + 
					"  d.user_id as userId ,\r\n" + 
					"  d.total_cost as totalProductPrice , \r\n" + 
					"  d.order_number as orderNumber , \r\n" +
					"  d.taken_cost_by_card as takenCostByCard , \r\n" +
					"  d.taken_cost_by_cash as takenCostByCash , \r\n" +
					"  (d.total_cost-(d.taken_cost_by_card+d.taken_cost_by_cash)) as deliveryLoan , \r\n" +
					
					"  date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" + 
					"	d.total_cash as totalCash ,\r\n" + 
					"	(select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 
					"	(select \r\n" + 
					"		count(*) from bay_delproduct_rel_detail rd \r\n" + 
					"			left join del_deliveryproduct_rel r on rd.rel_id=r.id   \r\n" + 
					"			where r.delivery_id=d.id) as pvhCount,\r\n" + 
					"	CONCAT_WS('-',ou.lastname,ou.firstname) as regUserInfo,  \r\n"+
					"	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id "+
								" left join banqtechcore_user ou on d.reg_user_id = ou.id "+
								" where del_status = "+delStatus+" ";
			String sortType =  ctxObj.isNull("sortType") ? null : ctxObj.getString("sortType");
			
			String filter=ctxObj.getString("filter");
			String filterQuery = null;
			if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
					 				+ " ( UPPER(d.order_number) like UPPER('%"+filter+"%') or  "
					 				+ " UPPER(u.firstname) like UPPER('%"+filter+"%') or "
					 				+ " UPPER(u.phonenumber) like UPPER('%"+filter+"%') or "
					 				
					 				+ " UPPER(u.lastname) like UPPER('%"+filter+"%') ) ";
				 
			}
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String dateQuery = null;
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			if(!beginDate.trim().isEmpty()) {
				String dateRange = null;
				if(filterQuery!=null) {
					dateRange = endDate.isEmpty() ?
								"and date(d.created_date) ='"+beginDate+"'" :
								"and date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
				}
				else {
					dateRange = endDate.isEmpty() ?
							" and date(d.created_date) ='"+beginDate+"'" :
							" and date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
				}
				dateQuery = dateRange;
			}
			if(dateQuery!=null) {
				query = query + dateQuery;
			}
			String groupQuery = " group by d.id ";
			String orderQuery = sortType==null ?  "  order by d.id  " : "  order by d.id "+sortType+" " ;
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
			long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = query+" limit ? , ?"; 	
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)banqtechCoreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			//System.out.println("orderListQuery "+orderListQuery);
			String relDetailClassPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
			//System.out.println("listPvhQuery "+listPvhQuery);
			final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
			Consumer<DeliveryProductDTO> pvhConsumer= deliveryProduct -> {
				List<DelProductRelDetailDTO> relDetails =
						(List<DelProductRelDetailDTO>)banqtechCoreService.findAll(listPvhQuery,new Object[] {
							deliveryProduct.getRelId()
						}, relDetailClassPath);
				relDetails.forEach(pvh->{
					//ene ajliig hiih humuusiig oloh
					List<ListUserDTO> pvhWorkers = (List<ListUserDTO>)coreService.findAll(BackendMainQuery.pvhWorkersQuery,
							new Object[] {pvh.getDetailId()},listUserDTOPath);
					pvh.setListUsers(pvhWorkers);
				});
				deliveryProduct.setRelDetails(relDetails);
			};  
			
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)banqtechCoreService.findAll(orderListQuery,new Object[] {
								deliveryDTO.getDeliveryId()
					}, deliveryProductClassPath);
				
				//listiig zuseheer avsan zusegchidiig settelj bna 
				deliveryProducts.parallelStream().forEach(list->{
					List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(BackendMainQuery.delListUserQuery, 
							new Object[] {list.getRelId()}, listUserDTOPath);
					list.setListUsers(listUsers);
				});
				
				//listiin pvh g setelj baigaa heseg
				deliveryProducts.parallelStream().forEach(pvhConsumer);
				//zahialgiin list g setelj baigaa heseg
				deliveryDTO.setDeliveryProducts(deliveryProducts);
			};
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);

			//System.out.println(new Gson().toJson(orderListDTO));
			
			return new Gson().toJson(orderListDTO);
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	 }
	 /**
	  * delgerengui hailtaar ugudul avah
	   
	  * @param ctx
	  * @version 1.0
	  * @Return List<DeliveryDTO> g json string ruu hurvuulj ybuulna 
	  * 
	  * */
	 @RequestMapping(value="/advancedordersearch",method=RequestMethod.POST)
	 public String getAdvancedSearchResult (@RequestBody String ctx) {
		 //System.out.println("the advanced search request camt with following arguments "+ctx);
		 return new Gson().toJson(orderSearchService.getSearchResult(ctx)); 
	 }
	 /**
	  * delgerengui hailtaar statisticiin medeelel avah
	   
	  * @param ctx
	  * @version 1.0
	  * @Return List<DeliveryDTO> g json string ruu hurvuulj ybuulna 
	  * 
	  * */
	 @RequestMapping(value="/getadvancedsearchstatistic",method=RequestMethod.POST)
	 public String getAdvancedSearchStatisticInfo (@RequestBody String ctx) {
		 System.out.println("the advanced search statistic request is came with following params "+ctx);
		 return new Gson().toJson(orderSearchService.getStatisticList(ctx)); 
	 }
	 
	 
	 /**
	  * baraag oloh api
	  * @param catId baraanii turuliin id 
	  * @param colorId baraanii ungiin id
	  * @param measureId baraanii hemjeenii id
	  * @Return FindProductDTO
	  * 
	  * */
	 @RequestMapping(value="/findproduct",method=RequestMethod.POST)
	 public String findProduct(@RequestBody String jsonStr) throws Exception{
		 //System.out.println("the request came from client");
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 JSONObject obj= new JSONObject(jsonStr);
		 long catId=obj.getLong("catId");
		 long colorId = obj.getLong("colorId");
		 long measureId = obj.getLong("measureId");
		 
		 return new Gson().toJson((wareHouseService.findProduct(catId, colorId, measureId))); 
	 }
	 /**
	  * pvh oloh api
	  * @author Byerikbol Timur 
	  * @param colorId pvh ungiin id
	  * @param measureId pvh hemjeenii id
	  * @Return FindProductDTO
	  * 
	  * */
	 @RequestMapping(value="/findpvh",method=RequestMethod.POST)
	 public String findPvh(@RequestBody String jsonStr) throws Exception{
		 //System.out.println("the request came from client");
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 JSONObject obj= new JSONObject(jsonStr);
		 String catQuery = "select id from bay_product_category where cat_name = 'PVH'";
		 long catId = Long.valueOf(banqtechCoreService.getCurrentFieldQuery(catQuery, null));
		 long colorId = obj.getLong("colorId");
		 long measureId = obj.getLong("measureId");
		 
		 return new Gson().toJson((wareHouseService.findProduct(catId, colorId, measureId))); 
	 }
	 
	 /**
	  * zahialgiig duusgah ba baraanuudiin aguulahaas zarlagdah controller 
	  * */
	 @RequestMapping(value="/charge_off_order_products",method=RequestMethod.POST)
	 public String chargeOfOrderProductsFromWareHouse(@RequestBody String chargeOffJSON ) throws Exception{
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 System.out.println("the complete requers came "+chargeOffJSON);
		 JSONObject obj = new JSONObject(chargeOffJSON);
		 String operationType = obj.getString("operationType");
		 long objectId = obj.getLong("objectId");
		 
		 Consumer<DelProductRelDetailDTO> pvhConsumer= currentPvh ->{
			 if(currentPvh.getIsDone()==0) {
				 //(String wareHouseId,String productId,int productCount,double productPrice) {
				 wareHouseService.chargeOffWareHouse(wareHouseService.saveAndGetWareHouseOutHistory(String.valueOf(currentPvh.getWareHouseId()),
						 										String.valueOf(currentPvh.getProductId()), 
						 										currentPvh.getProductCount(), 
						 										currentPvh.getProductPrice()));
				 String setPvhDoneQuery = "update bay_delproduct_rel_detail set is_done = 1 where id=?";
				 banqtechCoreService.updateRecord(setPvhDoneQuery, new Object[] {currentPvh.getDetailId()});
			 }
			 
		 };
		 Consumer<DeliveryProductDTO> listConsumer= currentList ->{
			 
			 wareHouseService.chargeOffWareHouse(wareHouseService.saveAndGetWareHouseOutHistory(String.valueOf(currentList.getWareHouseId()),
					 										String.valueOf(currentList.getDeliveryProductId()), 
					 										currentList.getProductCount(), 
					 										currentList.getProductPrice()));
			 
			 
			 List<DelProductRelDetailDTO> listPvhs =(List<DelProductRelDetailDTO>)
					 banqtechCoreService.findAll(listPvhQuery,new Object[] {
						currentList.getRelId()
			 }, relDetailClassPath);
			 
			 //tuhain listiin pvh - zarlagdah
			 
			 listPvhs.parallelStream().forEach(pvhConsumer);
			 if(currentList.getIsDone()==0) {
			 String setListDoneQuery = "update del_deliveryproduct_rel set is_done = 1 where id=?";
			 	banqtechCoreService.updateRecord(setListDoneQuery, new Object[] {currentList.getRelId()});
			 }
			 
		 };
		 
		 
		 
		 
		 if(operationType.equals("completeOrder")) {//ter chigt n zahialgiig duusgaj baraanuudiin zarlagdah
			 List<DeliveryProductDTO> orderLists =(List<DeliveryProductDTO>)banqtechCoreService.findAll(orderListQuery,new Object[] {
						objectId
			}, deliveryProductClassPath); 
			
			//zahialgiin listuudiig zarlagdah
			orderLists.parallelStream().forEach(listConsumer);
			//completes order itself
			String completeOrderQuery =  " update del_delivery set del_status = 2 where id = ? ";
			banqtechCoreService.updateRecord(completeOrderQuery, new Object[] {objectId});
		 }
		 if(operationType.equals("completeList")) {//zahialgiin tuhain neg listiig zarlagdah
			String hql = "from DeliveryProductRel where id=?0";
			DeliveryProductRel currentList = (DeliveryProductRel)banqtechCoreService.getCurrentById(hql, objectId);
			if(currentList!=null) {
				 wareHouseService.chargeOffWareHouse(wareHouseService.saveAndGetWareHouseOutHistory(String.valueOf(currentList.getWareHouseId()),
							String.valueOf(currentList.getDeliveryProductId()), 
							currentList.getProductCount(), 
							currentList.getProductPrice()));
				 
				 if(currentList.getIsDone()==0) {
						String setListDoneQuery = "update del_deliveryproduct_rel set is_done = 1 where id=?";
						banqtechCoreService.updateRecord(setListDoneQuery, new Object[] {currentList.getId()});
				 }
			}
			
			
			String completeOrderQuery =  " update del_delivery set del_status = ? where id = ? ";
			String deliveryIdQuery = " select delivery_id from del_deliveryproduct_rel where id=?";
			String deliveryId = banqtechCoreService.getCurrentFieldQuery(deliveryIdQuery, new Object[] {objectId});
			int delStatus = orderService.orderCanBeDone(Long.valueOf(deliveryId)) ? 2 : 1;
			
			banqtechCoreService.updateRecord(completeOrderQuery, new Object[] {delStatus,deliveryId});
			
			
		 }
		 if(operationType.equals("completePvh")) {//zahialgiin tuhain neg pvh zarlagdah
			String hql = "from DelProductDetail where id=?0";
			DelProductDetail currentPvh = (DelProductDetail)banqtechCoreService.getCurrentById(hql, objectId);
			if(currentPvh!=null) {
				 wareHouseService.chargeOffWareHouse(wareHouseService.saveAndGetWareHouseOutHistory(String.valueOf(currentPvh.getWareHouseId()),
							String.valueOf(currentPvh.getProductId()), 
							currentPvh.getProductCount(), 
							currentPvh.getProductPrice()));
				 if(currentPvh.getIsDone()==0) {
					 String setListDoneQuery = "update bay_delproduct_rel_detail set is_done = 1 where id=?";
					 banqtechCoreService.updateRecord(setListDoneQuery, new Object[] {currentPvh.getId()});
				 }	 
			}
			String completeOrderQuery =  " update del_delivery set del_status = ? where id = ? ";
			String deliveryIdQuery = " select \r\n" + 
					"r.delivery_id \r\n" +
					
					"from del_deliveryproduct_rel r \r\n" + 
					"left join bay_delproduct_rel_detail d on r.id=d.rel_id \r\n" + 
					"where d.id = ? limit 0 , 1";
			
			String deliveryId = banqtechCoreService.getCurrentFieldQuery(deliveryIdQuery, new Object[] {objectId});
			
			if(deliveryId!=null) {
				boolean result = orderService.orderCanBeDone(Long.valueOf(deliveryId));
				int delStatus = result ? 2 : 1;
				
				banqtechCoreService.updateRecord(completeOrderQuery, new Object[] {delStatus,deliveryId});
				
				if(result) {
					return "complete";
				}
			}
			
		 }
		 return "success";
	 } 
	 
	 /**
	  * baraanii aguulahiin odoogiin uldegdeliig oloh api  
	  * @param wareHouseId aguulahiin id 
	  * @param productId baraanii id
	  * */
	 @RequestMapping(value="/getbalance",method=RequestMethod.POST)
	 public String getLastBalanceOfProduct(@RequestBody String jsonStr) throws Exception{
		 //System.out.println("the request came from client");
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 JSONObject obj= new JSONObject(jsonStr);
		 long wareHouseId=obj.getLong("wareHouseId");
		 long productId = obj.getLong("productId");
		 return String.valueOf(wareHouseService.getParticularWarehouseParticularProduct(wareHouseId,productId));
	 }
	 
	 
	 
	 
	 
	 /**
	  * tuhain clientiin zeel avch boloh esehiig shalgah 
	  * @param userId zeel husch bui clientiin id
	  * @param userLoan husch bui zeeliin hemjee
	  * @return UserLoanDTO g json bolgoj ybuulna
	  * */
	 @RequestMapping(value="/checkloan",method=RequestMethod.POST)
	 public String checkLoan(@RequestBody String checkLoanJSON ) throws Exception{
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 JSONObject obj = new JSONObject(checkLoanJSON);
		 long userId = obj.getLong("userId");
		 double loan = obj.getDouble("userLoan");
		 
		 //herev zeeltei bol zeel avch boloh esehiin shalgaj bna 
		 UserLoanDTO result=loanService.isUserPossibleToBorrow(userId, loan);
		 return new Gson().toJson(result);
	 }
	 
	 /**
	  * hereglegch zeel tuluh 
	  * @param userId zeel husch bui clientiin id
	  * @param userLoan tulj bui zeeliin hemjee
	  * @param userDescription tulj bui zeeliin tailbar
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	
	 @RequestMapping(value="/payloan",method=RequestMethod.POST)
	 public String payLoanDuringTheOrdering(@RequestBody String checkLoanJSON ) throws Exception{
		  try {
			  String controllerResult = "success";
			  if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) { //zuvun admin,manager,operator ene
				   
				  return "norole";
			  } 
			  JSONObject obj = new JSONObject(checkLoanJSON);
			  long userId = obj.getLong("userId");
			  double loan =obj.getDouble("userLoan");
			  String loanDescription =obj.getString("loanDescription");
			  
			  boolean payLoanResult=loanService.payLoan(String.valueOf(userId),loan, null,loanDescription);
			  controllerResult=payLoanResult ? "success" : "error";
			  
			  return controllerResult;
		  } 
		  catch(Exception e) {
			  logger.error("zeel tuluh uyed aldaa garlaa "+ e.getMessage()); 
					  return "error";	
		  }
	 }
	 
	 /**
	  * zahialgiin pvh ustgah
	  *  
	  * @param delIndexes ustgah pvh giin id nuudiig aguulsan json array
	  *
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	
	 @RequestMapping(value="/deletepvh",method=RequestMethod.POST)
	 public String deleteOrderPvh(@RequestBody String delJSON ) throws Exception{
		  try {
			  orderService.deletePvh(new JSONObject(delJSON).getJSONArray("delIndexes"));
			  return "success";
		  } 
		  catch(Exception e) {
			  logger.error("pvh ustgah uyed aldaa "+ e.getMessage()); 
					  return "error";	
		  }
	 }
	 /**
	  * zahialgiin pvh ustgah
	  *  
	  * @param delIndexes ustgah pvh giin id nuudiig aguulsan json array
	  *
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	
	 @RequestMapping(value="/deletelistwork",method=RequestMethod.POST)
	 public String deleteListWork(@RequestBody String delJSON ) throws Exception{
		  try {
			  orderService.deleteListWork(new JSONObject(delJSON).getJSONArray("delIndexes"));
			  return "success";
		  } 
		  catch(Exception e) {
			  logger.error("zuseltiin ajil ustgah uyed aldaa : "+ e.getMessage()); 
					  return "error";	
		  }
	 }
	 /**
	  * zahialgiin list ustgah
	  *  
	  * @param delIndexes ustgah listiin  id nuudiig aguulsan json array
	  *
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	
	 @RequestMapping(value="/deletelist",method=RequestMethod.POST)
	 public String deleteList(@RequestBody String delJSON ) throws Exception{
		  try {
			  orderService.deleteList(new JSONObject(delJSON).getJSONArray("delIndexes"));
			  return "success";
		  } 
		  catch(Exception e) {
			  logger.error("list ustgah uyed aldaa : "+ e.getMessage()); 
					  return "error";	
		  }
	 }
	 
	 
	 /**
	  * zahialgiin zeel tulultiin jagsaalt avah
	  * @param String ctx bootstap table generated json string
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	 @RequestMapping(value="/orderloanlist",method=RequestMethod.POST)
	 public GridDataDTO getOrderLoanList(@RequestBody String ctx ) throws Exception{
		  try {
			  return loanOrderService.getOrderLoanList(ctx);
		  } 
		  catch(Exception e) {
			  logger.error("zahialgiin jagsaalt avah uyed aldaa garlaa: "+ e.getMessage()); 
			  return null;
		  }
	 }
	 /**
	  * zahialgiin zeel tulultiin jagsaalt avah
	  * @param String ctx bootstap table generated json string
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	 @RequestMapping(value="/postorderloan",method=RequestMethod.POST)
	 public String postOrderLoan(@RequestBody String newOrderLoanJson ) throws Exception{
		  try {
			  return loanOrderService.saveOrUpdateOrderLoan(newOrderLoanJson) ? "success" : "error";
		  } 
		  catch(Exception e) {
			  logger.error("zahialgiin jagsaalt avah uyed aldaa garlaa: "+ e.getMessage()); 
			  return "error";
		  }
	 }
	 
	 //for the current day calculation
	 /**
	  * zahialgiin zeel tulultiin jagsaalt avah
	  * @date 2020-06-21 Baybesik
	  * @author Timur uli Byerikbol
	  * @param String beginDate tootsoo hiih ehnii udur
	  * @param String endDate tootsoo hiin suuliin udur
	  * @return Map<String,Object> tuhain uduriin tootsoonii medeeleliig butsaana 
	  * @Exception buh turliin aldaanuudiig barina barigdval shuud null butsaana 
	  * */
	 @RequestMapping(value="/getcurrentdaycalc",method=RequestMethod.POST)
	 public Map<String,Map<String,Object>> getCurrentDayCalculationInfo(@RequestBody String param ){
		  try {
			  System.out.println("==current day calculation is started== "+param);
			  JSONObject jsonObj = new JSONObject(param);
			  String beginDate = jsonObj.getString("beginDate");
			  String endDate = jsonObj.getString("endDate");
			  Map<String,Map<String,Object>> calcInfo = new HashMap<String,Map<String,Object>>();
			  //begining of the delivery
			  calcInfo.put("deliveryCalc",
					  currentDayCalculationService
					  .getCurrentDayCalculationInfo("del_delivery", "delivery", beginDate, endDate));
			  //begining of the kusok
			  calcInfo.put("kusokCalc",
					  currentDayCalculationService
					  .getCurrentDayCalculationInfo("bay_pvh_kusok", "kusok", beginDate, endDate));
			  //begining loan pay back
			  calcInfo.put("loanCalc",
					  currentDayCalculationService
					  .getCurrentDayCalculationInfo("bay_order_loan", "loan", beginDate, endDate));
			  
			  return calcInfo;
		  } 
		  catch(Exception e) {
			  logger.error("tuhain uduriin cassin tootsoonii medeelel avhad aldaa uuslee: "+ e.getMessage()); 
			  return null;
		  }
	 }
	 
	 /**
	  * belgili bir clienttin nesie algan ahbaratin koru
	  * @author Timur uli Berikol Astana 2020-10-07
	  * @param userId nesiesin koreu hajet cliettin bazadagi id 
	  * @return eger hate shihsa null nemese ahbaratti json retinde jiberedi
	  * */
	 
	 @RequestMapping(value="/currentloaninfo",method=RequestMethod.POST)
	 public Map<String,Object> getCurrentLoanInfo(@RequestBody String loanJson){
		  try {
			  JSONObject lJSON=new JSONObject(loanJson);
			  long userId = lJSON.getLong("userId");
			  String beginDate = lJSON.getString("beginDate");
			  String endDate = lJSON.getString("endDate");
			  
			  System.out.println("jeke client nesie ahbaratin aluga request keldi "+userId);
			  //System.out.println(new Gson().toJson(loanOrderService.getParticularUserLoanSum(userId)));
			  return loanOrderService.getParticularUserLoanSum(userId,beginDate,endDate);
			  
		  } 
		  catch(Exception e) {
			  logger.error("zahialgiin jagsaalt avah uyed aldaa garlaa: "+ e.getMessage()); 
			  return null;
		  }
	 }
	 @RequestMapping(value="/loginedloaninfo",method=RequestMethod.POST)
	 public Map<String,Object> getLogniedClientLoanInfo(){
		  try {
			  
			  System.out.println("client ozinnin nesie ahbaratin aladi ");
			  //System.out.println(new Gson().toJson(loanOrderService.getParticularUserLoanSum(userId)));
			  return loanOrderService.getParticularUserLoanSum(coreService.getLoginedUser().getId(),
					  "no-date","no-date");
			  
			  
		  } 
		  catch(Exception e) {
			  logger.error("zahialgiin jagsaalt avah uyed aldaa garlaa: "+ e.getMessage()); 
			  return null;
		  }
	 }
	 @RequestMapping(value="/searchuser/{info}",method=RequestMethod.GET)
	 public List getUserList(@PathVariable String info){
		  try {
			  System.out.println("client ahbarat alatin request ");
			  
			  return orderService.getClient(info);
			  
			  
		  } 
		  catch(Exception e) {
			  logger.error("zahialgiin jagsaalt avah uyed aldaa garlaa: "+ e.getMessage()); 
			  return null;
		  }
	 }
	 
	 
	 
	 
}
