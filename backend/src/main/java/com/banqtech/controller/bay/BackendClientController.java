package com.banqtech.controller.bay;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.service.bay.ClientService;
@RestController
@RequestMapping("/admin/order/client")
public class BackendClientController {
	 @Autowired
	 ClientService clientService;
	
	 private static Logger logger = LogManager.getLogger(BackendClientController.class);
	 
	 /**
	  * zahialgiin zeel tulultiin jagsaalt avah
	  * @param String ctx bootstap table generated json string
	  * @return herev aldaa uusehgui bol 'success' aldaa uusvel 'error' butsaana
	  * */
	 @RequestMapping(value="/orderlist",method=RequestMethod.POST)
	 public OrderListDTO postOrderLoan(@RequestBody String ctx ) throws Exception{
		  try {
			  //System.out.println("clientiin notification list irlee "+ctx);
			  return clientService.getOrderList(ctx);
		  } 
		  catch(Exception e) {
			  logger.error("client zahialgiin jagsaalt avah uyed aldaa garlaa: "+ e.getMessage()); 
			  return null;
		  }
	 }
	 
	 
	 
	 
	 
	 
}
