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
import com.banqtech.dto.bay.UserSalaryDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.service.bay.GluerSalaryCalculationService;
import com.banqtech.service.bay.SalaryCalculationService;
import com.banqtech.service.bay.SlicerSalaryCalculationService;
import com.google.gson.Gson;
@RestController
@RequestMapping("/admin/calculation")
public class SalaryCalculationController {
	@Autowired
	SalaryCalculationService salaryService;
	@Autowired
	SlicerSalaryCalculationService slicerSalaryCalculationService;
	@Autowired
	GluerSalaryCalculationService gluerSalaryCalculationService;
	private static Logger logger = LogManager.getLogger(SlicerController.class);
	
	 /**
	  * zusechdidiin zussen list bolon hiisen nemelt ajliin jagsaalt avah
	  * @param ctx grid json  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return OrderListDTO g json bolgoj ybuulna
	  * 
	  * */
	@RequestMapping(value="/worklist",method=RequestMethod.POST)
	public @ResponseBody OrderListDTO getSlicerDoneWorks(@RequestBody String ctx) {
		
		 try {
			 
			 return salaryService.getOrderList(ctx);
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("the worklist problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	/**
	  * naagch nariin avsan ajliig avah
	  * @param ctx grid json  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return OrderListDTO g json bolgoj ybuulna
	  * 
	  * */
	@RequestMapping(value="/gluerworklist",method=RequestMethod.POST)
	public @ResponseBody OrderListDTO getGluerDoneWork(@RequestBody String ctx) {
		
		 try {
			 return salaryService.getGluerWorkList(ctx);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	/**
	  * naagch nariin naasan kusok ajliin jagsaalt avah
	  * @param ctx grid json  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return GridDataDTO g json bolgoj ybuulna
	  * 
	  * */
	@RequestMapping(value="/gluerkusoklist",method=RequestMethod.POST)
	public @ResponseBody GridDataDTO getGluerKusokData(@RequestBody String ctx) {
		
		 try {
			 System.out.println("===the kusok work list req came from calculation===");
			 return salaryService.getGluerKusokWorks(ctx);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	
	 /**
	  * tsalingiin bodoh ajilchidiig avah tsonh
	  * @param ctx grid json  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return List g json bolgoj ybuulna
	  * 
	  * */
	@RequestMapping(value="/getusers",method=RequestMethod.POST)
	public @ResponseBody List getGluersAndSlicers(@RequestBody String ctx) {
		
		 try {
			 
			 return salaryService.getGluersAndSlicers();
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	 /**
	  * bodson tsaling server luu post hiih 
	  * @param ctx grid json  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return herev aldaa garval 'error' ugui bol 'success'
	  * 
	  * */
	@RequestMapping(value="/postsalary",method=RequestMethod.POST)
	public @ResponseBody String postUserSalary(@RequestBody UserSalaryDTO userSalary) {
		
		 try {
			 System.out.println("slicer salary calculation request came with argument "+new Gson().toJson(userSalary));
			 
			 boolean postResult = slicerSalaryCalculationService.calculateWorkerSalary(userSalary);
			 return postResult ? "success" : "error";
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem  "+ e.getMessage());
			 
			 return "error";
		 }
		 
	}
	 /**
	  * bodson tsaling server luu post hiih 
	  * @param ctx grid json  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return herev aldaa garval 'error' ugui bol 'success'
	  * 
	  * */
	@RequestMapping(value="/postgulersalary",method=RequestMethod.POST)
	public @ResponseBody String postGluerSalary(@RequestBody UserSalaryDTO userSalary) {
		
		 try {
			 System.out.println("gluer salary calculation request came with argument "+new Gson().toJson(userSalary));
			 
			 boolean postResult = gluerSalaryCalculationService.calculateGluerSalary(userSalary);
			 return postResult ? "success" : "error";
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem  "+ e.getMessage());
			 
			 return "error";
		 }
		 
	}
	 /**
	  * zusegchiin tsalingiin hadaglagdsan tootsoog db gees shuuh 
	  * @param anyId anyWorkConfirmId  
	  * @version 1.0
	  * @exception ymarch turliin exception  aldaag hevlene 
	  * @Return herev aldaa garval null ugui bol UserSalaryDTO butsaana
	  * 
	  * */
	@RequestMapping(value="/getuserdbsalary",method=RequestMethod.POST)
	public @ResponseBody UserSalaryDTO postUserSalary(@RequestBody String jsonObj) {
		
		 try {
			 long anyId = new JSONObject(jsonObj).getLong("anyId");
			 //System.out.println("slicersalary getting param "+anyId);
			 return slicerSalaryCalculationService.getDbSalaryInfo(anyId);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("db slicer salary info problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	 /**
	  * zusegchidiin bolon naagdchdiin togtmol tsalin zasah
	  * @Return String herev zuv baival success buruu baival error
	  * 
	  * */
	@RequestMapping(value="/getconstsalary",method=RequestMethod.POST)
	public @ResponseBody List getConstSalary() {
		
		 try {
			 System.out.println("for const salary");
			 
			 return slicerSalaryCalculationService.getConstSalaryList();
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("db slicer salary info problem  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	@RequestMapping(value="/updateconstsalary",method=RequestMethod.POST)
	public @ResponseBody String updateConstSalary(@RequestBody String json) {
		try {
			JSONObject obj = new JSONObject(json);
			double constSalary = obj.getDouble("constSalary");
			long constId = obj.getLong("constId");
			return slicerSalaryCalculationService.updateConstSalaryPrice(constSalary, constId) ? "success" :
					"error";
		}
		catch(Exception e) {
			e.printStackTrace();
			return "error";
		}
		
		
	}
	
}
