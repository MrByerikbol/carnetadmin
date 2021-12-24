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

import com.banqtech.model.core.User;
import com.banqtech.service.bay.ListAdditionalWorkService;
import com.banqtech.service.core.BanqtechCoreService;
@RestController
@RequestMapping("/admin/work/worker")
public class WorkerController {
	@Autowired 
	BanqtechCoreService coreService;
	@Autowired
	ListAdditionalWorkService workerService;
	
	private static Logger logger = LogManager.getLogger(WorkerController.class);
	
	
	 /**
	  * tuahin ajliig uurtuu avah
	  * @param delProductId tuhain listiin id  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud 'error' butsaana aldaag hevlene 
	  * @Return 'success'
	  * 
	  * */
	@RequestMapping(value="/getlistwork",method=RequestMethod.POST)
	public @ResponseBody String getDelListWorkToLoginedUser(@RequestBody String rJson) {
		 
		 try {
			 User loginedUser =coreService.getLoginedUser();
			 JSONObject obj = new JSONObject(rJson);
			
			 long workId = obj.getLong("workId");
			
			 String mainCheckerQuery =  " select \r\n" + 
			 		"	count(work_user_rel_id) from bay_work_user_rel \r\n" +
					 
			 		"where \r\n" + 
			 		"	work_user_rel_id in (\r\n" + 
			 		"		select work_user_rel_id from bay_work_user_rel_confirm where user_id = "+loginedUser.getId()+" \r\n" + 
			 		"	)\r\n" + 
			 		
			 		"	and work_id = ? \r\n" + 
			 		"	and is_active=1 \r\n" + 
			 		"	and is_confirmed = 0 \r\n" + 
			 		"	and done_work_count >0 \r\n" +
			 		
			 		"	and user_id !="+loginedUser.getId()+"  ";
			 
			 // herev batlah humuus n baival 
			 long mainCheckCount = coreService.getCountingQueryResult(mainCheckerQuery, new Object[] {workId});
			 
			 // uuruu bataluulah shaardlagatai baival bas bagaas garch bolohgui
			 String haveJudgeQuery = " select \r\n" + 
			 		"	count(work_user_rel_id)\r\n" +
					 
			 		"	from\r\n" + 
			 		"	bay_work_user_rel \r\n" + 
			 		"	where \r\n" + 
			 		"		is_confirmed=0 \r\n" + 
			 		"		and done_work_count >0 \r\n" + 
			 		"		and user_id= ?\r\n" + 
			 		"		and work_id=?\r\n";
			 
			 long unconfirmedJudgeCount = coreService.getCountingQueryResult(haveJudgeQuery, 
					 new Object[] {loginedUser.getId(),workId});
			 
			 
			 
			 if(mainCheckCount>0 || unconfirmedJudgeCount>0) {
				 
				 return "error";
			 }
			 
			 boolean takingResult=workerService.takeWorkToUser(loginedUser.getId()
					 , workId);
			 return takingResult ? "success" : "error";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("list iin nemelt ajliig "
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
			 long workId = obj.getLong("workId");
			 int doneWorkCount = obj.getInt("doneWorkCount");
			 Long loginedUserId = loginedUser.getId();
			 
			 boolean result =workerService.saveDoneWorkCount(workId, doneWorkCount,loginedUserId);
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
			 long workConfirmId = obj.getLong("workConfirmId");
			 if(workConfirmId>0) {
				 boolean result = workerService.confirmDoneAndChargeOff(workConfirmId);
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
	
	
}
