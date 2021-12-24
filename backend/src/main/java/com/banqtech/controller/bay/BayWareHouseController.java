package com.banqtech.controller.bay;

import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.banqtech.dto.bay.FoundProductDTO;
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
	SimpleDateFormat defaultDateFormat;
	@Autowired	
	BanqtechCoreService banqtechCoreService;
	private static Logger logger = LogManager.getLogger(SpringBootVuejsApplication.class);
	//sayhan tsenegelsen baraan
	@RequestMapping(value="/to_old",method=RequestMethod.POST)
	public void toOld(@RequestBody String jsonStr) throws Exception {
		 if(banqtechCoreService.hasRole(new String[] {"ADMIN","OPERATOR"})) {
			 JSONObject obj = new JSONObject(jsonStr);
			 long wareHouseId = obj.getLong("wareHouseId");
			 String type = obj.getString("type").trim();
			 String tableName = type.equals("in") ? "del_warehouse_product_rel" : "bay_warehouse_product_out_rel";
			 String updateQuery = "update "+tableName+" set is_new= ? where warehouse_id=?";
			 banqtechCoreService.updateRecord(updateQuery, new Object[] {0,wareHouseId});
	 	 }
		//System.out.println("the olding request is came ");
		
	}
	@RequestMapping(value="/getwarehouseproducts",method=RequestMethod.POST)
	public Object getWareHouseProducts(@RequestBody String jsonStr) throws Exception {
		//logger.info("aguulahiin baraanii jagsaalt avah huselt ");
		if(!banqtechCoreService.hasRole(new String[] {"ADMIN","OPERATOR"})) {logger.error("erhiin tuvshin hureltsehgui bna"); return "no_role";}
		return new Gson().toJson(wareHouseService.getWareHouseProductStaticList(jsonStr));
	}
	//aguulahiin tsenegleltiin tuuh avah api (OK)
	@RequestMapping(value="/chargelist",method=RequestMethod.POST)
	public Object getChargeList(@RequestBody String ctx) {
		try {
			 logger.info("orlogiin tuuh avah api huselt irlee gj");
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","OPERATOR"})) {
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
			 
			 String selectQuery = " select \r\n" + 
				 		"cl.color_name as productName , \r\n" +
				 		"c.cat_name as catName , \r\n" +
				 		"ms.measure_name as measureName , \r\n" +
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		"date_format(rel.charge_date,'%Y-%m-%d') as chargeDate , \r\n" + 
				 		"date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n"; 
			 
			 String query="from del_warehouse_product_rel rel \r\n" + 
				 		    "   left join del_delivery_product p on p.id = rel.product_id \r\n "
				 		    + " left join bay_product_category c on c.id = p.cat_id  " 
				 		    + " left join bay_product_color cl on cl.id = p.color_id  "
				 		    + " left join bay_product_measure ms on ms.id = p.measure_id  ";
			 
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
				 		+ " UPPER(cl.color_name) like UPPER('%"+filter+"%') or UPPER(c.cat_name) like UPPER('%"+filter+"%')  ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			 
			 String sumOfProductPriceQuery = "select sum(rel.product_price * rel.product_count) "+query;
			 //System.out.println(sumOfProductPriceQuery);
			 double sumOfProductPrice = banqtechCoreService.queryForSum(sumOfProductPriceQuery, null);
			 String sumOfProductCountQuery = "select sum(rel.product_count) "+query;
			 long sumOfProductCount= (long)banqtechCoreService.queryForSum(sumOfProductCountQuery, null);
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by cl.color_name ";
			 
			 query = selectQuery+query+ groupQuery + orderQuery;
			 String recordQuery = query+" limit ? , ?"; 
			 
			 //System.out.println(recordQuery);
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 GridDataDTO gridDataDTO = new GridDataDTO(resultList, recordCount);
			 WareHouseTransactionDTO resultDTO = new WareHouseTransactionDTO(null,sumOfProductPrice,0,sumOfProductCount);
			 resultDTO.setDataList(gridDataDTO);
			 return new Gson().toJson(resultDTO);
			 
			 
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
	
	//dunguj tsenegelsen baraanuudiin jagsaalt avah api (OK)
	@RequestMapping(value="/getrecentproducts",method=RequestMethod.POST)
	public Object getRecentProducts(@RequestBody String ctx) {
		try {
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","OPERATOR"})) {
				 logger.error("hereglegchiin erhiin tuvshin hureltsehgui bna ");
				 return "norole";
		 	 }
			 //System.out.println("recent products ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 
			 String selectQuery = " select \r\n" + 
				 		"cl.color_name as productName , \r\n" +
				 		"c.cat_name as catName , \r\n" +
				 		"ms.measure_name as measureName , \r\n" +
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		" DATE_FORMAT(rel.charge_date,'%Y-%m-%d') as chargeDate , \r\n" + 
				 		" date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n";
			 
			String query="from del_warehouse_product_rel rel \r\n" + 
				 		" left join del_delivery_product p on p.id = rel.product_id "+
				 		" left join bay_product_category c on c.id = p.cat_id " +
				 		" left join bay_product_color cl on cl.id = p.color_id " +
				 		" left join bay_product_measure ms on ms.id = p.measure_id "
				 		
				 		+ " where is_new = 1 and rel.warehouse_id="+wareHouseId+" \r\n" ;
			
			
			 String sumOfProductPriceQuery = "select sum(rel.product_price * rel.product_count) "+query + " and rel.product_count > 0 ";
			 double sumOfProductPrice = banqtechCoreService.queryForSum(sumOfProductPriceQuery, null);
			 String sumOfProductCountQuery = "select sum(rel.product_count) "+query +  " and rel.product_count > 0 ";
			 long sumOfProductCount= (long)banqtechCoreService.queryForSum(sumOfProductCountQuery, null);
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and  "
				 		+ " UPPER(cl.color_name) like UPPER('%"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			
			 
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by cl.color_name ";
			 
			 query = query+ groupQuery + orderQuery;
			 String recordQuery = selectQuery+query+" limit ? , ?"; 		
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+selectQuery+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 
			 GridDataDTO gridDataDTO = new GridDataDTO(resultList, recordCount);
			 WareHouseTransactionDTO resultDTO = new WareHouseTransactionDTO(null,sumOfProductPrice,0,sumOfProductCount);
			 resultDTO.setDataList(gridDataDTO);
			 
			 return new Gson().toJson(resultDTO);
			 
			 
			 
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 System.err.println(" aguulah tsenegleh uyed uussen aldaa " + e.getMessage());
			 return null;
		 }
	}
	
	//aguulahiin zarlagdaltiin tuuh avah api (OK)
	@RequestMapping(value="/chargeoutlist",method=RequestMethod.POST)
	public Object getChargeOffList(@RequestBody String ctx) {
		try {
			 logger.info("orlogiin tuuh avah api huselt irlee gj");
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","OPERATOR"})) {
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
			 
			 String selectQuery = " select \r\n" + 
				 		"cl.color_name as productName , \r\n" +
				 		"c.cat_name as catName , \r\n" +
				 		"ms.measure_name as measureName , \r\n" +
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		"date_format(rel.charge_off_date,'%Y-%m-%d') as chargeOffDate , \r\n" + 
				 		"date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n";
			 
			 String query="from bay_warehouse_product_out_rel rel \r\n" + 
				 		"	left join del_delivery_product p on p.id = rel.product_id \r\n "+
				 		"	left join bay_product_category c on c.id = p.cat_id \r\n" +
				 		"	left join bay_product_color cl on cl.id = p.color_id \r\n" +
				 		"	left join bay_product_measure ms on ms.id = p.measure_id \r\n";
			 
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
				 		+ " UPPER(cl.color_name) like UPPER('%"+filter+"%') or UPPER(c.cat_name) like UPPER('%"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			 
			 String sumOfProductPriceQuery = "select sum(rel.product_price * rel.product_count) "+query;
			 //System.out.println(sumOfProductPriceQuery);
			 double sumOfProductPrice = banqtechCoreService.queryForSum(sumOfProductPriceQuery, null);
			 String sumOfProductCountQuery = "select sum(rel.product_count) "+query;
			 long sumOfProductCount= (long)banqtechCoreService.queryForSum(sumOfProductCountQuery, null);
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by cl.color_name ";
			 
			 query =selectQuery+query+ groupQuery + orderQuery;
			 String recordQuery = query+" limit ? , ?"; 
			 //System.out.println(recordQuery);
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 GridDataDTO gridDataDTO = new GridDataDTO(resultList, recordCount);
			 WareHouseTransactionDTO resultDTO = new WareHouseTransactionDTO(null,sumOfProductPrice,0,sumOfProductCount);
			 resultDTO.setDataList(gridDataDTO);
			 
			 return new Gson().toJson(resultDTO);
			 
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
			 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","OPERATOR"})) {
				 logger.error("hereglegchiin erhiin tuvshin hureltsehgui bna ");
				 return "norole";
		 	 }
			 //System.out.println("recent products ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 
			 String selectQuery = " select \r\n" + 
				 		"cl.color_name as productName , \r\n" +
				 		"c.cat_name as catName , \r\n" +
				 		"ms.measure_name as measureName , \r\n" +
				 		
				 		"rel.product_count as productCount , \r\n" + 
				 		"rel.product_price as productPrice ,\r\n" + 
				 		"(rel.product_price * rel.product_count) as totalPrice ,\r\n" + 
				 		" rel.defination as defination ,\r\n" + 
				 		" DATE_FORMAT(rel.charge_off_date,'%Y-%m-%d') as chargeOffDate , \r\n" + 
				 		" date_format(rel.created_date,'%Y-%m-%d %H:%i:%s') as createdDate\r\n" ; 
			 
			String query="from bay_warehouse_product_out_rel rel \r\n" + 
				 		"	left join del_delivery_product p on p.id = rel.product_id "+
				 		"	left join bay_product_category c on c.id = p.cat_id "+
				 		"	left join bay_product_color cl on cl.id = p.color_id " +
				 		"	left join bay_product_measure ms on ms.id = p.measure_id "
				 		
				 		+ " where is_new = 1 and rel.warehouse_id="+wareHouseId+" \r\n" ;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and  "
				 		+ " UPPER(cl.color_name) like UPPER('%"+filter+"%') ";
			 }
			 if(filterQuery!=null) {
				query=query+filterQuery;
			 }
			
			 String sumOfProductPriceQuery = "select sum(rel.product_price * rel.product_count) "+query;
			 //System.out.println(sumOfProductPriceQuery);
			 double sumOfProductPrice = banqtechCoreService.queryForSum(sumOfProductPriceQuery, null);
			 String sumOfProductCountQuery = "select sum(rel.product_count) "+query;
			 long sumOfProductCount= (long)banqtechCoreService.queryForSum(sumOfProductCountQuery, null);
			 
			 
			 String groupQuery = " group by rel.id ";
			 String orderQuery = "  order by cl.color_name ";
			 
			 query = selectQuery+query+ groupQuery + orderQuery;
			 
			 String recordQuery = query+" limit ? , ?"; 		
			 List<Map<String,Object>> resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			 String countQuery = "select count(*) from ("+query+") t";
			 long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			 GridDataDTO gridDataDTO = new GridDataDTO(resultList, recordCount);
			 WareHouseTransactionDTO resultDTO = new WareHouseTransactionDTO(null,sumOfProductPrice,0,sumOfProductCount);
			 resultDTO.setDataList(gridDataDTO);
			 
			 return new Gson().toJson(resultDTO);
			 
		 }
		 catch(Exception e) {
			 System.err.println("aguualahiin tsenegleh uyed aladaa garlaa "+ e.getMessage());
			 return null;
		 }
	}
	@RequestMapping(value="/findproduct",method = RequestMethod.POST)
	public FoundProductDTO findProduct(@RequestBody String searchJSON) throws Exception{
		//System.out.println("request JSON "+searchJSON);
		JSONObject obj = new JSONObject(searchJSON);
		long catId = obj.getLong("catId");
		long colorId = obj.getLong("colorId");
		long measureId = obj.getLong("measureId");
		
		return wareHouseService.findProduct(catId, colorId, measureId);
	}
	@RequestMapping(value="/getcurrentdate",method=RequestMethod.GET)
	public String getCurrentDate() {
		return defaultDateFormat.format(new Date());
	}

	
}
