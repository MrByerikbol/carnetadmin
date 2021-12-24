package com.banqtech.controller.core;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.model.core.ClientMenu;
import com.banqtech.model.core.Menu;
import com.banqtech.model.core.User;
import com.banqtech.model.core.UserRoleRel;
import com.banqtech.service.core.BanqtechCoreService;



@RestController
@RequestMapping("/admin")
public class BanqtechCoreAdminController{

    @Autowired
    BanqtechCoreService banqtechCoreService;
    @Autowired
    JdbcTemplate jdbctemplate;

    @CrossOrigin(origins = "http://localhost:8080")
    @RequestMapping(value = "/user/menu",method = RequestMethod.GET)
    public List<ClientMenu> getMenus (){
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    	if (!(authentication instanceof AnonymousAuthenticationToken)) {
    	    String currentUserName = authentication.getName();
    	    //System.out.println("current loginned user "+currentUserName);
    	    if("103".equals(currentUserName)) {
    	    	return banqtechCoreService.getRoleMenus("ROLE_SUPER");
    	    }
    	    else {
    	    	User logineduser = (User)banqtechCoreService.getCurrentHQL("from User where username = ?0",currentUserName);
    	    	List<UserRoleRel> vroles = logineduser.getVroles();
    	    	for (UserRoleRel vrole : vroles) {
    	    		if(!"ADMIN".equals(vrole.getRole().getName())) {
    	    			return banqtechCoreService.getRoleMenus(vrole.getRole().getName());
    	    			
    	    		}
    	    	}
    	    }
    	    return null;
    	    
    	}
    	else {
    		return null;
    	}
    	
        
    }

    @CrossOrigin(origins = "http://localhost:8080")
    @RequestMapping(path="/user/postmenu" , method=RequestMethod.POST, produces = "application/json")
    public String postSystemMenu(@RequestBody Menu  menu){
    	System.out.println("this is the menu title "+ menu.getTitle());
    	banqtechCoreService.saveObject(menu);
        return "true";
    }
    @CrossOrigin(origins = "http://localhost:8080")
    @RequestMapping(path="/user/menulist" , method=RequestMethod.GET, produces = "application/json")
    public @ResponseBody List<Menu> getMenuList(){
    	return banqtechCoreService.getSystemMenus();
    }
    @RequestMapping(path="/user/kendogeneral", method=RequestMethod.POST,produces="application/json")
    public @ResponseBody Object generalKendo(@RequestBody String jsonString ) {
    	try {
    		System.out.println(jsonString);
    		
    		//System.out.println(new Gson().toJson(banqtechCoreService.getHQLResult(jsonString)));
    		
    		//System.out.println(new Gson().toJson(banqtechCoreService.getKendGridData(jsonString,null)));
    		
    		return banqtechCoreService.getKendGridData(jsonString,null);
    	}
    	catch (Exception e) {
    		e.printStackTrace();
    		return null;
    	}
    } 
    
    
    
   

   

}
