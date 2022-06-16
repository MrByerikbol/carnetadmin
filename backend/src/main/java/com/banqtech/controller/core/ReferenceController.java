package com.banqtech.controller.core;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.banqtech.config.core.FileStorageProperties;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.ProductImage;
import com.banqtech.model.bay.ProductRef;
import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.service.bay.ProductService;
import com.banqtech.service.bay.WareHouseService;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;

@RestController()
@RequestMapping("/admin/delivery")
public class ReferenceController {
	 @Autowired	
	 BanqtechCoreService banqtechCoreService;
	 @Autowired
	 WareHouseService wareHouseService;
	 @Autowired
	 ProductService productService;
	 @Autowired
	 FileStorageProperties fileStorageProperties;
	 @Autowired 
	 JdbcTemplate jdbcTemplate;
	 
	 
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
			 		"		from umscore_user u \r\n" + 
			 		"		left join umscore_userrolerel rel on u.id = rel.user_id\r\n" + 
			 		"		left join umscore_role r on rel.role_id = r.id \r\n" + 
			 		"		\r\n" + 
			 		"		where r.name = 'CLIENT' and u.user_type=1\r\n" +
			 		
			 		"			group by u.id order by u.firstname ";
		 }
		 if(type==3) {
			 query = " select id as value , defination as text from umscore_role order by id ";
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
			 		"	umscore_user u \r\n" + 
			 		"	left join umscore_userrolerel rel on u.id = rel.user_id\r\n" + 
			 		"	left join umscore_role r on rel.role_id = r.id\r\n" + 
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
			 		+ " cat_name as catName,cat_code as catCode "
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
		 if(type==11) {//baraanii ungu
			 query = " select \n" + 
			 		" id as id , \n" + 
			 		" color_name as colorName \n" + 
			 		" from bay_product_color group by id  order by color_name  ";
		 }
		 if(type==12) {//baraanii hemjee
			 query = " select \n" + 
			 		" m.id as id , \n" + 
			 		" m.measure_name as measureName, \n" +
			 		" c.cat_name as catName, \n" +
			 		" m.cat_id as catId \n" +
			 		" from bay_product_measure m left join bay_product_category c on c.id=m.cat_id "
			 		
			 		+ " group by m.id  order by m.measure_name  ";
		 }
		 if(type==13) {//ajliin hulsuud
			 query = " select \n" + 
			 		" id as id , \n" + 
			 		" work_name as workName, \n" +
			 		" work_type_id as workTypeId ,\n" +
			 		" work_price as workPrice \n" +
			 		
			 		" from bay_work_price group by id  order by work_name  ";
		 }
		 if(type==14) {//zuseltiin ajliin hulsuud
			 query = " select \n" + 
			 		" id as id , \n" + 
			 		" work_name as workName, \n" +
			 		" cat_id as catId ,\n" +
			 		" work_price as workPrice \n" +
			 		
			 		" from bay_list_work_price group by id  order by work_name  ";
		 }
		 if(type==21) {
			 query = " select\r\n"
			 		+ "	u.id as userId,  \r\n"
			 		+ "	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo\r\n"
			 		+ "from \r\n"
			 		+ "umscore_user u \r\n"
			 		+ "left join umscore_userrolerel rel on u.id = rel.user_id\r\n"
			 		+ "left join umscore_role r on rel.role_id=r.id\r\n"
			 		+ "	where r.name ='MEBEL'\r\n"
			 		+ "		group by u.id order by u.firstname ";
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
			 List<Map<String,Object>> colorCats=null;
			 if("shop".equals(type)) {
				 mappedClass="com.banqtech.model.core.DeliveryShop";
				 query ="select id as id , name as name ,phone as phone , address as address from"
				 		+ " del_delivery_shop where id = ? ";
			 }
			 if("product".equals(type)) {
				 query =" select id as id , "
				 		+"	product_name as productName ,"
				 		+"	product_name_ru as productNameRu ,"
				 		+"	description as description ,"
				 		+"	description_ru as descriptionRu ,"
				 		+"	user_id as userId ,"
				 		+"	key_words as keyWords ,"				 		
				 		+ " product_out_price as productOutPrice, "
				 		+ " product_price as productPrice,"
				 		+ " color_id as colorId,"
				 		+ " measure_id as measureId,"
				 	
				 		+ " cat_id as catId from "
					 		+ " del_delivery_product where id = ? ";
				 mappedClass="com.banqtech.model.core.DeliveryProduct";
				 String productImagePath = "com.banqtech.model.bay.ProductImage";
				 DeliveryProduct product=	(DeliveryProduct)banqtechCoreService.getSingleObjectById(query, 
					 		new Object[] {id},mappedClass);
				 String productImageQuery = " select \r\n"
				 		+ "	image_id as imageId ,\r\n"
				 		+ "	image_path as imagePath \r\n"
				 		+ "	from bay_product_image where product_id = ? ";
				 
				 List<ProductImage> productImages = (List<ProductImage>)banqtechCoreService.findAll(productImageQuery,
						 new Object[] {id}, productImagePath);
				 product.setProductImages(productImages);
				 return product;
			 }
			 if("warehouse".equals(type)) {
				 query ="select id as id , warehouse_name as wareHouseName  from"
					 		+ " del_warehouse where id = ? ";
				 mappedClass="com.banqtech.model.core.WareHouse";
			 }
			 if("productCategory".equals(type)) {
				 query ="select id as id , cat_name as catName,"
				 			+ " cat_name_ru as catNameRu,cat_code as catCode from"
					 		+ " bay_product_category where id = ? ";
				 
				 mappedClass="com.banqtech.model.core.ProductCategory";
			 }
			 if("productColor".equals(type)) {
				 query ="select id as refId, color_name as refName , color_code as colorCode,color_image as colorImage,is_menu as isMenu,menu_name as menuName from"
					 		+ " bay_product_color where id = ? ";
				 String colorCatQuery = " select cat_id as catId from bay_cat_color_rel where color_id = ? ";
				 colorCats = jdbcTemplate.queryForList(colorCatQuery,new Object[] {id});
				 
				 mappedClass="com.banqtech.model.bay.ProductRef";
			 }
			 if("productMeasure".equals(type)) {
				 query ="select id as refId, measure_name as refName,cat_id as catId,measure_code as measureCode  from"
					 		+ " bay_product_measure where id = ? ";
				 
				 mappedClass="com.banqtech.model.bay.ProductRef";
			 }
			 if("workPrice".equals(type)) {
				 query ="select id as id, work_name as workName ,work_type_id as workTypeId , work_price as workPrice from "
					 		+ " bay_work_price where id = ? ";
				 
				 mappedClass="com.banqtech.dto.bay.WorkPriceRef";
			 }
			 if("orderLoan".equals(type)) {
				 query ="select loan_id as loanId,"
						+ " user_id as userId ,"
				 		+ " taken_loan_by_card as takenLoanByCard ,"
				 		+ " taken_loan_by_cash as takenLoanByCash , "
				 		+ " loan_desc as loanDesc from "
					 		+ " bay_order_loan where loan_id = ? ";
				 
				 mappedClass="com.banqtech.dto.bay.OrderLoanDTO";
			 }
			 if("listWorkPrice".equals(type)) {
				 query =" select \n" + 
				 		"p.id as id , \n" + 
				 		"p.work_name as workName , \n" + 
				 		"p.work_price as workPrice , \n" + 
				 		"p.worker_price as workerPrice,  \n" + 
				 		"c.id as catId \n" + 
				 		"from \n" + 
				 		"	bay_list_work_price p \n" + 
				 		"	left join bay_product_category c on c.id=p.cat_id\n" + 
				 		"	where p.id = ? ";
				 
				 mappedClass="com.banqtech.dto.bay.ListWorkPriceRef";
			 }
			 if(colorCats==null) {
				 object=	banqtechCoreService.getSingleObjectById(query, 
					 		new Object[] {id},mappedClass);
			 }
			 else {
				 ProductRef refObject=	(ProductRef)banqtechCoreService.getSingleObjectById(query, 
					 		new Object[] {id},mappedClass);
				 List<Long> dbCats = new ArrayList<Long>();
				 colorCats.forEach(c->{
					 dbCats.add(Long.valueOf(c.get("catId").toString()));
				 });
				 refObject.setColorCats(dbCats);
				 
				 return refObject;
			 }
			 
		 }
		 
		 return object;
	 } 
	
	 @RequestMapping(value="/addproduct",method=RequestMethod.POST)
	 public String addProduct(@RequestParam("productImages") MultipartFile[] productImages, 
			 @RequestParam("productInfo") String productInfo) {
		 try {
			 //System.out.println(productImages.length);
			 return productService.saveProduct(productImages,productInfo);
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 return "error";
		 }
		 
	 } 
	
	 @RequestMapping(value = "/changeislbocked/{userId}",method = RequestMethod.POST)
	 public void changeIsBlocked(@PathVariable long userId){
		 int isBlocked = jdbcTemplate.queryForObject("select is_blocked from umscore_user where id = ?",
				 Integer.class,new Object[]{userId});
		 int blocked = isBlocked == 0 ? 1 :0;
		 jdbcTemplate.update("update umscore_user set is_blocked= ? where id = ?",new Object[]{blocked,userId});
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
				 filterQuery = " where UPPER(u.firstname) like UPPER('%"+filter+"%') or "
				 		+ " UPPER(u.username) like UPPER('%"+filter+"%') or "
				 		+ " UPPER(u.phonenumber) like UPPER('%"+filter+"%') ";
			 }
			 int sysUserType = ctxObj.getInt("sysUserType");
			 if(sysUserType>0){
				 if(filterQuery==null){
					 filterQuery = " where u.sys_user_type = "+sysUserType+" ";
				 }else{
					 filterQuery = filterQuery + " and u.sys_user_type = "+sysUserType+" ";
				 }
			 }
			 String query = " select \r\n" + 
					"	u.id as userId , \r\n" +
			 		"	u.firstname as firstName , \r\n" + 
			 		"	u.lastName as lastName , \r\n" + 
			 		"	u.username as userName , \r\n" + 
			 		"	(case when u.phonenumber is null then g.phone_number else u.phonenumber end) as phoneNumber,\r\n" +
			 		"	u.email as userEmail ,\r\n" + 
			 		"	u.image_path  as imagePath ,\r\n" +
			 		"	u.is_blocked  as isBlocked ,\r\n" +
			 		"	(case when r.defination is null then u.sys_user_type else r.defination end) as roleName \r\n" +
					 
			 		"	from umscore_user u \r\n" + 
			 		"	left join umscore_userrolerel rel on u.id = rel.user_id\r\n" + 
			 		"	left join carnet_guest g on g.guest_id = u.guest_id\r\n" +
			 		"	left join umscore_role r on rel.role_id=r.id\r\n";
			 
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
			 System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 long catId = !ctxObj.isNull("catId") ? ctxObj.getLong("catId") : 0;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			 
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " where "
				 		+ " UPPER(col.color_name) like UPPER('%"+filter+"%') ";
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = "  select\n" + 
			 		"		p.id as id ,\n" + 
			 		"		p.product_name as productName , \n" + 
			 		"		p.product_price as productPrice ,\n" + 
			 		"		p.product_out_price as productOutPrice ,\n" + 
			 		"		c.cat_name as catName ,\n" + 
			 		"		m.measure_name as measureName\n" + 
			 		"		from del_delivery_product p \n" + 
			 		"			left join bay_product_category c on c.id = p.cat_id\n" + 
			 		"			left join bay_product_color col on col.id = p.color_id\n" + 
			 		"			left join bay_product_measure m on m.id = p.measure_id ";
			 
		    String catQuery = catId>0 ?  "p.cat_id="+catId+"" : null; 
			if(filterQuery!=null) {
				query=query+filterQuery;
				query = catQuery!=null ? query + " and " +catQuery : query;
			}
			else {
				query = catQuery!=null ? query + " where "+catQuery : query;
			}
			 
			 
			 String recordQuery = query+"	group by p.id order by col.color_name  desc limit ? , ?"; 		
			 System.out.println("product list query "+recordQuery);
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
    			long id=0;
    			
    			
    			
    			if(type.equals("bay_order_loan")) {
    				id= newJSONArray.getJSONObject(i).getLong("loanId");
    			}
    			else {
    				id= newJSONArray.getJSONObject(i).getLong("id");
    				if(type.equals("del_delivery_product")) {
        				productService.deleteProductImageByProductId(id);
        			}
    			}
    			 
    			if(i==0) {
    				delIndexes=String.valueOf(id);
    			}
    			else {
    				delIndexes=delIndexes+","+String.valueOf(id);
    			}
    		}
    		if(delIndexes!=null) {
    			String primaryKey=type.equals("bay_order_loan") ? "loan_id" : "id";
    			String deleteQuery = "delete from "+type+" where "+primaryKey+" in ("+delIndexes+")";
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
					"	from umscore_user u \r\n" + 
					"	\r\n" + 
					"	left join umscore_userrolerel rel on u.id=rel.user_id\r\n" + 
					"	left join umscore_role r on rel.role_id=r.id\r\n" + 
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
	/**
	 * baraanii hemjee , ungiig nemeh esvel zasah post controller
	 * @author Byerikbol Timur 
	 * @param refName hemjee bolon ungiin ner 
	 * @param refId uguduliin id 
	 * @param refType lavlah sangiin turul  - - - > ungu , hemjee ....etc
	 * @since 2020
	 * @throws Exception 
	 * @return herev aldaa garahgui bol success aldaa garval error butsaana
	 * */
	@RequestMapping(value="/addref",method=RequestMethod.POST)
	public String postProductRefData(@RequestBody String refJSON){
		try {
			System.out.println("iishe huselt irlee mash "+refJSON);
			JSONObject obj = new JSONObject(refJSON);
			String refType = obj.getString("refType");
			long refId = obj.getLong("refId");
			String refName = obj.getString("refName");
			long catId = !obj.isNull("catId") ? obj.getLong("catId") : 0; 
			//System.out.println("this is the cat id of request "+catId);
			String insertQuery = null;
			if("color".equals(refType)) {
				String colorCode = obj.getString("colorCode");
				String colorImage = obj.getString("colorImage");
				
				int isMenu =  obj.getInt("isMenu");
				String menuName = obj.getString("menuName");
				
    			if(colorImage!=null && !colorImage.isEmpty()) {
    				
    				JSONArray colorCats = obj.getJSONArray("colorCats");
    				
					if(refId==0) {
						insertQuery = "insert into bay_product_color (color_name,color_code,color_image,is_menu,menu_name) values (?,?,?,?,?)";
						long newColorId=banqtechCoreService.insertObjectAndGetId(insertQuery, new Object[]
								{refName,colorCode,colorImage,isMenu,menuName});
						if(isMenu==0)
							insertColorCatRel(colorCats, newColorId);
					}
					else {
						insertQuery = "update bay_product_color set color_name= ?,color_code=?,color_image=?,is_menu=?,menu_name=? where id = ?";
						banqtechCoreService.updateRecord(insertQuery, new Object[] 
								{refName,colorCode,colorImage,isMenu,menuName,refId});
						if(isMenu==0)
							insertColorCatRel(colorCats, refId);
					}
				}
				
			}
			if("measure".equals(refType)) {
				String measureCode = obj.getString("measureCode");
				if(catId>0) {
					//System.out.println("catid is bigger than zero "+catId);
					if(refId==0) {
						insertQuery = "insert into bay_product_measure (cat_id,measure_name,measure_code) values (?,?,?)";
						System.out.println("inserted record "+banqtechCoreService.insertObjectAndGetId(insertQuery, new Object[]
								{catId,refName,measureCode}));
					}
					else {
						insertQuery = "update bay_product_measure set cat_id=?,measure_name= ?,measure_code=? where id = ?";
						banqtechCoreService.updateRecord(insertQuery, new Object[] 
								{catId,refName,measureCode,refId});
					}
				}
			}
			
			return "success";
		}
		catch(Exception e) {
			
			System.err.println("baraanii lavlah sang nemhed aldaa uuslee "+e.getMessage());
			return "error";
		}
		
	}
	public boolean insertColorCatRel (JSONArray cats,long colorId) {
		try {
			String delQuery = " delete from bay_cat_color_rel where color_id = ? ";
			jdbcTemplate.update(delQuery,new Object[] {colorId});
			String insertQuery = " insert into bay_cat_color_rel (cat_id,color_id) values(?,?) ";
			if(cats.length()>0) {
				for (int i=0;i<cats.length();i++) {
					long catId = cats.getLong(i);
					jdbcTemplate.update(insertQuery,new Object[] {catId,colorId});
				}
			}
			
			return true ;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * pvh naah ajliin huls burtgeh
	 * ajliin hulsn tustai bdag jisheen shuud , shuud bus . . . .
	 * @author Byerikbol Timur 
	 * @param id ajliin hulsnii id 
	 * @param workTypeId naaltiin turul 1 baival shuud  0 baival shuud bus  
	 * @param workName tuhain ajliin ner
	 * @param workPrice tuhain ajliih hiih huls
	 * @since 2020
	 * @throws Exception 
	 * @return herev aldaa garahgui bol success aldaa garval error butsaana
	 * */
	@RequestMapping(value="/addworkprice",method=RequestMethod.POST)
	public String postWorkPrice(@RequestBody String refJSON){
		try {
			System.out.println("iishe huselt irlee mash "+refJSON);
			JSONObject obj = new JSONObject(refJSON);
			long id = obj.getLong("id");
			int workTypeId = obj.getInt("workTypeId");
			if(workTypeId==-1) {
				return "error";
			}
			String workName = obj.getString("workName");
			double workPrice = obj.getDouble("workPrice");
			double workerPrice=obj.getDouble("workerPrice");
			
			String insertQuery = null;
			if(id>0) {
				insertQuery ="update bay_work_price SET"
						+ " work_type_id=? ,"
						+ " work_name = ? ,"
						+ " work_price=? ,"
						+ " worker_price=? "
						+ " where id = ? ";
				banqtechCoreService.updateRecord(insertQuery, new Object[] {
						workTypeId,workName,workPrice, workerPrice,id
				});
				
				return "success";
			}
			insertQuery = " insert into bay_work_price (work_type_id,work_name,work_price,worker_price ) values ( "
					+ " ?, ? , ? , ? )";
			banqtechCoreService.updateRecord(insertQuery, new Object[] {
					workTypeId,workName,workPrice,workerPrice
			});
			
			return "success";
		}
		catch(Exception e) {
			
			System.err.println("baraanii lavlah sang nemhed aldaa uuslee "+e.getMessage());
			return "error";
		}
		
	}
	
	/**
	 * list zuseltiin ajliin huls burtgeh
	 * ajliin hulsn tustai bdag jisheen shuud , shuud bus . . . .
	 * @author Byerikbol Timur 
	 * @param id ajliin hulsnii id 
	 * @param catId baraanii turuliin id baraanii turul bur dr yalgaatai ajluud hiigdej bolno  
	 * @param workName tuhain ajliin ner
	 * @param workPrice tuhain ajliih hiih huls
	 * @since 2020
	 * @throws Exception 
	 * @return herev aldaa garahgui bol success aldaa garval error butsaana
	 * */
	@RequestMapping(value="/addlistworkprice",method=RequestMethod.POST)
	public String postListWorkPrice(@RequestBody String refJSON){
		try {
			System.out.println("iishe huselt irlee mash "+refJSON);
			JSONObject obj = new JSONObject(refJSON);
			long id = obj.getLong("id");
			int catId = obj.getInt("catId");
			if(catId==-1) {
				return "error";
			}
			String workName = obj.getString("workName");
			double workPrice = obj.getDouble("workPrice");
			double workerPrice=obj.getDouble("workerPrice");
			
			String insertQuery = null;
			if(id>0) {
				insertQuery ="update bay_list_work_price SET"
						+ " cat_id=? ,"
						+ " work_name = ? ,"
						+ " work_price=? ,"
						+ " worker_price=? "
						+ " where id = ? ";
				banqtechCoreService.updateRecord(insertQuery, new Object[] {
						catId,workName,workPrice, workerPrice,id
				});
				
				return "success";
			}
			insertQuery = " insert into bay_list_work_price (cat_id,work_name,work_price,worker_price ) values ( "
					+ "?, ? , ? , ? )";
			banqtechCoreService.updateRecord(insertQuery, new Object[] {
					catId,workName,workPrice,workerPrice
			});
			
			return "success";
		}
		catch(Exception e) {
			
			System.err.println("baraanii lavlah sang nemhed aldaa uuslee "+e.getMessage());
			return "error";
		}
		
	}
	
	@RequestMapping(value="/getfuturecount",method=RequestMethod.GET)
	public List getCurrentProductFutureCount() {
		try {
			System.out.println("huselt irsen shvv");
		
			List result = wareHouseService.getProductFutureCount();
			//System.out.println(new Gson().toJson(result));
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	@RequestMapping(value="/delproductimage",method=RequestMethod.POST)
	public @ResponseBody String delProductImage(@RequestBody String jsn) {
		try {
			JSONObject obj = new JSONObject(jsn);
			System.out.println("product suretin joyu suranisi keldi "+jsn);
			long imageId = obj.getLong("imageId");
			productService.deleteProductImage(imageId);
			return "success";
		}
		catch(Exception e) {
			e.printStackTrace();
			return "error";
		}
	}
	
	//daraa n ashiglah function 
//	@Autowired
//	JdbcTemplate template;
//	public void setCat () {
//		 
//		System.out.println("it will setting the product color_id ");
//		List<Map<String,Object>> colors = template.queryForList("select id as colorId , color_name as colorName from "
//				+ " bay_product_color order by color_name ");
//		List<Map<String,Object>> products = template.queryForList("select id as productId , product_name as productName from "
//				+ " del_delivery_product order by product_name ");
//		for (Map<String,Object> c : colors) {
//			for(Map<String,Object> p : products) {
//				if(c.get("colorName").toString().toUpperCase().trim().equals(
//						p.get("productName").toString().toUpperCase().trim())) {
//					long colorId = Long.valueOf(c.get("colorId").toString());
//					
//					long productId = Long.valueOf(p.get("productId").toString());
//					String updateQuery = "update del_delivery_product set color_id = ? where id = ?";
//					banqtechCoreService.updateRecord(updateQuery, new Object[] {colorId,productId});
//					
//					
//					break;
//				}
//			}
//		}
//	}
	
	
	
	
	
}
