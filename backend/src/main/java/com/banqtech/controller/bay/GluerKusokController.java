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

import com.banqtech.dto.bay.PvhKusokListDTO;
import com.banqtech.model.core.User;
import com.banqtech.service.bay.PvhKusokGluerService;
import com.banqtech.service.bay.PvhService;
import com.banqtech.service.core.BanqtechCoreService;

@RestController
@RequestMapping("/admin/work/gluer/kusok")
public class GluerKusokController {
	@Autowired 
	BanqtechCoreService coreService;
	@Autowired
	PvhService pvhService;
	@Autowired 
	PvhKusokGluerService pvhGluerService;
	private static Logger logger = LogManager.getLogger(GluerKusokController.class);
	
	 /**
	  * shine kusokiin naagch nart zoriulsan jagsaalt avah
	  * @param dStataus status iin paramter  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaana aldaag hevlene 
	  * @Return 'success'
	  * 
	  * */
	
	@RequestMapping(value="/getkusokpvhwork",method=RequestMethod.POST)
	public @ResponseBody PvhKusokListDTO getKusokListForWorking(@RequestBody String ctx) {
		 
		 try {
			 System.out.println("something came here ");
			 return pvhGluerService.getPvhKusokListDTO(ctx);
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 logger.error("kusok pvh "
			 		+ " uurtuu avah uyed aldaa garlaa  "+ e.getMessage());
			 return null;
		 } 
	}
}
