package com.banqtech.controller.bay.web;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.service.bay.web.ClientOrderService;
@RestController()
@RequestMapping("/web")
public class ClientOrderController {
	
	@Autowired
	ClientOrderService clientOrderService;
	
	@RequestMapping(value="/loginsystem",method=RequestMethod.GET)
	public Map getMapRefs() {
		 try {
			 System.out.println("toke :==> "+clientOrderService.LoginToSystem());
			  return null;
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 return null;
		 }
	}
	
	
	
}
