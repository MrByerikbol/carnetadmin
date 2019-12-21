package com.banqtech.core.controller;

import org.json.JSONObject;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class CoreQueryController {
	
	@RequestMapping(value="/user/querystring",method=RequestMethod.POST,produces="application/json")
	public String getQueryString(@RequestBody String jsonString) {
		try {
			System.out.println("it is very important "+jsonString);
			
			JSONObject obj = new JSONObject(jsonString);
			String queryname = obj.getString("queryname");
			
			if ("menulist".equals(queryname)) {
				
				return "from Menu where "
						+ "name is not NULL and name is !=''";
				
			}
				
			return null;
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
}
