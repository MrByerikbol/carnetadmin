package com.banqtech.controller.bay;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LocaleController {
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@RequestMapping(value = "/translations",method=RequestMethod.POST)
	public String getLocaleMessages (@RequestBody String localeJSON) {
		try{
			//System.out.println("localJSON "+localeJSON);
			JSONObject obj = new JSONObject(localeJSON);
			String locale=obj.getString("locale");
			String columnName = "locale_val";
			if("ru".equals(locale)) {
				columnName=columnName+"_ru";
			}
			String sqlQuery =  " select "+columnName+" from enu_locale_message where upper(locale_key)=upper(?) ";
			String result = jdbcTemplate.queryForObject(sqlQuery, new Object[] {obj.getString("key")} , String.class);
			return result;
		}
		catch(Exception e) {
			//e.printStackTrace();
			return "";
		}
	}
}
