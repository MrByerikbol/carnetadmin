package com.banqtech.bay.controller;

import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.core.dto.GridDataDTO;
import com.banqtech.core.model.ProductCategory;
import com.banqtech.core.model.User;
import com.banqtech.core.service.BanqtechCoreService;

@RestController()
@RequestMapping("/admin/pcat")
public class ProductCategoryController {
	@Autowired	
	BanqtechCoreService banqtechCoreService;
	
	@RequestMapping(value="/addproductcategory",method=RequestMethod.POST)
 	public String addShop(@RequestBody ProductCategory newProductCategory ) {
		User loginedUser = banqtechCoreService.getLoginedUser();
		if(newProductCategory.getId()==0) {
			newProductCategory.setUserId(loginedUser.getId());
			banqtechCoreService.saveObject(newProductCategory);
		}
		else {
			String hql="from ProductCategory where id=?0";
			ProductCategory uCat=(ProductCategory)banqtechCoreService.getCurrentById(hql, newProductCategory.getId());
			uCat.setCatName(newProductCategory.getCatName());
			newProductCategory.setUpdateUserId(loginedUser.getId());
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
				 		+ " UPPER(cat_name) like UPPER('"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select \r\n" + 
			 		"	c.id as id , \r\n" + 
			 		"	c.cat_name as catName , \r\n" + 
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
	
}
