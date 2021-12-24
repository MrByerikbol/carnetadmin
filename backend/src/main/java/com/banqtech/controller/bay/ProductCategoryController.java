package com.banqtech.controller.bay;

import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.core.ProductCategory;
import com.banqtech.model.core.User;
import com.banqtech.service.core.BanqtechCoreService;

@RestController()
@RequestMapping("/admin/pcat")
public class ProductCategoryController {
	@Autowired	
	BanqtechCoreService banqtechCoreService;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@RequestMapping(value="/addproductcategory",method=RequestMethod.POST)
 	public String addShop(@RequestBody ProductCategory newProductCategory ) {
		User loginedUser = banqtechCoreService.getLoginedUser();
		if(newProductCategory.getId()==0) {
			newProductCategory.setUserId(String.valueOf(loginedUser.getId()));
			banqtechCoreService.saveObject(newProductCategory);
		}
		else {
			String sql = "select id as id, cat_name as catName , cat_name_ru as catNameRu,cat_code as catCode "
					+ "from bay_product_category where id=? ";
			ProductCategory uCat=
					(ProductCategory)jdbcTemplate.queryForObject(sql,new Object[] {newProductCategory.getId()} ,new BeanPropertyRowMapper(ProductCategory.class));
			uCat.setCatName(newProductCategory.getCatName());
			uCat.setCatNameRu(newProductCategory.getCatNameRu());
			
			uCat.setCatCode(newProductCategory.getCatCode());
			uCat.setCatNameRu(newProductCategory.getCatNameRu());
			newProductCategory.setUpdateUserId(String.valueOf(loginedUser.getId()));
			banqtechCoreService.updateObject(uCat);
		}	 
		return "success";
	}
	//delguuriin jagsaalt avah api
	@RequestMapping(value="/catlist",method=RequestMethod.POST)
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
				 		+ "UPPER(cat_code) like UPPER('%"+filter+"%') or UPPER(cat_name) like UPPER('%"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select \r\n" + 
			 		"	c.id as id , \r\n" + 
			 		"	c.cat_name as catName , \r\n" + 
			 		"	c.cat_code as catCode , \r\n" + 
			 		"	c.cat_name_ru as catNameRu , \n" + 
			 		"	count(p.id) as productCount \r\n" + 
			 		"	from bay_product_category c \r\n" + 
			 		"	left join del_delivery_product p on p.cat_id = c.id ";
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = " group by c.id ";
			String orderQuery = "  order by c.cat_name ";
			query = query+ groupQuery + orderQuery;
			String recordQuery = query+" limit ? , ?"; 		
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
	
	//baraanii ungu avah api
	@RequestMapping(value="/colorlist",method=RequestMethod.POST)
	public Object getColorList(@RequestBody String ctx) {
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
				 		+ " UPPER(c.color_name) like UPPER('%"+filter+"%') or UPPER(c.color_code) like UPPER('%"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select "
			 				
			 				+ " id as id , "
			 				+ " color_code as colorCode , "
			 				+ "	color_name as colorName from bay_product_color c  ";
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = " group by c.id ";
			String orderQuery = "  order by c.color_name ";
			query = query+ groupQuery + orderQuery;
			String recordQuery = query+" limit ? , ?"; 		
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
	
	
	//baraanii hemjee avah api
	@RequestMapping(value="/measurelist",method=RequestMethod.POST)
	public Object getMeasureList(@RequestBody String ctx) {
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
				 		+ " UPPER(m.measure_code) like UPPER('%"+filter+"%') or UPPER(m.measure_name) like UPPER('%"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select "
			 				
			 				+ " m.id as id , "
			 				+ "	m.measure_name as measureName, "
			 				+ "	m.measure_code as measureCode, "
			 				+ "	c.cat_name as catName "
			 				
			 				+ " from bay_product_measure m left join bay_product_category c on c.id = m.cat_id  ";
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = " group by m.id ";
			String orderQuery = "  order by m.measure_name ";
			query = query+ groupQuery + orderQuery;
			String recordQuery = query+" limit ? , ?"; 		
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
	
	//pvh naah ajliin huls avah api
	@RequestMapping(value="/worpricelist",method=RequestMethod.POST)
	public Object getWorkPriceList(@RequestBody String ctx) {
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
				 		+ " UPPER(c.work_name) like UPPER('%"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select "
			 				
			 				+ " c.id as id , "
			 				+ "	c.work_name as workName, "
			 				+ "	c.work_price as workPrice , "
			 				+ "	c.worker_price as workerPrice , "
			 				+ "	c.work_type_id as workTypeId "
			 				+ " from  bay_work_price c ";
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = " group by c.id ";
			String orderQuery = "  order by c.id desc ";
			query = query+ groupQuery + orderQuery;
			String recordQuery = query+" limit ? , ?"; 		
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
	
	//list zuseltiin ajliin huls avah api
	@RequestMapping(value="/listworpricelist",method=RequestMethod.POST)
	public Object getListWorkPriceList(@RequestBody String ctx) {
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
				 		+ " UPPER(p.work_name) like UPPER('%"+filter+"%') "
				 				+ " or UPPER(p.worker_price) like UPPER('%"+filter+"%') "
				 				+ " or UPPER(p.work_price) like UPPER('%"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select \n" + 
			 		"p.id as id , \n" + 
			 		"p.work_name as workName , \n" + 
			 		"c.cat_name as catName , \n" + 
			 		
			 		"p.work_price as workPrice , \n" + 
			 		"p.worker_price as workerPrice  \n" + 
			 		"from \n" + 
			 		"	bay_list_work_price p \n" + 
			 		"	left join bay_product_category c on c.id=p.cat_id ";
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = " group by p.id ";
			String orderQuery = "  order by p.work_name ";
			query = query+ groupQuery + orderQuery;
			String recordQuery = query+" limit ? , ?"; 		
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
	
	@RequestMapping(value="/updateprice",method=RequestMethod.POST)
	public String updateProductPriceByCategory(@RequestBody String jsn) {
		try {
			JSONObject obj = new JSONObject(jsn);
			int actionType = obj.getInt("actionType");
			double price = obj.getDouble("price");
			long catId=obj.getLong("catId");
			
			String actionQuery  = actionType==1 ? " product_out_price = product_out_price+"+price+" "
					: " product_out_price = product_out_price-"+price+" ";
			String updateQuery = " update del_delivery_product set "+actionQuery+" where cat_id=? ";
			jdbcTemplate.update(updateQuery,new Object[] {catId});
			
			return "success";
		}
		catch(Exception e) {
			e.printStackTrace();
			return "error";
		}
	}
	
	
	
	
	
}
