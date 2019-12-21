package com.banqtech.core.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.banqtech.core.config.BanqtechClassLoader;
import com.banqtech.core.model.DataSourceResult;
import com.banqtech.core.model.Role;
import com.banqtech.core.model.RoleMenuRel;
import com.banqtech.core.model.User;
import com.banqtech.core.model.UserRoleRel;
import com.banqtech.core.service.BanqtechCoreService;


@RestController
@RequestMapping("/admin")
public class BanqtechCoreSystemNewController {
	
	@Autowired
    BanqtechCoreService banqtechCoreService;
	@Autowired
	private Environment environment;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	//_________________________________for system menu________________________________________________
	@RequestMapping(path="/core/getuserlist" , method=RequestMethod.POST, produces = "application/json")
    public @ResponseBody Object postSystemRole(@RequestBody String jsonString){
    	try {
    		System.out.println("this is request params "+jsonString);
    		BanqtechClassLoader loader = new BanqtechClassLoader();
    		String queryString = loader.getCommonKendoGridQuery("com.banqtech.core.query.BanqtechCoreQuery",
    				"userListQuery");
    		List data = banqtechCoreService.getNativeList(queryString,null);
    		DataSourceResult result = new DataSourceResult();
    		
    		result.setData(data);
    		result.setTotal(Long.parseLong((String.valueOf(data.size()))));
    		
    		return result;
    		
    	}
        catch(Exception e) {
        	e.printStackTrace();
        	return null;
        }
    }
	//____________________________________for post user__________________________________________________
	@RequestMapping(path="/core/postuser",method=RequestMethod.POST,consumes = { "multipart/form-data" })
	@ResponseBody
	public  Object postUser (@RequestParam("userFile")  MultipartFile multiPartFile ,
			@RequestParam("userData") @Valid @NotNull @NotBlank String userData) {
		try {
			
			//System.out.println("this is multipartrequest "+multiPartFile.getOriginalFilename() + " userData " +userData );
			
			 // Get the file and save it somewhere
            //byte[] bytes = multiPartFile.getBytes();
            //String uploadPath = environment.getProperty("uploadimage.path");

            //Path path = Paths.get(uploadPath + multiPartFile.getOriginalFilename());
            //Files.write(path, bytes);
			
			
			JSONObject jsonObj = new JSONObject(userData);
			System.out.println("this is cool "+jsonObj.getString("userFirstName"));
			
			String userFirstName = jsonObj.getString("userFirstName");
			String userLastName = jsonObj.getString("userLastName");
			String userEmail = jsonObj.getString("userEmail");
			String userPhone = jsonObj.getString("userPhone");
			String userPassword = jsonObj.getString("userPassword");
			
			
			User newUser = new User();
			newUser.setFirstName(userFirstName);
			newUser.setLastName(userLastName);
			newUser.setUsername(userEmail);
			newUser.setEmail(userEmail);
			newUser.setPhonenumber(userPhone);
			newUser.setPassword(this.passwordEncoder.encode(userPassword));
			
			banqtechCoreService.saveObject(newUser);
			
			String new_user_id = String.valueOf(newUser.getId());
			UserRoleRel new_user_role_rel =new UserRoleRel();
			new_user_role_rel.setRole_id(String.valueOf(5));
			new_user_role_rel.setUser_id(new_user_id);
			
			banqtechCoreService.saveObject(new_user_role_rel);
			
              
			
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}

}
