package com.banqtech.controller.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.core.LoginedUserDTO;
import com.banqtech.service.core.BanqtechCoreService;
@RestController
@RequestMapping("/admin/login")
public class BanqtechCoreLoginController {
	@Autowired
	BanqtechCoreService coreService;
	
	@RequestMapping(path="/getlogineduser",method=RequestMethod.GET)
	public @ResponseBody LoginedUserDTO getLoginedUser() {
		try {
			System.out.println("the main login checker request came ");
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (!(authentication instanceof AnonymousAuthenticationToken)) {
			    String currentUserName = authentication.getName();
			    //System.out.println("authenticated "+currentUserName);
			    LoginedUserDTO loginedUser = coreService.getLoginedUserDTO(currentUserName);
			    //System.out.println("before find return the user "+new Gson().toJson(loginedUser));
			    return loginedUser;
			}
			
			return null;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
}
