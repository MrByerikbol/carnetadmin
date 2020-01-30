package com.banqtech.controller.bay;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.UserLoanDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.model.core.SDelivery;
import com.banqtech.service.bay.BackendOrderService;
import com.banqtech.service.bay.ClientUserService;
import com.banqtech.service.bay.LoanService;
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
	 private static Logger logger = LogManager.getLogger(BackendOrderController.class);
	 
	 @RequestMapping(value="/neworder",method=RequestMethod.POST)
	 public @ResponseBody DeliveryDTO getDeliveryForm(@RequestBody String reqJSON) {
		 DeliveryDTO delivery=null;
		 try {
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
		 
		 System.err.println("the delivery form problem  "+ e.getMessage());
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
		 System.out.println("iisheech shaagaad orood irlee dee "+newDelivery.getTotalCash());
		 if(!banqtechCoreService.hasRole(new String[] {"ADMIN","MANAGER","OPERATOR"})) {
			 //zuvun admin,manager,operator ene uildelgiig hiih bolomjtoi
			 //System.out.println("iishee shaagaad irvelch");
			 return "norole";
	 	 }
		 long userId =newDelivery.getUserId();
		 if(!clientUserService.isUserPossible2Order(String.valueOf(userId))) {
			 // zahialga ugch baigaa client baazad baigaa esehiig shalgaj bna 
			 return "noUser";
		 }
		 if(newDelivery.getIsLoan()==1) {
			 //herev zeeltei bol zeel avch boloh esehiin shalgaj bna 
			 UserLoanDTO result=loanService.isUserPossibleToBorrow(userId, newDelivery.getLoan());
			 if(!result.isPossible2TakeLoan()) {
				 return new Gson().toJson(result);
			 }
		 }
		 orderService.saveOrUpdateOrder(newDelivery);
		 
		 return "success";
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
	 
}
