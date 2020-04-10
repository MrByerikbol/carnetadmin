package com.banqtech.controller.bay;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.service.bay.SalaryCalculationService;
@RestController
@RequestMapping("/admin/calculation")
public class SalaryCalculationController {
	@Autowired
	SalaryCalculationService salaryService;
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
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem  "+ e.getMessage());
			 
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
}
