package com.banqtech.controller.bay;

import java.util.List;
import java.util.Map;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.SpringBootVuejsApplication;
import com.banqtech.dto.bay.WareHouseTransactionDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.service.bay.WareHouseService;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;

@RestController()
@RequestMapping("/admin/bay_warehouse")
public class BayWareHouseController {
	@Autowired 
	WareHouseService wareHouseService;
	@Autowired	
	BanqtechCoreService banqtechCoreService;
	private static Logger logger = LogManager.getLogger(SpringBootVuejsApplication.class);
	//sayhan tsenegelsen baraan
	@RequestMapping(value="/to_old",method=RequestMethod.POST)
	public void toOld(@RequestBody String jsonStr) throws Exception {
		 if(banqtechCoreService.hasRole(new String[] {"ADMIN"})) {
			 JSONObject obj = new JSONObject(jsonStr);
			 long wareHouseId = obj.getLong("wareHouseId");
			 String type = obj.getString("type").trim();
			 String tableName = type.equals("in") ? "del_warehouse_product_rel" : "del_warehouse_product_out_rel";
			 String updateQuery = "update "+tableName+" set is_new= ? where warehouse_id=?";
			 banqtechCoreService.updateRecord(updateQuery, new Object[] {0,wareHouseId});
	 	 }
		//System.out.println("the olding request is came ");
		
	}
	@RequestMapping(value="/getwarehouseproducts",method=RequestMethod.POST)
	public Object getWareHouseProducts(@RequestBody String jsonStr) throws Exception {
		logger.info("aguulahiin baraanii jagsaalt avah huselt ");
		if(!banqtechCoreService.hasRole(new String[] {"ADMIN"})) {logger.error("erhiin tuvshin hureltsehgui bna"); return "no_role";}
		return wareHouseService.getWareHouseProductStaticList(jsonStr);
	}
	//aguulahiin tsenegleltiin tuuh avah api
	@RequestMapping(value="/chargelist",method=RequestMethod.POST)
	public Object getChargeList(@RequestBody String ctx) {
		try {
			 logger.info("orlogiin tuuh avah api huselt irlee gj");
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN"})) {
				 logger.error("hereglegchiin erhiin tuvshin hureltsehgui bna ");
				 return "norole";
		 	 }
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 String dateQuery = null;
			 String beginDate = ctxObj.getString("beginDate");
			 String endDate = ctxObj.getString("endDate");
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 String initFilter = null;
			 if(beginDate.trim().isEmpty() || endDate.trim().isEmpty()) {
				 logger.error("shuultiig harahiin tuld zaaval ehnii ba tugsguliin date songoh shaardlagatai");
				 return "no_date_choosen";
			 }
			 
			 String query = " select \r\n" + 
				 		"p.product_name as productName , \r\n" + 
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		"date_format(rel.charge_date,'%Y-%m-%d') as chargeDate , \r\n" + 
				 		"date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n" + 
				 		"from del_warehouse_product_rel rel \r\n" + 
				 		"	left join del_delivery_product p on p.id = rel.product_id\r\n" ;
			 
			 if(wareHouseId>0) {
				 initFilter = " where  rel.warehouse_id = "+wareHouseId+" ";
			 }
			 query = initFilter!=null ? query+=initFilter : query;
			 
			 if(beginDate.trim().isEmpty() || endDate.isEmpty()) {
				 return "no-date";
			 }
			 
			 if(!beginDate.trim().isEmpty()) {
				 String dbEndDate=!endDate.trim().isEmpty() ? endDate : beginDate;
				 String wareHouseQuery = initFilter!=null ? " and " : " where ";
				 dateQuery = " "+wareHouseQuery+"  date(rel.charge_date) >= '"+beginDate+"' and date(rel.charge_date) <='"+dbEndDate+"'";
			 }
			 if(dateQuery!=null) {
				 query = query + dateQuery;
			 }
			 
			 String filter=ctxObj.getString("filter");
			 //System.out.println("this is the filter "+filter);
			 String filterQuery = null;
			
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
				 		+ " UPPER(p.product_name) like UPPER('"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by p.product_name ";
			 
			 query = query+ groupQuery + orderQuery;
			 String recordQuery = query+" limit ? , ?"; 
			 //System.out.println(recordQuery);
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 double sumOfPrice = 0;
			 long sumOfProductCount=0;
			 for(Map row:resultList) {
				 sumOfPrice+=Double.parseDouble(row.get("totalPrice").toString());
				 sumOfProductCount+=Double.parseDouble(row.get("productCount").toString());
			 }
			 return new Gson().toJson(new WareHouseTransactionDTO(resultList,sumOfPrice,recordCount,sumOfProductCount));
			 
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
	
	//dunguj tsenegelsen baraanuudiin jagsaalt avah api
	@RequestMapping(value="/getrecentproducts",method=RequestMethod.POST)
	public Object getRecentProducts(@RequestBody String ctx) {
		try {
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN"})) {
				 logger.error("hereglegchiin erhiin tuvshin hureltsehgui bna ");
				 return "norole";
		 	 }
			 //System.out.println("recent products ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 
			 String query = " select \r\n" + 
				 		"p.product_name as productName , \r\n" + 
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		" DATE_FORMAT(rel.charge_date,'%Y-%m-%d') as chargeDate , \r\n" + 
				 		" date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n" + 
				 		"from del_warehouse_product_rel rel \r\n" + 
				 		"	left join del_delivery_product p on p.id = rel.product_id"
				 		+ " where is_new = 1 and rel.warehouse_id="+wareHouseId+" \r\n" ;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and  "
				 		+ " UPPER(p.product_name) like UPPER('"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by p.product_name ";
			 
			 query = query+ groupQuery + orderQuery;
			 String recordQuery = query+" limit ? , ?"; 		
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 double sumOfPrice = 0;
			 long sumOfProductCount=0;
			 for(Map row:resultList) {
				 sumOfPrice+=Double.parseDouble(row.get("totalPrice").toString());
				 sumOfProductCount+=Double.parseDouble(row.get("productCount").toString());
			 }
			 //System.out.println("this is very important "+new Gson().toJson(new WareHouseTransactionDTO(resultList,sumOfPrice,recordCount)));
			 return new Gson().toJson(new WareHouseTransactionDTO(resultList,sumOfPrice,recordCount,sumOfProductCount));
			 
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
	
	//aguulahiin zarlagdaltiin tuuh avah api
	@RequestMapping(value="/chargeoutlist",method=RequestMethod.POST)
	public Object getChargeOffList(@RequestBody String ctx) {
		try {
			 logger.info("orlogiin tuuh avah api huselt irlee gj");
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN"})) {
				 logger.error("hereglegchiin erhiin tuvshin hureltsehgui bna ");
				 return "norole";
		 	 }
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 String dateQuery = null;
			 String beginDate = ctxObj.getString("beginDate");
			 String endDate = ctxObj.getString("endDate");
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 String initFilter = null;
			 if(beginDate.trim().isEmpty() || endDate.trim().isEmpty()) {
				 logger.error("shuultiig harahiin tuld zaaval ehnii ba tugsguliin date songoh shaardlagatai");
				 return "no_date_choosen";
			 }
			 
			 String query = " select \r\n" + 
				 		"p.product_name as productName , \r\n" + 
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		"date_format(rel.charge_off_date,'%Y-%m-%d') as chargeOffDate , \r\n" + 
				 		"date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n" + 
				 		"from bay_warehouse_product_out_rel rel \r\n" + 
				 		"	left join del_delivery_product p on p.id = rel.product_id\r\n" ;
			 
			 if(wareHouseId>0) {
				 initFilter = " where  rel.warehouse_id = "+wareHouseId+" ";
			 }
			 query = initFilter!=null ? query+=initFilter : query;
			 
			 if(beginDate.trim().isEmpty() || endDate.isEmpty()) {
				 return "no-date";
			 }
			 
			 if(!beginDate.trim().isEmpty()) {
				 String dbEndDate=!endDate.trim().isEmpty() ? endDate : beginDate;
				 String wareHouseQuery = initFilter!=null ? " and " : " where ";
				 dateQuery = " "+wareHouseQuery+"  date(rel.charge_off_date) >= '"+beginDate+"' and date(rel.charge_off_date) <='"+dbEndDate+"'";
			 }
			 if(dateQuery!=null) {
				 query = query + dateQuery;
			 }
			 
			 String filter=ctxObj.getString("filter");
			 //System.out.println("this is the filter "+filter);
			 String filterQuery = null;
			
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
				 		+ " UPPER(p.product_name) like UPPER('"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by p.product_name ";
			 
			 query = query+ groupQuery + orderQuery;
			 String recordQuery = query+" limit ? , ?"; 
			 //System.out.println(recordQuery);
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 double sumOfPrice = 0;
			 long sumOfProductCount=0;
			 for(Map row:resultList) {
				 sumOfPrice+=Double.parseDouble(row.get("totalPrice").toString());
				 sumOfProductCount+=Double.parseDouble(row.get("productCount").toString());
			 }
			 return new Gson().toJson(new WareHouseTransactionDTO(resultList,sumOfPrice,recordCount,sumOfProductCount));
			 
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
	//dunguj aguulahaas zarlagadsan baraanuudiin jagsaalt avah api
	@RequestMapping(value="/getrecentchargeoffproducts",method=RequestMethod.POST)
	public Object getRecentChargeOffProducts(@RequestBody String ctx) {
		try {
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN"})) {
				 logger.error("hereglegchiin erhiin tuvshin hureltsehgui bna ");
				 return "norole";
		 	 }
			 //System.out.println("recent products ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 
			 String query = " select \r\n" + 
				 		"p.product_name as productName , \r\n" + 
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		" rel.defination as defination ,\r\n" + 
				 		" DATE_FORMAT(rel.charge_off_date,'%Y-%m-%d') as chargeOffDate , \r\n" + 
				 		" date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n" + 
				 		"from bay_warehouse_product_out_rel rel \r\n" + 
				 		"	left join del_delivery_product p on p.id = rel.product_id"
				 		+ " where is_new = 1 and rel.warehouse_id="+wareHouseId+" \r\n" ;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and  "
				 		+ " UPPER(p.product_name) like UPPER('"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by p.product_name ";
			 
			 query = query+ groupQuery + orderQuery;
			 String recordQuery = query+" limit ? , ?"; 		
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 double sumOfPrice = 0;
			 long sumOfProductCount=0;
			 for(Map row:resultList) {
				 sumOfPrice+=Double.parseDouble(row.get("totalPrice").toString());
				 sumOfProductCount+=Double.parseDouble(row.get("productCount").toString());
			 }
			 //System.out.println("this is very important "+new Gson().toJson(new WareHouseTransactionDTO(resultList,sumOfPrice,recordCount)));
			 return new Gson().toJson(new WareHouseTransactionDTO(resultList,sumOfPrice,recordCount,sumOfProductCount));
			 
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}


	
}
