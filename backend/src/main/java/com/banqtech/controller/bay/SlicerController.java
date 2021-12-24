package com.banqtech.controller.bay;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.model.core.User;
import com.banqtech.service.bay.SlicerService;
import com.banqtech.service.core.BanqtechCoreService;

@RestController
@RequestMapping("/admin/work/slicer")
public class SlicerController {
	
	@Autowired 
	BanqtechCoreService coreService;
	@Autowired
	SlicerService slicerService;
	private static Logger logger = LogManager.getLogger(SlicerController.class);
	
	 /**
	  * ajilchidiin shine ajlil daraalaliin daguu avah api
	  * @param ctx grid json  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return OrderListDTO g json bolgoj ybuulna
	  * 
	  * */
	@RequestMapping(value="/newworklist",method=RequestMethod.POST)
	public @ResponseBody OrderListDTO getDeliveryForm(@RequestBody String ctx) {
		
		 try {
			 
			 return slicerService.getOrderList(ctx);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the new work list problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	 /**
	  * tuahin ajliig uurtuu avah
	  * @param delProductId tuhain listiin id  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud 'error' butsaana aldaag hevlene 
	  * @Return 'success'
	  * 
	  * */
	@RequestMapping(value="/getlist",method=RequestMethod.POST)
	public @ResponseBody String getDelListWorkToLoginedUser(@RequestBody String rJson) {
		 
		 try {
			 User loginedUser =coreService.getLoginedUser();
			 JSONObject obj = new JSONObject(rJson);
			 String flag = obj.getString("type");
			 long itemId = obj.getLong("itemId");
			 System.out.println(itemId);
			 
			 if(flag.equals("one")) {
				 String mainCheckerQuery =  " select \r\n" + 
				 		"	count(rel_id) from bay_list_user_rel \r\n" + 
				 		"	where \r\n" + 
				 		"		rel_id in (\r\n" + 
				 		"			select list_user_rel_id from bay_list_user_rel_confirm"+ 
				 		"				 where is_confirmed=0 and user_id = "+loginedUser.getId()+" \r\n" + 
				 		"	)\r\n" + 
				 		"	and del_product_id = ? \r\n" + 
				 		"	and is_active=1 \r\n" + 
				 		"	and is_confirmed = 0 \r\n" + 
				 		"	and done_count >0 \r\n" + 
				 		"	and user_id !="+loginedUser.getId()+"  ";
				 //System.out.println(mainCheckerQuery);
				 // herev batlah humuus n baival 
				 long mainCheckCount = coreService.getCountingQueryResult(mainCheckerQuery, new Object[] {itemId});
				 // uuruu bataluulah shaardlagatai baival bas bagaas garch bolohgui
				 String haveJudgeQuery = " select \r\n" + 
				 		"	count(rel_id)\r\n" + 
				 		"	from\r\n" + 
				 		"	bay_list_user_rel \r\n" + 
				 		"	where \r\n" + 
				 		"		is_confirmed=0 \r\n" + 
				 		"		and done_count >0 \r\n" + 
				 		"		and user_id= ?\r\n" + 
				 		"		and del_product_id=?\r\n";
				 long unconfirmedJudgeCount = coreService.getCountingQueryResult(haveJudgeQuery, 
						 new Object[] {loginedUser.getId(),itemId});
				 
				 
				 
				 if(mainCheckCount>0 || unconfirmedJudgeCount>0) {
					 
					 return "error";
				 }
				 boolean takingResult=slicerService.takeListToUser(loginedUser.getId()
						 , itemId);
				 return takingResult ? "success" : "error";
			 }
			 return "mainError";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("list zuseltiin ajliig "
			 		+ " uurtuu avah uyed aldaa garlaa  "+ e.getMessage());
			 
			 return "error";
		 } 
	}
	
	//zussen listiin toog hadaglah
	@RequestMapping(value="/donecounttologined",method=RequestMethod.POST)
	public @ResponseBody String setDoneCountToLoginedUser(@RequestBody String rJson) {
		 try {
			 //System.out.println(rJson);
			 User loginedUser =coreService.getLoginedUser();
			 JSONObject obj = new JSONObject(rJson);
			 long delProductId = obj.getLong("delProductId");
			 int doneCount = obj.getInt("doneCount");
			 Long loginedUserId = loginedUser.getId();
			 
			 boolean result =slicerService.saveDoneCount(delProductId, doneCount,loginedUserId);
			 return result ? "success" : "error";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("list zuseltiin ajliig "
			 		+ " uurtuu avah uyed aldaa garlaa  "+ e.getMessage());
			 
			 return "error";
		 } 
	}
	
	//humuusiin zussen listiig batlah
	@RequestMapping(value="/confirmdonecount",method=RequestMethod.POST)
	public @ResponseBody String confirmDoneCount(@RequestBody String rJson) {
		 try {
			 //System.out.println(rJson);
			 JSONObject obj = new JSONObject(rJson);
			 long confirmId = obj.getLong("confirmId");
			 if(confirmId>0) {
				 boolean result = slicerService.confirmDoneAndChargeOff(confirmId);
				 System.out.println("confirm result "+result);
				 
				 return result ? "success" : "error";
			 }
			 else {
				 return "error";
			 }
			 
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error(" batalgaajuulah uyed aldaa garlaa "+ e.getMessage());
			 
			 return "error";
		 } 
	}
	
	//tuhain zahialgiig huleelge ruu shiljuuleh esvel huleelgees ajil rvv oruulah
	@RequestMapping(value="/changewaitingstatus",method=RequestMethod.POST)
	public @ResponseBody String changeWaitingStatus(@RequestBody String rJson) {
		 try {
			 //System.out.println(rJson);
			 JSONObject obj = new JSONObject(rJson);
			 long deliveryId = obj.getLong("deliveryId");
			 int isWait = obj.getInt("isWait");
			 String waitingReason = obj.getString("waitingReason");
			 
			 if(isWait==1 && waitingReason.isEmpty()) {
				 return "error";
			 }
			 if(deliveryId>0) {
				 boolean result = slicerService.setOrderToWaitingMode(deliveryId, isWait, waitingReason);
				 //System.out.println("confirm result "+result);
				 return result ? "success" : "error";
			 }
			 else {
				 return "error";
			 }
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error(" batalgaajuulah uyed aldaa garlaa "+ e.getMessage());
			 
			 return "error";
		 } 
	}
	
	@RequestMapping(value="/getstatistic",method=RequestMethod.POST)
	public @ResponseBody List getSlicedCount(@RequestBody String rJson) {
		 try {
			 //System.out.println(rJson);
			 JSONObject obj = new JSONObject(rJson);
			 String beginDate = obj.getString("beginDate");
			 String endDate = obj.getString("endDate");
			 return slicerService.getCurrentUserSlicedListCount(beginDate, endDate);
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error(" kesushi kesken listtisin algan kezde hate shihti "+ e.getMessage());
			 
			 return null;
		 } 
	}
	
	
	
	
}
