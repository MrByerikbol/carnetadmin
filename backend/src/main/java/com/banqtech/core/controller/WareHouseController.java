package com.banqtech.core.controller;

import java.text.SimpleDateFormat;
import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.bay.service.WareHouseService;
import com.banqtech.core.dto.GridDataDTO;
import com.banqtech.core.model.WareHouse;
import com.banqtech.core.model.WareHouseProductOutRel;
import com.banqtech.core.model.WareHouseProductRel;
import com.banqtech.core.service.BanqtechCoreService;

@RestController()
@RequestMapping("/admin/delivery")
public class WareHouseController {
	@Autowired	
	BanqtechCoreService banqtechCoreService;
	@Autowired 
	WareHouseService wareHouseService;
	
	//aguulahad nemeh gj baigaa baraag haij oloh
	@RequestMapping(value="/searchproduct/{wareHouseId}/{searchText}",method=RequestMethod.GET)
	public List searchProduct(@PathVariable long wareHouseId, @PathVariable String searchText) throws Exception{
		
		 //System.out.println("the search engine will start "+searchText);
		 String searchQuery = " select \r\n" + 
		 		"	id as id ,\r\n" + 
		 		"	product_name as name , \r\n" +
		 		"	product_price as productPrice , \r\n" +
		 		"	product_out_price as productOutPrice \r\n" +
		 		" from del_delivery_product where upper(product_name) like upper('"+searchText+"%') \r\n";
		 
		 List searchResult = banqtechCoreService.getNativeList(searchQuery, null);
		 
		 return searchResult;
	}
	
	//warehouse uusgeh , zasah
	@RequestMapping(value="/addwarehouse",method=RequestMethod.POST)
	public String addNewDelivery(@RequestBody WareHouse newWareHouse ) throws Exception{
		 System.out.println("request for new wareHouse "+newWareHouse.getId());
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER"})) {
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 if(newWareHouse.getId()==0) {
			 banqtechCoreService.saveObject(newWareHouse);
		 }
		 else {
			 String hql="from WareHouse where id=?0";
			 WareHouse wareHouse=(WareHouse)banqtechCoreService.getCurrentById(hql, newWareHouse.getId());
			 wareHouse.setWareHouseName(newWareHouse.getWareHouseName());
			 banqtechCoreService.updateObject(wareHouse);
		 }
		 return "success";
	}
	
	//aguulahiin jagsaalt avah api
	@RequestMapping(value="/warehouselist",method=RequestMethod.POST)
	public Object getShopList(@RequestBody String ctx) {
		 try {
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " where "
				 		+ " UPPER(warehouse_name) like UPPER('"+filter+"%') ";
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select \r\n" +
					 "	w.id as id ,\r\n" + 
			 		"	w.warehouse_name as wareHouseName \r\n" +
					 
			 		"	from del_warehouse w \r\n" ;
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = null;
			String orderQuery = null;
			groupQuery = "group by w.id ";
			orderQuery = " order by w.warehouse_name";
			if(groupQuery!=null) {
				query = query + groupQuery;
			}
			if(orderQuery!=null) {
				query +=orderQuery;
			}
			String recordQuery = query+"  limit ? , ?"; 		
			List resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			String countQuery = "select count(*) from ("+query+") t";
			long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			return new GridDataDTO(resultList,recordCount);
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
	
	
	//aguulahiin baraagaar tsenegleh
	@RequestMapping(value="/addproducttowarehouse",method=RequestMethod.POST)
	public String addProductToWareHouse(@RequestBody String productJSON ) throws Exception{
		 System.out.println("request for add product to warehouse "+productJSON);
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER"})) {
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 JSONObject obj = new JSONObject(productJSON);
		 long productId = obj.getLong("productId");
		 int productCount = obj.getInt("productCount");
		 long wareHouseId = obj.getLong("wareHouseId");
		 String chargeDate = obj.getString("chargeDate");
		 double productPrice = obj.getDouble("productPrice");
		 WareHouseProductRel newRel = new WareHouseProductRel();
		 newRel.setWareHouseId(String.valueOf(wareHouseId));
		 newRel.setProductId(String.valueOf(productId)); 
		 newRel.setProductCount(productCount);
		 newRel.setChargeDate(new SimpleDateFormat("yyyy-MM-dd").parse(chargeDate));
		 newRel.setProductPrice(productPrice);
		 newRel.setIsNew(1);
		 wareHouseService.createOrUpdateWareHouseStaticProduct(newRel);
		 banqtechCoreService.saveObject(newRel);
		 return "success";
	}
	
	//aguulahiin baraag zarlagdah
	@RequestMapping(value="/chargeoffwarehouse",method=RequestMethod.POST)
	public String chargeOffWareHouseProduct(@RequestBody String productJSON ) throws Exception{
		 System.out.println("request charge off product from warehouse "+productJSON);
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER"})) {
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 JSONObject obj = new JSONObject(productJSON);
		 long productId = obj.getLong("productId");
		 int productCount = obj.getInt("productCount");
		 long wareHouseId = obj.getLong("wareHouseId");
		 String chargeOffDate = obj.getString("chargeOffDate");
		 double productPrice = obj.getDouble("productPrice");
		 WareHouseProductOutRel newRel = new WareHouseProductOutRel();
		 
		 newRel.setWareHouseId(String.valueOf(wareHouseId));
		 newRel.setProductId(String.valueOf(productId)); 
		 newRel.setProductCount(productCount);
		 newRel.setChargeOffDate(new SimpleDateFormat("yyyy-MM-dd").parse(chargeOffDate));
		 newRel.setProductPrice(productPrice);
		 newRel.setIsNew(1);
		 
		 wareHouseService.chargeOffWareHouse(newRel);
		 banqtechCoreService.saveObject(newRel);
		 
		 return "success";
	}
}
