package com.banqtech.bay.controller;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.bay.dto.UserLoanDTO;
import com.banqtech.bay.service.BackendOrderService;
import com.banqtech.bay.service.ClientUserService;
import com.banqtech.bay.service.LoanService;
import com.banqtech.bay.service.WareHouseService;
import com.banqtech.core.dto.DeliveryDTO;
import com.banqtech.core.model.SDelivery;
import com.banqtech.core.service.BanqtechCoreService;
import com.google.gson.Gson;
@RestController
@RequestMapping("/admin/order")
public class BackendOrderController {
	 @Autowired
	 BanqtechCoreService banqtechCoreService;
	 @Autowired
	 ClientUserService clientUserService;
	 @Autowired 
	 LoanService loanService;
	 @Autowired
	 BackendOrderService orderService;
	 @Autowired 
	 WareHouseService wareHouseService;
	 @RequestMapping(value="/neworder",method=RequestMethod.POST)
	 public @ResponseBody DeliveryDTO getDeliveryForm(@RequestBody String reqJSON) {
		 DeliveryDTO delivery=null;
		 try {
			 long id = new JSONObject(reqJSON).getLong("deliveryId");
			 System.out.println("this is super "+id);	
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
	 @RequestMapping(value="/adddelivery",method=RequestMethod.POST)
	 public String addNewDelivery(@RequestBody DeliveryDTO newDelivery ) throws Exception{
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
	  * baraanii aguulahiin odoogiin uldegdeliig oloh api  
	  * @param wareHouseId aguulahiin id 
	  * @param productId baraanii id
	  * */
	 @RequestMapping(value="/getbalance",method=RequestMethod.POST)
	 public String getLastBalanceOfProduct(@RequestBody String jsonStr) throws Exception{
		 System.out.println("the request came from client");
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
}
