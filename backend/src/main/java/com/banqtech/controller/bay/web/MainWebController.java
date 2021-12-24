package com.banqtech.controller.bay.web;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.model.core.ProductCategory;
import com.banqtech.service.bay.web.WebService;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;
@RestController()
@RequestMapping("/web")
public class MainWebController {
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	WebService webService;
	@Autowired 
	JdbcTemplate jdbcTemplate;
	@RequestMapping(value="/raskroilist",method=RequestMethod.GET)
	public Object getRaskroiList() {
		 try {
			 String query = " select info_id as infoId ,address ,name , phone , system_ip as systemIp"
			 		+ " from bay_raskroi_info group by info_id order by info_id desc ";
			 return jdbcTemplate.queryForList(query);
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 return null;
		 }
	}
	@GetMapping(value = "/cats")
	public List<ProductCategory> getHomeCats(HttpServletRequest request){
		return webService.getHomeProducCategories();
	}
	@GetMapping(value = "/lastproducts")
	public List<DeliveryProduct> lastProducts(HttpServletRequest request){
		return webService.getHomeLastProducts();
	}
	@GetMapping(value = "/lastmebelers")
	public List<DeliveryProduct> lastMebelers(HttpServletRequest request){
		return webService.getHomeMebelers();
	}
	@GetMapping(value = "/productsbycat/{catId}/{pageNumber}/{itemsPerPage}/{beginPrice}/{endPrice}")
	public List<DeliveryProduct> getProductsByCat(@PathVariable long catId,
				@PathVariable int pageNumber,@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice){
		//System.out.println("beginPrice : "+beginPrice + " endPrice: "+endPrice);
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getProductsByCategory(catId, pageNumber,itemsPerPage,dbBeginPrice,dbEndPrice);
	}
	@GetMapping(value = "/catpagecount/{catId}/{itemsPerPage}/{beginPrice}/{endPrice}")
	public long getCategoryProductPageCount(@PathVariable long catId,
				@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice){
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		
		return webService.getCategoryPageCount(catId, itemsPerPage,dbBeginPrice,dbEndPrice);
	}
	
	@GetMapping(value = "/currentproduct/{productId}/{userId}")
	public Map<String,Object> getCurrentProduct(@PathVariable long productId,@PathVariable long userId){
		
		//System.out.println(new Gson().toJson(webService.getCurrentProduct(productId, userId)));
		return webService.getCurrentProduct(productId, userId);
	}
	@GetMapping(value = "/currentuserinf//{userId}")
	public Map<String,Object> getCurrentUserInfo(@PathVariable long userId){
		//System.out.println(new Gson().toJson(webService.getCurrentProduct(productId, userId)));
		return webService.getCurrentUserInfo(userId);
	}
	@RequestMapping(value="/savenumber",method=RequestMethod.POST)
	public String saveNumber(@RequestBody String jsn) {
		boolean result = webService.saveClientNumber(new JSONObject(jsn).getString("phoneNumber"));
		return result ? "success" : "error";
	}
	@RequestMapping(value="/takenumber",method=RequestMethod.POST)
	public String takeNumber(@RequestBody String jsn) {
		boolean result = webService.getCreatorPhoneNumber(new JSONObject(jsn).getLong("userId"));
		return result ? "success" : "error";
	}
	
	
	
	
	//begining of the current user products
	@GetMapping(value = "/currentuserproducts/{pageNumber}/{itemsPerPage}/{beginPrice}/{endPrice}/{userId}")
	public List<DeliveryProduct> getCurrentUserProducts(@PathVariable int pageNumber,@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice,@PathVariable long userId){
		//System.out.println("beginPrice : "+beginPrice + " endPrice: "+endPrice);
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getCurrentUserProducts(pageNumber,itemsPerPage,dbBeginPrice,dbEndPrice,userId);
	}
	
	@GetMapping(value = "/currentuserpagecount/{itemsPerPage}/{beginPrice}/{endPrice}/{userId}")
	public long getCurrentUserAllProductsPageCount(@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice,@PathVariable long userId){
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getCurrentUserAllProductsPageCount(itemsPerPage,dbBeginPrice,dbEndPrice,userId);
	}
	
	@GetMapping(value = "/curusercurrcat/{catId}/{pageNumber}/{itemsPerPage}/{beginPrice}/{endPrice}/{userId}")
	public List<DeliveryProduct> getCurrentUserCurrentCatProducts(@PathVariable long catId,
			@PathVariable int pageNumber,@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice,@PathVariable long userId){
		//System.out.println("beginPrice : "+beginPrice + " endPrice: "+endPrice);
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		
		return webService.getCurrentUsersProductsByCategory(catId, pageNumber, itemsPerPage, dbBeginPrice, dbEndPrice, userId);
	}
	
	@GetMapping(value = "/curusercurrcatpagecount/{catId}/{itemsPerPage}/{beginPrice}/{endPrice}/{userId}")
	public long getCurrentUserCurrentCatP00roductsPageCount(@PathVariable long catId,@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice,@PathVariable long userId){
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getCurrentUserCategoryPageCount(catId, itemsPerPage, dbBeginPrice, dbEndPrice, userId);
	}
	@GetMapping(value = "/getcurrentusercats/{userId}")
	public List getCurrentUserCats(@PathVariable long userId){
		return webService.getCurrentUserCats(userId);
	}
	//end of the current user products
	
	
	
	
	
	//begining of the all products
	
	@GetMapping(value = "/allproducts/{pageNumber}/{itemsPerPage}/{beginPrice}/{endPrice}")
	public List<DeliveryProduct> getAllProducts(@PathVariable int pageNumber,@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice){
		//System.out.println("beginPrice : "+beginPrice + " endPrice: "+endPrice);
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getAllProducts(pageNumber,itemsPerPage,dbBeginPrice,dbEndPrice);
	}
	@GetMapping(value = "/allproductspagecount/{itemsPerPage}/{beginPrice}/{endPrice}")
	public long getAllProductsPageCount(@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice){
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getAllProductsPageCount(itemsPerPage,dbBeginPrice,dbEndPrice);
	}
	//end of the all products
	
	//begining of the all creators
	@GetMapping(value = "/allcreators/{pageNumber}/{itemsPerPage}")
	public List getAllCreators(@PathVariable int pageNumber,@PathVariable int itemsPerPage){
		//System.out.println("beginPrice : "+beginPrice + " endPrice: "+endPrice);
		return webService.getAllCreators(pageNumber, itemsPerPage);
	}
	@GetMapping(value = "/allcreatorspagecount/{itemsPerPage}")
	public long getAllProductsPageCount(@PathVariable int itemsPerPage){
		
		return webService.getAllCreatorsPageCount(itemsPerPage);
	}
	//end of the all creators
	
	//begining of the searching system
	
	@RequestMapping(value="/refs/{type}",method=RequestMethod.GET)
	public String getRefs(@PathVariable int type) {
		 //System.out.println("the refs request is came");
		 List result ;
		 String query="";
		 //baraannii turuliin jagsaalt
		 if(type==7) {
			 query = " select id as catId , "
			 		+ " cat_name as catName,"
			 		+ " cat_code as catCode"
			 		+ " from bay_product_category where cat_code is not null and cat_code!=0"
			 		+ " 	 order by cat_name  ";
		 }
		
		 if(type==12) {//baraanii hemjee
			 query = " select \n" + 
			 		" m.id as id , \n" + 
			 		" m.measure_name as measureName, \n" +
			 		" m.measure_code as measureCode, \n" +
			 		" c.cat_name as catName, \n" +
			 		" m.cat_id as catId \n" +
			 		" from bay_product_measure m left join bay_product_category c on c.id=m.cat_id "
			 		
			 		+ " group by m.id  order by m.measure_name  ";
		 }
		 if(!query.isEmpty()) {
			result = coreService.getNativeList(query, null);
		 	return new Gson().toJson(result);
		 }
		 return null;
	 }
	
	@RequestMapping(value="/getcatcolorcount/{catId}/{colorName}",method=RequestMethod.GET)
	public long getCatColorCount(@PathVariable long catId,@PathVariable String colorName) {
		try {
			System.out.println("cat request is came "+catId);
			String colorQuery = "select count(id) from "
					
					+ " bay_product_color where id in ( select color_id from bay_cat_color_rel where cat_id = " +catId+ " )";
			if(!"nocolor".equals(colorName)) {
				colorQuery = colorQuery+" and upper(color_name) like upper(%?%)  ";
			}
			
			
			return "nocolor".equals(colorName) ? 
					jdbcTemplate.queryForObject(colorQuery,Long.class)
					
					:jdbcTemplate.queryForObject(colorQuery,new Object[] {colorName},Long.class);
		}
		catch(Exception e) {
			e.printStackTrace();
			//System.out.println("tusi tabilmadi");
			return 0;
		}
	}
	@RequestMapping(value="/getcatcolors/{catId}/{start}/{colorName}/{colorsPerPage}",method=RequestMethod.GET)
	public List getCatColors(@PathVariable long catId,@PathVariable int start,
			@PathVariable String colorName,
			@PathVariable int colorsPerPage) {
		try {
			
			System.out.println("cat request is came "+catId);
			
			String colorQuery =null; 
			if (colorName.equals("nocolor")) {
				colorQuery="select color_code as colorCode , color_name as colorName ,id as colorId,color_image as colorImage , 0 as clicked from "
						+ " bay_product_color where id in ( select color_id from bay_cat_color_rel where cat_id = " +catId+ " ) order by color_name limit ? , ? ";
			}
			else {
				colorQuery="select color_code as colorCode , color_name as colorName ,id as colorId,color_image as colorImage , 0 as clicked from "
						+ " bay_product_color where id in ( select color_id from bay_cat_color_rel where cat_id = " +catId+ " ) and upper(color_name) like upper('%"+colorName+"%') order by color_name limit ? , ? ";
			}
			System.out.println(colorQuery);
			return 
					jdbcTemplate.queryForList(colorQuery,new Object[] {start,colorsPerPage});
						
						
		}
		catch(Exception e) {
			e.printStackTrace();
			//System.out.println("tusi tabilmadi");
			return null;
		}
	}
	@RequestMapping(value="/getcolorimage/{colorCode}",method=RequestMethod.GET)
	public String getBase46ofColorImage (@PathVariable long colorCode) {
		String query = " select color_image from bay_product_color where color_code = ?  ";
		String base64Str = jdbcTemplate.queryForObject(query, new Object[] {colorCode},String.class);
		return base64Str;
	}
	
	@RequestMapping(value="/getmenuimages",method=RequestMethod.GET)
	public Object getBase46ofMenuImage () {
		String query = " select color_image as colorImage,menu_name as menuName from "
				+ "bay_product_color where menu_name in ('furniture','box','designer','sofa','gate') group by menu_name order by id desc limit 0 , 5  ";
		
		List base64Str = jdbcTemplate.queryForList(query);
		return base64Str;
	}
	
	
	
	
	
	
	
	
	
	
}
