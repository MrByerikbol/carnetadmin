package com.banqtech.service.bay.web;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.model.core.ProductCategory;
import com.banqtech.model.core.User;
import com.google.gson.Gson;
@Service
@Transactional
public class WebService {
	@Autowired
	JdbcTemplate jdbcTemplate;
	/**
	 * home page degi tauar sanatinin barligin alatin service 
	 * @author Byerikbol Timur 
	 * date  :  2021-01-20 Enu Main Office
	 * @return List<ProductCategory>
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public List<ProductCategory> getHomeProducCategories(){
		try {
			String homeCatQuery = " select \r\n"
					+ "c.id as id,\r\n"
					+ "c.cat_name as catName , \r\n"
					+ "c.cat_name_ru as catNameRu,\r\n"
					+ "count(p.id) as productCount\r\n"
					+ "	from bay_product_category c left join del_delivery_product p on c.id=p.cat_id "
					+ " group by c.id order by c.cat_name , c.cat_name_ru  ";
			return jdbcTemplate.query(homeCatQuery, new BeanPropertyRowMapper(ProductCategory.class));
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	/**
	 * home page degi songi engizgen tauarlardi shiaru service (30) 
	 * @author Byerikbol Timur 
	 * date  :  2021-01-20 Enu Main Office
	 * @return List<ProductCategory>
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public List<DeliveryProduct> getHomeLastProducts(){
		try {
			String homeProductQuery= " select \r\n"
					+ "		p.product_name as productName , \r\n"
					+ "		p.product_name_ru as productNameRu , \r\n"
					+ "		p.product_out_price as productOutPrice ,\r\n"
					+ "		pc.color_name as colorName ,\r\n"
					+ "		u.firstname as firstName , \r\n"
					+ "		u.lastname as lastName ,\r\n"
					+ "		group_concat(pi.image_id) as images,\r\n"
					+ "		c.cat_name as catName , \r\n"
					+ "		c.cat_name_ru as catNameRu \r\n"
					+ "	from del_delivery_product p \r\n"
					+ "		left join bay_product_color pc on p.color_id = pc.id\r\n"
					+ "		left join banqtechcore_user u on p.user_id = u.id \r\n"
					+ "		left join bay_product_image pi on p.id = pi.product_id \r\n"
					+ "		left join bay_product_category c on p.cat_id = c.id \r\n"
					+ "			group by p.id order by p.id desc limit 0 , 30 ";
			//System.out.println(homeProductQuery);
			return jdbcTemplate.query(homeProductQuery, new BeanPropertyRowMapper(DeliveryProduct.class));
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * home page degi mebelchikterdin ahbaratin alu service 
	 * @author Byerikbol Timur 
	 * date  :  2021-01-21 Enu Main Office
	 * @return List<User>
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public List<DeliveryProduct> getHomeMebelers(){
		try {
			String homeProductQuery= " select \r\n"
					+ "	u.id as userId , \r\n"
					+ "	u.firstname as firstName , \r\n"
					+ "	u.lastname as lastName,\r\n"
					+ "	u.short_introduction as shortIntroduction,\r\n"
					+ "	u.image_path as imagePath,\r\n"
					+ "	date_format(u.datecreated,'%Y-%m-%d') as datecreated \r\n"
					+ "from \r\n"
					+ "banqtechcore_user u \r\n"
					+ "left join banqtechcore_userrolerel rel on u.id = rel.user_id\r\n"
					+ "left join banqtechcore_role r on r.id=rel.role_id\r\n"
					+ "		where r.name = 'MEBEL' group by u.id order by u.id  desc limit 0,12 ";
			
			return jdbcTemplate.query(homeProductQuery, new BeanPropertyRowMapper(User.class));
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	/**
	 * sanat arhili jihazdar koru ar bir bette (30) 
	 * @author Byerikbol Timur 
	 * date  :  2021-01-26 Enu Main Office
	 * @return List<DeliveryProduct>
	 * 
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public List<DeliveryProduct> getProductsByCategory(long catId,int pageNumber,int itemsPerPage
			,double beginPrice,double endPrice){
		try {
			String homeProductQuery= " select \r\n"
					+ "		p.product_name as productName , \r\n"
					+ "		p.product_name_ru as productNameRu , \r\n"
					+ "		p.product_out_price as productOutPrice ,\r\n"
					+ "		pc.color_name as colorName ,\r\n"
					+ "		u.firstname as firstName , \r\n"
					+ "		u.lastname as lastName ,\r\n"
					+ "		group_concat(pi.image_id) as images,\r\n"
					+ "		c.cat_name as catName , \r\n"
					+ "		c.cat_name_ru as catNameRu \r\n"
					+ "	from del_delivery_product p \r\n"
					+ "		left join bay_product_color pc on p.color_id = pc.id\r\n"
					+ "		left join banqtechcore_user u on p.user_id = u.id \r\n"
					+ "		left join bay_product_image pi on p.id = pi.product_id \r\n"
					+ "		left join bay_product_category c on p.cat_id = c.id \r\n"
					+ "			where c.id= ?  ";
			String priceFilter =null;
			if(beginPrice>-1 && endPrice>-1) {
				priceFilter = " and p.product_out_price >= ? and p.product_out_price <=? ";
			}
			homeProductQuery = priceFilter!=null ? homeProductQuery+priceFilter : homeProductQuery;
			String queryEndStr = " group by p.id order by p.id desc limit ? , ? ";
			homeProductQuery = homeProductQuery+queryEndStr;
			//System.out.println(homeProductQuery);
			
			int beginPage = (pageNumber-1)*itemsPerPage;
			int endPage = itemsPerPage;
			
			Object[] params = priceFilter==null ? new Object[]{catId,beginPage,endPage} :
				new Object[]{catId,beginPrice,endPrice,beginPage,endPage};
			//System.out.println(homeProductQuery);
			
			return jdbcTemplate.query(homeProductQuery,params,
					new BeanPropertyRowMapper(DeliveryProduct.class));
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	/**
	 * belgili bir sanattagi jihazdar skorsetetin parah sanin tabu
	 * @author Byerikbol Timur 
	 * @param itemsPerPage bir parahta korsetiletin jihazdar sani
	 * date  :  2021-01-27 Enu Main Office
	 * @return Integer
	 * 
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public long getCategoryPageCount(long catId , int itemsPerPage,double beginPrice,double endPrice) {
		try {
			String countQuery = " select count(id) from del_delivery_product where cat_id = ?  ";
			String priceFilter = null;
			
			if(beginPrice>-1 && endPrice>-1) {
				priceFilter = " and product_out_price >= ? and product_out_price <=? ";
			}
			countQuery = priceFilter!=null ? countQuery+priceFilter : countQuery;
			
			Object[] params = priceFilter== null ?  new Object[]{catId}
				: new Object[]{catId,beginPrice,endPrice};
				
			long categoryProductCount = jdbcTemplate.queryForObject(countQuery,params, Long.class);
			return categoryProductCount%itemsPerPage==0 ? categoryProductCount/itemsPerPage 
					:(categoryProductCount/itemsPerPage)+1;  
		}
		catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	/**
	 * belgili bir tauardin koretin service 
	 * @author Byerikbol Timur 
	 * @param productId sol tauardin ID 
	 * @param userId osi tauardi jasaitin mebelchik ID
	 * date  :  2021-01-28 Enu Main Office
	 * @return Map<String,Object>
	 * 
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public Map<String,Object> getCurrentProduct(long productId,long userId) {
		try {
			String currentUserQuery = " select \r\n"
					+ "	u.id as userId , \r\n"
					+ "	u.firstname as firstName , \r\n"
					+ "	u.lastname as lastName,\r\n"
					+ "	u.short_introduction as shortIntroduction,\r\n"
					+ "	u.image_path as imagePath,\r\n"
					+ "	date_format(u.datecreated,'%Y-%m-%d') as createdDate,\r\n"
					+ "	u.phonenumber as phoneNumber,\r\n"
					+ "	u.email as email \r\n"
					+ "from \r\n"
					+ "banqtechcore_user u where id = ? ";
			String currentProductQuery =  " select \r\n"
					+ "		p.product_name as productName , \r\n"
					+ "		p.product_name_ru as productNameRu , \r\n"
					+ "		m.measure_name as measureName ,\r\n"
					+ "		c.color_name as colorName , \r\n"
					+ "		p.product_out_price as productOutPrice,\r\n"
					+ "		p.key_words as keyWords ,\r\n"
					+ "		p.description as description,\r\n"
					+ "		p.description_ru as descripionRu ,\r\n"
					+ "		GROUP_CONCAT(pi.image_path)\r\n"
					+ "	from del_delivery_product p \r\n"
					+ "		left join bay_product_measure m on p.measure_id = m.id\r\n"
					+ "		left join bay_product_color c on p.color_id = c.id\r\n"
					+ "		left join bay_product_image pi on p.id = pi.product_id\r\n"
					+ "		where p.id = ? ";
			Map<String,Object> currentProduct=jdbcTemplate.queryForMap(currentProductQuery,
					new Object[] {productId});
			Map<String,Object> currentUser=jdbcTemplate.queryForMap(currentUserQuery,
					new Object[] {userId});
			Map<String,Object> result = new HashMap<String,Object>();
			result.put("currentProduct",currentProduct);
			result.put("currentUser", currentUser);
			
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	/**
	 * belgili bir mebelchiktin sanattagi jihazdar skorsetetin parah sanin tabu
	 * @author Byerikbol Timur 
	 * @param catId sanat id
	 * @param itemsPerPage bir parahta korsetiletin jihazdar sani
	 * @param beginPrice tauardin bastalu bagasi
	 * @param endPrice tauardin ayahtalu bagasi
	 * @param userId tauardi jasagan mebelchik Id
	 * date  :  2021-01-28 Enu Main Office
	 * @return Integer
	 * 
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public long getCurrentUserCategoryPageCount
		(long catId , int itemsPerPage,double beginPrice,double endPrice,long userId) {
		try {
			String countQuery = " select count(id) from del_delivery_product where cat_id = ? and user_id  ";
			String priceFilter = null;
			
			if(beginPrice>-1 && endPrice>-1) {
				priceFilter = " and product_out_price >= ? and product_out_price <=? ";
			}
			countQuery = priceFilter!=null ? countQuery+priceFilter : countQuery;
			
			Object[] params = priceFilter== null ?  new Object[]{catId,userId}
				: new Object[]{catId,userId,beginPrice,endPrice};
				
			long categoryProductCount = jdbcTemplate.queryForObject(countQuery,params, Long.class);
			return categoryProductCount%itemsPerPage==0 ? categoryProductCount/itemsPerPage 
					:(categoryProductCount/itemsPerPage)+1;  
		}
		catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	/**
	 * begligi bir mebelchiktin belgili bir sanatinin tauarlarin koru ar bir bette (30) 
	 * @author Byerikbol Timur 
	 * date  :  2021-01-27 Enu Main Office
	 * @param catId sanat id
	 * @param itemsPerPage bir parahta korsetiletin jihazdar sani
	 * @param beginPrice tauardin bastalu bagasi
	 * @param endPrice tauardin ayahtalu bagasi
	 * @param userId tauardi jasagan mebelchik Id
	 * @return List<DeliveryProduct>
	 * 
	 * @throws eger shihsa barlih turli hate ahbaratin console ga jazadi 
	 */
	public List<DeliveryProduct> getCurrentUsersProductsByCategory(long catId,int pageNumber,int itemsPerPage
			,double beginPrice,double endPrice,long userId){
		try {
			String homeProductQuery= " select \r\n"
					+ "		p.product_name as productName , \r\n"
					+ "		p.product_name_ru as productNameRu , \r\n"
					+ "		p.product_out_price as productOutPrice ,\r\n"
					+ "		pc.color_name as colorName ,\r\n"
					+ "		u.firstname as firstName , \r\n"
					+ "		u.lastname as lastName ,\r\n"
					+ "		group_concat(pi.image_id) as images,\r\n"
					+ "		c.cat_name as catName , \r\n"
					+ "		c.cat_name_ru as catNameRu \r\n"
					+ "	from del_delivery_product p \r\n"
					+ "		left join bay_product_color pc on p.color_id = pc.id\r\n"
					+ "		left join banqtechcore_user u on p.user_id = u.id \r\n"
					+ "		left join bay_product_image pi on p.id = pi.product_id \r\n"
					+ "		left join bay_product_category c on p.cat_id = c.id \r\n"
					+ "			where c.id= ? and p.user_id=? ";
			String priceFilter =null;
			if(beginPrice>-1 && endPrice>-1) {
				priceFilter = " and p.product_out_price >= ? and p.product_out_price <=? ";
			}
			homeProductQuery = priceFilter!=null ? homeProductQuery+priceFilter : homeProductQuery;
			String queryEndStr = " group by p.id order by p.id desc limit ? , ? ";
			homeProductQuery = homeProductQuery+queryEndStr;
			//System.out.println(homeProductQuery);
			
			int beginPage = (pageNumber-1)*itemsPerPage;
			int endPage = itemsPerPage;
			
			Object[] params = priceFilter==null ? new Object[]{catId,userId,beginPage,endPage} :
				new Object[]{catId,userId,beginPrice,endPrice,beginPage,endPage};
			//System.out.println(homeProductQuery);
			
			return jdbcTemplate.query(homeProductQuery,params,
					new BeanPropertyRowMapper(DeliveryProduct.class));
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}
