package com.banqtech.controller.bay;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.service.bay.ClientService;
import com.mysql.cj.x.protobuf.MysqlxCrud.Collection;
@RestController
@RequestMapping("/admin/order/client")
public class BackendClientController {
	 @Autowired
	 ClientService clientService;
	 @Autowired
	 JdbcTemplate jdbcTemplate;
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
	 
	 
	 // client raskroi nemeh 2021-05-03 Kostanai ybah gj baigaad hiilee shvv de 
	 @RequestMapping(value="/addraskroi",method=RequestMethod.POST)
	 public String addNewRaskroi(@RequestBody RaskroiDTO raskroi) {
		 try {
			 String insertQuery = " insert into bay_raskroi_info (address,phone,system_ip,name,is_post_user) values(?,?,?,?,?) ";
			 jdbcTemplate.update(insertQuery,new Object[] 
					 {raskroi.getAddress(),raskroi.getPhone(),raskroi.getSystemIp(),raskroi.getName(),raskroi.getIsPostUser()});
			 
			 return "success";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 return "error";
		 }
		
	 }
	 
	
	 
	 @RequestMapping(value="/delraskroi",method=RequestMethod.POST)
	 public String delRaskroi(@RequestBody String json) {
		 try {
			 long infoId = new JSONObject(json).getLong("infoId");
			 String delQuery ="delete from bay_raskroi_info where info_id = ?";
			 jdbcTemplate.update(delQuery,new Object[] {infoId});
			 
			 
			 return "success";
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 return "error";
		 }
		
	 }
	 
	 static class RaskroiDTO{
		
		String address;
		String phone ;
		String systemIp;
		String name ;
		int isPostUser;
		public RaskroiDTO() {}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		public String getSystemIp() {
			return systemIp;
		}
		public void setSystemIp(String systemIp) {
			this.systemIp = systemIp;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}

		 public int getIsPostUser() {
			 return isPostUser;
		 }

		 public void setIsPostUser(int isPostUser) {
			 this.isPostUser = isPostUser;
		 }
	 }
	 
}
