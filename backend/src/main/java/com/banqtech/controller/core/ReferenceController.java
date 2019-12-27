package com.banqtech.controller.core;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryListDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.dto.core.LoginedUserDTO;
import com.banqtech.model.core.DeliveryCalculation;
import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.model.core.DeliveryProductRel;
import com.banqtech.model.core.DeliveryShop;
import com.banqtech.model.core.SDelivery;
import com.banqtech.model.core.User;
import com.banqtech.model.core.UserProductRel;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;

@RestController()
@RequestMapping("/admin/delivery")
public class ReferenceController {
	 @Autowired	
	 BanqtechCoreService banqtechCoreService;
	 @RequestMapping(value="/refs/{type}",method=RequestMethod.GET)
	 public String getRefs(@PathVariable int type) {
		 //System.out.println("the refs request is came");
		 List result ;
		 String query="";
		 if(type==1) {
			 query = " select id as value , name as text from del_delivery_shop order by id ";
		 }
		 if(type==2) {
			 query = " select \r\n" + 
			 		"	u.id as value , \r\n" +
			 		"	u.phonenumber as phoneNumber , \r\n" +
			 		"	u.lastname as lastName , \r\n" +
			 		"	u.loan_limit as loanLimit , \r\n" +
			 		"	u.email as eMail , \r\n" +
			 		"	u.firstname as text \r\n" + 
			 		"		from banqtechcore_user u \r\n" + 
			 		"		left join banqtechcore_userrolerel rel on u.id = rel.user_id\r\n" + 
			 		"		left join banqtechcore_role r on rel.role_id = r.id \r\n" + 
			 		"		\r\n" + 
			 		"		where r.name = 'CLIENT' and u.user_type=1\r\n" +
			 		
			 		"			group by u.id order by u.firstname ";
		 }
		 if(type==3) {
			 query = " select id as value , defination as text from banqtechcore_role order by id ";
		 }
		 if(type==4) {
			 query = "  select \n" + 
			 		" p.id as value , \n" + 
			 		" p.product_name as text , \n" + 
			 		" p.product_out_price as productPrice\n" + 
			 		"	from del_delivery_product p\n" + 
			 		"	left join bay_product_category c on c.id = p.cat_id\n" + 
			 		"		where upper(c.cat_name)!=upper('PVH') group by p.id order by p.product_name  ";
		 }
		 
		 //hurgegchiin jagsaalt
		 if(type==5) {
			 query = " select\r\n" + 
			 		"u.id as userId , \r\n" + 
			 		"u.firstname as firstName , \r\n" + 
			 		"u.phonenumber as phoneNumber \r\n" +
			 		"u.whatsup_number as whatsUpNumber \r\n" +
			 		"from \r\n" + 
			 		"	banqtechcore_user u \r\n" + 
			 		"	left join banqtechcore_userrolerel rel on u.id = rel.user_id\r\n" + 
			 		"	left join banqtechcore_role r on rel.role_id = r.id\r\n" + 
			 		"	where r.name='CLIENT'\r\n" + 
			 		"	group by u.id order by u.firstname ";
		 }
		 //warehouseiin jagsaalt
		 if(type==6) {
			 query = " select \r\n" + 
			 		"		id as wareHouseId ,\r\n" + 
			 		"		warehouse_name as wareHouseName \r\n" + 
			 		"		from del_warehouse order by warehouse_name  ";
		 }
		 //baraannii turuliin jagsaalt
		 if(type==7) {
			 query = " select id as catId , "
			 		+ " cat_name as catName"
			 		+ " from bay_product_category order by cat_name  ";
		 }
		 if(type==8) {
			 query = "  select \n" + 
			 		" p.id as value , \n" + 
			 		" p.product_name as text , \n" + 
			 		" p.product_out_price as productPrice\n" + 
			 		"	from del_delivery_product p\n" + 
			 		"	left join bay_product_category c on c.id = p.cat_id\n" + 
			 		"		where upper(c.cat_name)=upper('PVH') group by p.id order by p.product_name  ";
		 }
		 if(type==9) {
			// System.out.println("the wareHouses got from db ");
			 query = " select \n" + 
			 		" id as wareHouseId , \n" + 
			 		" warehouse_name as wareHouseName \n" + 
			 		" from del_warehouse group by id  order by warehouse_name  ";
		 }
		 if(type==10) {//aguulahuudiin etsesiin uldegdel ybuulj bui reference api
			 			//tiimch zuv shiidel bish zaaval ergej harah heregtei
			// System.out.println("the wareHouses got from db ");
			 query = " select \n" + 
			 		"	warehouse_id as wareHouseId ,\n" + 
			 		"	product_id as productId , \n" + 
			 		"	product_count as productCount \n" + 
			 		"from bay_warehouse_product_static_rel group by id  ";
		 }
		 
		 result = banqtechCoreService.getNativeList(query, null);
		 return new Gson().toJson(result);
	 }
	 
	 
	 @RequestMapping(value="/getref",method=RequestMethod.POST)
	 public Object getRef(@RequestBody String jsonString ) throws Exception{
		 JSONObject obj = new JSONObject(jsonString);
		 String type =obj.getString("type");
		 long id =obj.getLong("id");
		 
		 Object object =null;
		 String query=null;
		 String mappedClass=null;
		 
		 if(!type.trim().isEmpty() && id>0) {
			 if("shop".equals(type)) {
				 mappedClass="com.banqtech.core.model.DeliveryShop";
				 query ="select id as id , name as name ,phone as phone , address as address from"
				 		+ " del_delivery_shop where id = ? ";
			 }
			 if("product".equals(type)) {
				 query ="select id as id , product_name as productName ,product_out_price as productOutPrice, product_price as productPrice,cat_id as catId from"
					 		+ " del_delivery_product where id = ? ";
				 mappedClass="com.banqtech.core.model.DeliveryProduct";
			 }
			 if("warehouse".equals(type)) {
				 query ="select id as id , warehouse_name as wareHouseName  from"
					 		+ " del_warehouse where id = ? ";
				 mappedClass="com.banqtech.core.model.WareHouse";
			 }
			 if("productCategory".equals(type)) {
				 query ="select id as id , cat_name as catName  from"
					 		+ " bay_product_category where id = ? ";
				 
				 mappedClass="com.banqtech.core.model.ProductCategory";
			 }
			 
			 object=banqtechCoreService.getSingleObjectById(query, new Object[] {id},mappedClass);
		 }
		 
		 return object;
	 } 
	
	 @RequestMapping(value="/addproduct",method=RequestMethod.POST)
	 public String addProduct(@RequestBody DeliveryProduct newProduct ) {
		 System.out.println(new Gson().toJson(newProduct));
		 if(newProduct.getId()==0) {
			 banqtechCoreService.saveObject(newProduct);
		 }
		 else {
			 String hql="from DeliveryProduct where id=?0";
			 DeliveryProduct uProduct=(DeliveryProduct)banqtechCoreService.getCurrentById(hql, newProduct.getId());
			 uProduct.setProductPrice(newProduct.getProductPrice());
			 uProduct.setProductName(newProduct.getProductName());
			 uProduct.setProductOutPrice(newProduct.getProductOutPrice());
			 uProduct.setCatId(newProduct.getCatId());
			 
			 banqtechCoreService.updateObject(uProduct);
			 
		 }	 
		 return "success";
	 } 
	 
	//hereglegchiin jagsaalt avah api
	 @RequestMapping(value="/userlist",method=RequestMethod.POST)
	 public Object getUserslist(@RequestBody String ctx) {
		 try {
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			 
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " where UPPER(u.firstname) like UPPER('"+filter+"%') or "
				 		+ " UPPER(u.username) like UPPER('"+filter+"%') or "
				 		+ " UPPER(u.phonenumber) like UPPER('"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select \r\n" + 
					"	u.id as userId , \r\n" +
			 		"	u.firstname as firstName , \r\n" + 
			 		"	u.lastName as lastName , \r\n" + 
			 		"	u.username as userName , \r\n" + 
			 		"	u.phonenumber as phoneNumber,\r\n" + 
			 		"	u.email as userEmail ,\r\n" + 
			 		"	r.defination as roleName \r\n" + 
			 		"	from banqtechcore_user u \r\n" + 
			 		"	left join banqtechcore_userrolerel rel on u.id = rel.user_id\r\n" + 
			 		"	left join banqtechcore_role r on rel.role_id=r.id\r\n";
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			 
			 
			 String recordQuery = query+"	GROUP BY u.id order by u.id desc limit ? , ?"; 		
			 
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
	 
	 @RequestMapping(value="/recordcount",method=RequestMethod.POST)
	 public long getRecordCount(@RequestBody String ctx) {
		 try {
			 //System.out.println("recordcount context "+ctx);
			 String entityName = new JSONObject(ctx).getString("entityName");
			 String query = "select count(*) from "+entityName;
			 return banqtechCoreService.getCountingQueryResult(query, null);
			 
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return 0;
		 }
	 }
	 
	
	
	//delguuriin jagsaalt avah api
	@RequestMapping(value="/productlist",method=RequestMethod.POST)
	public Object getProductList(@RequestBody String ctx) {
		 try {
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 long catId = !ctxObj.isNull("catId") ? ctxObj.getLong("catId") : 0;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			 
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " where "
				 		+ " UPPER(product_name) like UPPER('"+filter+"%') ";
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select\r\n" + 
			 		"	p.id as id , \r\n" + 
			 		"	p.product_name as productName , \r\n" + 
			 		"	p.product_price as productPrice , \r\n" + 
			 		"	p.product_out_price as productOutPrice ,\r\n" + 
			 		"	c.cat_name as catName \r\n" + 
			 		"	\r\n" + 
			 		"	from del_delivery_product p \r\n" + 
			 		"		left join bay_product_category c on c.id = p.cat_id ";
			 
		    String catQuery = catId>0 ?  "cat_id="+catId+"" : null; 
			if(filterQuery!=null) {
				query=query+filterQuery;
				query = catQuery!=null ? query + " and " +catQuery : query;
			}
			else {
				query = catQuery!=null ? query + " where "+catQuery : query;
			}
			 
			 
			 String recordQuery = query+"	group by id order by product_name  desc limit ? , ?"; 		
			 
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
	 
	@RequestMapping(value="/deleteref",method=RequestMethod.POST)
    public void deleteRecods(@RequestBody String jsonStr) throws Exception {
    	System.out.println(jsonStr);
    	JSONObject obj=new JSONObject(jsonStr);
    	String type = obj.getString("type");
    	JSONArray newJSONArray=obj.getJSONArray("selectedRows");
    	
    	if(newJSONArray.length()>0 && !type.trim().isEmpty()) {
    		String delIndexes=null;
    		for (int i=0;i<newJSONArray.length();i++) {
    			long id = newJSONArray.getJSONObject(i).getLong("id");
    			if(i==0) {
    				delIndexes=String.valueOf(id);
    			}
    			else {
    				delIndexes=delIndexes+","+String.valueOf(id);
    			}
    		}
    		if(delIndexes!=null) {
    			System.out.println(delIndexes);
    			String deleteQuery = "delete from "+type+" where id in ("+delIndexes+")";
    			banqtechCoreService.deleteRecord(deleteQuery, null);
    			
    		}
    	}
    }
	//nevtersen hereglegchiin medeeleliig ybuulah 
	@RequestMapping(value="/getlogineduser",method=RequestMethod.POST)
    public String getLoginedUserDTO() throws Exception {
		String loginedUserName = banqtechCoreService.getLoginedUserName();
    	return  new Gson().toJson(banqtechCoreService.getLoginedUserDTO(loginedUserName));
    	
    }
	
	@RequestMapping(value="/getlistbyquery/{type}",method=RequestMethod.GET)
	public List getListByQuery(@PathVariable String type) {
		List result = null;
		String query = null;
		if("user".equals(type)){
			query = " select \r\n" + 
					"	u.id as userId , \r\n" + 
					"	u.firstname as userName \r\n" + 
					"	from banqtechcore_user u \r\n" + 
					"	\r\n" + 
					"	left join banqtechcore_userrolerel rel on u.id=rel.user_id\r\n" + 
					"	left join banqtechcore_role r on rel.role_id=r.id\r\n" + 
					"	\r\n" + 
					"	where r.name = 'DELIVERY'\r\n" + 
					"	group by u.id order by u.firstname ";
			
			result = banqtechCoreService.getNativeList(query, null);
		}
		if("product".equals(type)){
			query = " select \r\n" + 
					"	id as productId , \r\n" + 
					"	product_name as productName , \r\n" + 
					"	product_price as productPrice from del_delivery_product order by product_name \r\n" ;
			
			result = banqtechCoreService.getNativeList(query, null);
		}
		
		return result;
	}  
}
