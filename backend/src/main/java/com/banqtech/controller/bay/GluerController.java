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

import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.model.core.User;
import com.banqtech.service.bay.PvhService;
import com.banqtech.service.core.BanqtechCoreService;
@RestController
@RequestMapping("/admin/work/gluer")
public class GluerController {
	@Autowired 
	BanqtechCoreService coreService;
	@Autowired
	PvhService pvhService;
	
	private static Logger logger = LogManager.getLogger(WorkerController.class);
	
	
	 /**
	  * tuahin ajliig uurtuu avah
	  * @param delProductId tuhain listiin id  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud 'error' butsaana aldaag hevlene 
	  * @Return 'success'
	  * 
	  * */
	@RequestMapping(value="/getpvhwork",method=RequestMethod.POST)
	public @ResponseBody String getDelListWorkToLoginedUser(@RequestBody String rJson) {
		 
		 try {
			 User loginedUser =coreService.getLoginedUser();
			 JSONObject obj = new JSONObject(rJson);
			
			 long detailId = obj.getLong("detailId");
			
			 String mainCheckerQuery =  " select \r\n" + 
			 		"	count(pvh_user_rel_id) from bay_pvh_user_rel \r\n" +
					 
			 		"where \r\n" + 
			 		"	pvh_user_rel_id in (\r\n" + 
			 		"		select pvh_user_rel_id from bay_pvh_user_rel_confirm where user_id = "+loginedUser.getId()+" \r\n" + 
			 		"	)\r\n" + 
			 		
			 		"	and detail_id = ? \r\n" + 
			 		"	and is_active=1 \r\n" + 
			 		"	and is_confirmed = 0 \r\n" + 
			 		"	and done_pvh_count >0 \r\n" +
			 		
			 		"	and user_id !="+loginedUser.getId()+"  ";
			 
			 // herev batlah humuus n baival 
			 long mainCheckCount = coreService.getCountingQueryResult(mainCheckerQuery, new Object[] {detailId});
			 
			 // uuruu bataluulah shaardlagatai baival bas bagaas garch bolohgui
			 String haveJudgeQuery = " select \r\n" + 
			 		"	count(pvh_user_rel_id)\r\n" +
					 
			 		"	from\r\n" + 
			 		"	bay_pvh_user_rel \r\n" + 
			 		"	where \r\n" + 
			 		"		is_confirmed=0 \r\n" + 
			 		"		and done_pvh_count >0 \r\n" + 
			 		"		and user_id= ?\r\n" + 
			 		"		and detail_id=?\r\n";
			 
			 long unconfirmedJudgeCount = coreService.getCountingQueryResult(haveJudgeQuery, 
					 new Object[] {loginedUser.getId(),detailId});
			 
			 
			 
			 if(mainCheckCount>0 || unconfirmedJudgeCount>0) {
				 
				 return "error";
			 }
			 
			 boolean takingResult=pvhService.takePvhToUser(loginedUser.getId()
					 , detailId);
			 return takingResult ? "success" : "error";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("list iin pvh aag "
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
			 long detailId = obj.getLong("detailId");
			 int donePvhCount = obj.getInt("donePvhCount");
			 Long loginedUserId = loginedUser.getId();
			 
			 boolean result =pvhService.saveDonePvhCount(detailId, donePvhCount,loginedUserId);
			 return result ? "success" : "error";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("list pvh naaltiin ajillig "
			 		+ " naah uyed controller dr   "+ e.getMessage());
			 
			 
			 return "error";
		 } 
	}
	
	//humuusiin naasan listiig batlah
	@RequestMapping(value="/confirmdonecount",method=RequestMethod.POST)
	public @ResponseBody String confirmDoneCount(@RequestBody String rJson) {
		 try {
			 //System.out.println(rJson);
			 JSONObject obj = new JSONObject(rJson);
			 long pvhConfirmId = obj.getLong("pvhConfirmId");
			 if(pvhConfirmId>0) {
				 boolean result = pvhService.confirmDonePvh(pvhConfirmId);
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
	
	//ajliin jagsaalt avah
	@RequestMapping(value="/newworklist",method=RequestMethod.POST)
	public @ResponseBody OrderListDTO getNewWorkList(@RequestBody String ctx) {
		try {
			 return pvhService.getOrderList(ctx);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem from gluer "+ e.getMessage());
			 return null;
		 }
	}
}	
