package com.banqtech.core.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.language.bm.PhoneticEngine;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.core.dto.UserDTO;
import com.banqtech.core.dto.UserDeliveryStatistic;
import com.banqtech.core.model.Menu;
import com.banqtech.core.model.Role;
import com.banqtech.core.model.RoleMenuRel;
import com.banqtech.core.model.User;
import com.banqtech.core.model.UserRoleRel;
import com.banqtech.core.service.BanqtechCoreService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;

@RestController
@RequestMapping("/admin")
public class BanqtechCoreSystemController {
	@Autowired
    BanqtechCoreService banqtechCoreService;
    @Autowired
    JdbcTemplate jdbctemplate;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private TokenStore tokenStore;

    //get logineduser delivery statistic controller
    @RequestMapping(value="/getstatistic",method=RequestMethod.GET)
    public String getUserDeliveryStatistic() {
    	try {
    		String dateString= new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    		System.out.println("the current date "+dateString);
    		User loginedUser = banqtechCoreService.getLoginedUser();
    		String userStr = "";

    		if(banqtechCoreService.hasRole(new String[] {"DELIVERY"})) {
    			userStr = " and user_id = ? ";
    		}	
    		else if(banqtechCoreService.hasRole(new String[] {"OPERATOR"})) {
    			userStr = " and reg_user_id = ? ";
    		}
    		else {
    			userStr = "";
    		}
    		
    		
    		String countingQueryAll = " select \r\n" + 
    				"	count(*) \r\n" + 
    				"	from del_delivery where date(created_date)= ?  "+userStr+"";
    		
    		String countingQuery = " select \r\n" + 
    				"	count(*) \r\n" + 
    				"	from del_delivery where date(created_date)= ? and del_status=? "+userStr+"";
    		
    		long totalDeliveryCount ;
    		long totalDeclinedCount;
    		long totalDoneCount;
    		long totalActiveCount;
    		if(userStr.isEmpty()) {
    			totalDeliveryCount = banqtechCoreService.getCountingQueryResult(countingQueryAll, new Object[] {dateString});
    			totalDeclinedCount = banqtechCoreService.getCountingQueryResult(countingQuery, new Object[] {dateString,2});
    			totalDoneCount = banqtechCoreService.getCountingQueryResult(countingQuery, new Object[] {dateString,1});
    			totalActiveCount = banqtechCoreService.getCountingQueryResult(countingQuery, new Object[] {dateString,0});
    		}
    		else {
    			totalDeliveryCount = banqtechCoreService.getCountingQueryResult(countingQueryAll, new Object[] {dateString,loginedUser.getId()});
    			totalDeclinedCount = banqtechCoreService.getCountingQueryResult(countingQuery, new Object[] {dateString,2,loginedUser.getId()});
    			totalDoneCount = banqtechCoreService.getCountingQueryResult(countingQuery, new Object[] {dateString,1,loginedUser.getId()});
    			totalActiveCount = banqtechCoreService.getCountingQueryResult(countingQuery, new Object[] {dateString,0,loginedUser.getId()});
    		}
    		
    		System.err.println("ene bol all in all "+new Gson().toJson(new UserDeliveryStatistic(totalDeliveryCount, totalDeclinedCount, totalDoneCount, totalActiveCount)));
    		
    		return new Gson().toJson(new UserDeliveryStatistic(totalDeliveryCount, totalDeclinedCount, totalDoneCount, totalActiveCount));
    		
    		 
    	}
    	catch(Exception e) {
    		System.err.println("statistic error "+e.getMessage());
    		return e.getMessage();
    	}
    }
    
    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public void logout(HttpServletRequest request) {
    	System.out.println("the user will sign out from system");
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null) {
            String tokenValue = authHeader.replace("Bearer", "").trim();
            OAuth2AccessToken accessToken = tokenStore.readAccessToken(tokenValue);
            //System.out.println("logout token == > "+accessToken);
            tokenStore.removeAccessToken(accessToken);
        }
    }
    
    @RequestMapping(path="/core/postrole" , method=RequestMethod.POST, produces = "application/json")
    public String postSystemRole(@RequestBody String jsonString){
    	try {
    		JSONObject obj = new JSONObject(jsonString);
        	System.out.println("System core role post request is came "+ obj.getString("name"));
        	if(!obj.isNull("name") && !obj.isNull("defination") && !obj.isNull("vmenus")) {
        		String name = obj.getString("name");
        		String defination = obj.getString("defination");
        		JSONArray vmenus = obj.getJSONArray("vmenus");
        		Role new_role = new Role();
        		new_role.setName(name);
        		new_role.setDefination(defination);
        		banqtechCoreService.saveObject(new_role);
        		System.out.println("before new role "+new_role.getId());
        		if(vmenus.length()>0) {
        			for(int j = 0;j<vmenus.length();j++) {
        				String menu_id = vmenus.get(j).toString();
        				RoleMenuRel new_rel =new RoleMenuRel();
        				new_rel.setRole_id(new_role.getId().toString());
        				new_rel.setMenu_id(menu_id);
        				System.out.println("before new role menu");
        				banqtechCoreService.saveObject(new_rel);
        			}
        		}
        		return "true";
        	}
            return "false";
    	}
        catch(Exception e) {
        	e.printStackTrace();
        	return null;
        }
    }
    @RequestMapping(path="/core/deleteobject" , method=RequestMethod.POST, produces = "application/json")
    public String deleteObject(@RequestBody String jsonString){
    	try {
    		JSONObject obj = new JSONObject(jsonString);
        	
        	if(!obj.isNull("tablename") &&  !obj.isNull("ids")) {
        		//System.out.println("System core delete object request is came "+ obj.getString("ids"));
        		String tablename = obj.getString("tablename");
        		JSONArray del_ids = obj.getJSONArray("ids");
        		if (del_ids.length()>0) {
        			for (int l = 0;l<del_ids.length();l++) {
        				int del_id = del_ids.getInt(l);
        				banqtechCoreService.deleteRecord("delete from "+tablename+" where id in (?)", new Object[] {del_id});
        			}
        		}
    			
    			return "true";
        	}
            return "false";
    	}
        catch(Exception e) {
        	e.printStackTrace();
        	return null;
        }
    }
    @RequestMapping(path="/core/postuser" , method=RequestMethod.POST, produces = "application/json")
    public String postSystemUser(@RequestBody String jsonString){
    	try {
    		if(!banqtechCoreService.hasRole(new String[] {"ADMIN"})) {
    			return "norole";
    		}
    		
    		
    		System.out.println("the new user request is came "+jsonString);
    		
    		JSONObject obj = new JSONObject(jsonString);
        	if(!obj.isNull("userPhone") && !obj.isNull("userEmail") &&
        			!obj.isNull("userPassword") && 
        			!obj.isNull("userRoleId") && !obj.isNull("userId")) {
        		
        		
        		long userId = obj.getLong("userId");
        		String usernameAndmail = obj.getString("userEmail");
        		String countQuery = "select count(*) "
        				+ "from banqtechcore_user where UPPER(username) = UPPER('"+usernameAndmail+"') ";
        		String countQuery1 = "select count(*) "
        				+ "from banqtechcore_user where UPPER(email) = UPPER('"+usernameAndmail+"') ";
        		long isExist = banqtechCoreService.getCountingQueryResult(countQuery, null);
        		long emailCheck=banqtechCoreService.getCountingQueryResult(countQuery1, null);
        		
        		if(userId==0 && emailCheck>0 && isExist>0) {
        			System.out.println("here the dublication");
        			return "dublicated";
        			
        		}
        		if(obj.getString("userPassword").trim().isEmpty()) {
        			return "noPassword";
        		}
        		String password=null;
        		
        		if(!obj.getString("userPassword").trim().isEmpty())
        			password= this.passwordEncoder.encode(obj.getString("userPassword"));
        		String firstName = obj.getString("firstName");
        		String lastName = obj.getString("lastName");
        		String phonenumber = obj.getString("userPhone");
        		long userRoleId = obj.getLong("userRoleId");
        		int userType = obj.getInt("userType");
        		double loanLimit = obj.getDouble("loanLimit");
        		User new_user=null;
        		
        		if(userId==0) {
        			new_user = new User();
        			//new_user.setId(Long.valueOf(0));
        		}
        		else {
        			String hql="from User where id=?0";
        			new_user = (User)banqtechCoreService.getCurrentById(hql, userId);
        		}
        		new_user.setFirstName(firstName);
        		new_user.setLastName(lastName);
        		new_user.setUserType(userType);
        		new_user.setLoanLimit(loanLimit);
        		
        		new_user.setPhonenumber(phonenumber);
        		if(password!=null)
        			new_user.setPassword(password);
        		

    			new_user.setUsername(usernameAndmail);
    			new_user.setEmail(usernameAndmail);
        		if(new_user.getId()==null
        				|| new_user.getId()==0) {
        			banqtechCoreService.saveObject(new_user);
        		}
        		else {
        			banqtechCoreService.updateObject(new_user);
        		}
        		
        		String deleteQuery = "delete from banqtechcore_userrolerel where user_id = ? ";
        		
        		banqtechCoreService.deleteRecord(deleteQuery, new Object[] {userId});
        	
				UserRoleRel new_rel =new UserRoleRel();
				new_rel.setUser_id(new_user.getId().toString());
				new_rel.setRole_id(String.valueOf(userRoleId));
				
				System.out.println("before new user role");   				
				banqtechCoreService.saveObject(new_rel);
        		return "success";	
        	}
            return "error";
    	}
        catch(Exception e) {
        	//e.printStackTrace();
        	System.err.println("iishee irsen "+e.getMessage());
        	return e.getMessage();
        }
    }
    
    
    @RequestMapping(value="/getuser/{userId}", method=RequestMethod.GET)
    public @ResponseBody String getUserDTO(@PathVariable long userId) {
    	//System.out.println("the request is came");
    	if(userId>0) {
    		//System.out.println("the request is came "+userId);
    		
    		String hql="from User where id=?0";
			User currentUser = (User)banqtechCoreService.getCurrentById(hql, userId);
			if(currentUser!=null) {
				try {
					//System.out.println("until here the code "+currentUser.getEmail());
					long sUserId = currentUser.getId();
					String firstName = currentUser.getFirstName();
					String lastName = currentUser.getLastName();
					String userPhone = currentUser.getPhonenumber();
					String userEmail = currentUser.getEmail();
					int userType= currentUser.getUserType();
					double loanLimit = currentUser.getLoanLimit();
					String singleFieldQuery = "select role_id from banqtechcore_userrolerel where user_id=? ";
					long userRoleId 
						= Integer.parseInt(banqtechCoreService.getCurrentFieldQuery(singleFieldQuery, new Object[] {sUserId}));
					
					return new Gson().toJson(new UserDTO(sUserId,firstName,
							lastName,userPhone,userEmail,userRoleId,userType,loanLimit));
					
					
				}
				catch(Exception e) {
					System.err.print("hereglegch zasah uyiin aldaa  "+ e.getMessage());
				}
				
			}
			
    	}
    	return new Gson().toJson(new UserDTO(0,"","","","",0,0,0));
    }
    @RequestMapping(value="/deleterecord",method=RequestMethod.POST)
    public void deleteRecods(@RequestBody String jsonStr) throws Exception {
    	System.out.println(jsonStr);
    	JSONArray newJSONArray=new JSONArray(jsonStr);
    	if(newJSONArray.length()>0) {
    		String delIndexes=null;
    		for (int i=0;i<newJSONArray.length();i++) {
    			long userId = newJSONArray.getJSONObject(i).getLong("userId");
    			if(i==0) {
    				delIndexes=String.valueOf(userId);
    			}
    			else {
    				delIndexes=delIndexes+","+String.valueOf(userId);
    			}
    		}
    		if(delIndexes!=null) {
    			System.out.println(delIndexes);
    			String deleteQuery = "delete from banqtechcore_user where id in ("+delIndexes+")";
    			banqtechCoreService.deleteRecord(deleteQuery, null);
    			
    		}
    	}
    }
    
    
    
}
