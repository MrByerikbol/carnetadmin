
package com.banqtech.service.core;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.dao.core.BanqtechCoreDAO;
import com.banqtech.dao.core.BanqtechCoreNativeDAO;
import com.banqtech.dto.core.LoginedUserDTO;
import com.banqtech.dto.core.LoginedUserRoleDTO;
import com.banqtech.model.core.ClientMenu;
import com.banqtech.model.core.DataSourceResult;
import com.banqtech.model.core.Menu;
import com.banqtech.model.core.User;
import com.banqtech.model.core.UserRoleRel;
@Service
@Transactional
public class BanqtechCoreService {
    @Autowired
    @Qualifier("banqtechcoredao")
    public BanqtechCoreDAO banqtechcoredao;
    @Autowired 
    @Qualifier("banqtechcorenativedao")
    private  BanqtechCoreNativeDAO banqtechcorenativedao;
  
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public long getCountingQueryResult(String countQuery,Object[] params) {
    	return Long.parseLong(banqtechcorenativedao.queryForLong(countQuery, params).toString());
    }
    public String getCurrentFieldQuery(String singleFieldQuery,Object[] params) {
    	return banqtechcorenativedao.getCurrentField(singleFieldQuery, params);
    }
    public List<ClientMenu> getRoleMenus(String rolename){
        try {
    		List<Menu> dbmenus = banqtechcoredao.getRoleMenus(rolename);
    		List<ClientMenu> r_menus = new ArrayList<ClientMenu>();
    		
    		if(dbmenus.size()>0) {
    			for(Menu menu:dbmenus) {
    				ClientMenu cmenu = new ClientMenu();
    				if(menu.getChildren().size()>0) {
    					List<Menu> clientchildren = new ArrayList<Menu>();
    					
    					for(int c = 0;c<menu.getChildren().size();c++) {
    						Menu child=menu.getChildren().get(c);
    						child.setChildren(null);
    						clientchildren.add(child);
    					}
    					
    					cmenu.setChildren(clientchildren);
    					
    				}
    				else {
    					cmenu.setChildren(null);
    				}
    				cmenu.setId(menu.getId());
    				cmenu.setIcon(menu.getIcon());
    				cmenu.setName(menu.getName());
    				cmenu.setTitle(menu.getTitle());
    				cmenu.setUrl(menu.getUrl());
    				r_menus.add(cmenu);
    			}
    		}
    		
    		return r_menus;
    	}
    	catch (Exception e) {
    		e.printStackTrace();
    		return null;
    	}
    }
    public boolean saveObject(Object object){
        return banqtechcoredao.saveObject(object);
    }
    public List<Menu> getSystemMenus(){
    	return banqtechcoredao.getSystemMenus();
    			
    }
    public DataSourceResult getKendGridData(String jsonString,Object[] queryparameters) {
    	try {
    		return banqtechcorenativedao.getGeneralKendoGridData(jsonString, queryparameters);
    	}
    	catch (Exception e) {
    		e.printStackTrace();
    		return null;
    	}
    }
    public boolean nativeSave(String query,Object[] params) {
    	return banqtechcoredao.saveNative(query,params);
    }
    @SuppressWarnings("rawtypes")
	public List getNativeList(String query,Object[] queryparameters) {
    	return banqtechcorenativedao.getNativeList(query, queryparameters);
    }
	public Object getCurrentObject(String query , Object[] queryparameters) {
		return banqtechcorenativedao.getCurrentObject(query, queryparameters);
	}
	public Object getBanqtechCurrentObject(String query , Object[] queryparameters) {
		return banqtechcorenativedao.getBanqtechCurrentObject(query, queryparameters);
	}
    
	public Object getNativeListSP(String query) {
		return banqtechcorenativedao.getNativeListSP(query);
	}
	
	public double getTotalKm(String d,String v,String f) {
		return banqtechcorenativedao.getTotalKm(d, v, f);
	}
	public boolean deleteRecord(String deleteQuery , Object[] params) {
		return banqtechcorenativedao.deleteRecord(deleteQuery, params);
	}
	public Object getCurrentHQL(String hql,String param) {
		return banqtechcoredao.getCurrentHQL(hql,param);
	}
	public Object getCurrentById(String hql,long id) {
		return banqtechcoredao.getCurrentById(hql, id);
	}
	public boolean updateObject(Object object) {
		return banqtechcoredao.updateRecord(object);
	}
	public boolean deleteRecordByMultiParam(String query , Object[] params, int[] types) {
		return banqtechcorenativedao.deleteRecordByMultiParam(query, params, types);
	}
	
	/**
	 * Systemd nevtertsen bgaa hereglegchiig oloh
	 * @param nevtersen hereglegchiin Username .
	 * @return nevtersen hereglegchiin DTO buyu LoginedUserDTO uusgej butsaana
	 */
	public LoginedUserDTO getLoginedUserDTO(String userName) {
		String hql = "from User user where user.username=?0";
		User loginedUser = (User)banqtechcoredao.getCurrentHQL(hql, userName);
		System.out.println("loginedUser "+loginedUser.getUsername());
		if(loginedUser!=null){
			LoginedUserDTO logined = new LoginedUserDTO();
			logined.setUserId(loginedUser.getId());
			
			logined.setFirstName(loginedUser.getFirstName());
			logined.setLastName(loginedUser.getLastName());
			//logined.setCustomer(convertCustomerToCustomerDTO(loginedUser.getCustomer()));
			List<LoginedUserRoleDTO> userRoles = new ArrayList<LoginedUserRoleDTO>();
			for(UserRoleRel vrole : loginedUser.getVroles()) {
				userRoles.add(convertUserRoleToUserRoleDTO(vrole));
			}
			logined.setRoles(userRoles);
			return logined;
		}		
		return null;
		
	}
	public LoginedUserRoleDTO convertUserRoleToUserRoleDTO(UserRoleRel vrole) {
		LoginedUserRoleDTO loginedUserDTO = new LoginedUserRoleDTO();
		loginedUserDTO.setRoleId(vrole.getRole().getId());
		loginedUserDTO.setRoleName(vrole.getRole().getName());
		
		return loginedUserDTO;
	}
	
	
	public List getListByNamedParam(String query , Map<String, List> param) {
		return banqtechcorenativedao.getListByNamedParam(query, param);
	}
	
	
	

	public void updateRecord(String updateQuery , Object[] params ){
		try {
			banqtechcorenativedao.updateRecord(updateQuery,params);
		}
		
		catch(RuntimeException e) {
			//e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
	public Object getCurrentByAnyField(String hql , String fieldValue) {
		return banqtechcoredao.getObjectByAnyField(hql, fieldValue);
	}
	
	/**
	 * Systemd nevtertsen bgaa hereglegchiig oloh
	 * @param ymarch param damjuulahgui
	 * @return nevtersen hereglegchiig spring security giin tuslamjtai neriig olood daraa n ter davtagdahgui nereer n hereglegchiin model olno 
	 */
	public User getLoginedUser () {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (!(authentication instanceof AnonymousAuthenticationToken)) {
			    String currentUserName = authentication.getName();
			    
			    User user = (User)banqtechcoredao.getObjectByAnyField("from User user where user.username=?0", currentUserName);
			    return user ;
			}
			return null;
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println("error occured when getting logined user : "+e.getMessage());
			return null;
		}
		
	}
	
	/**
	 * Ugugdusn hoyoriin date iin tomiiin oloh 
	 * @param jisheh 2 date buyu date1 ba date2 
	 * @return herev date1 ni date2 eesee ih bol 1 baga bol 2 iig butsaana tentsuu bol 3
	*/
	public int isDate1GreaterThanDate2(Date date1 , Date date2) {
		try {
			if(date1.compareTo(date2)>0) {
				return 1;
			}
			
			if(date1.compareTo(date2)==0){
				return 3;
			}
			if(date1.compareTo(date2)<0){
				return 2;
			}
			
			return 0;
		}
		catch(Exception e) {
			System.out.println("an errror occured when distinguish the given dates "+e.getMessage());
			return 0;
		}
	}	
	
	public Object getSingleObjectById(String query , Object[] params , String rowMapperClassPath){
		return banqtechcorenativedao.getSingleObjectById(query, params, rowMapperClassPath);
	}
	
	public Object getSingleObjetByMultiField(String query , Object[] params , String rowMapperClassPath) {
		return banqtechcorenativedao.getSingleObjectByMultiField(query, params, rowMapperClassPath);
		
	} 
	public Collection findAll(String query , Object[] params , String rowMapperClassPath) {
		return banqtechcorenativedao.findAll(query, params, rowMapperClassPath);
	}
	
	public long insertObjectAndGetId(String insertQuery , Object[] params) {
		return banqtechcorenativedao.insertObjectAndGetId(insertQuery, params);
	}
	public List getList(String hql) {
		return banqtechcoredao.getList(hql);
	}
	
	public boolean isLongOrInt(JSONObject jsonObj,String fieldName) {
		try {
			boolean checker=!jsonObj.isNull("taskHeaderId") ? 
					(jsonObj.get("taskHeaderId") instanceof Integer || jsonObj.get("taskHeaderId") instanceof Long
							? true : false) : false;
			return true;
		}
		catch(Exception e) {
			System.err.println("error occured when checking "+ e.getMessage());
			return false;
		}
	}
	
	public long getRecordCount(String countQuery , Object[] params) {
		return banqtechcorenativedao.queryForLong(countQuery, params);
	}
	
	public boolean hasRole(String[] roles) {
		try {
			  Collection<GrantedAuthority> authorities = (Collection<GrantedAuthority>)
			  SecurityContextHolder.getContext().getAuthentication().getAuthorities();
			  boolean hasRole = false;
			  
			  if(roles.length>0) {
				  for(int j = 0;j<roles.length;j++) {
					  String role = "ROLE_"+roles[j];
					  //System.out.println("checkr "+role);
					  for (GrantedAuthority authority : authorities) {
						 //System.out.println(authority.getAuthority().toString());
						 
					     hasRole = authority.getAuthority().toString().equals(role);
					     //System.out.println("all in all "+hasRole);
					     if (hasRole) {
					    	 return true;
					     }
					  }
				  }
			  }
			  
			  return hasRole;
		}
		catch(Exception e) {
			System.err.println("the role error "+e.getMessage());
			return false;
		}
	  
	}  
	
	public String getLoginedUserName () {

		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
		  String username = ((UserDetails)principal).getUsername();
		  return username;
		} 
		else {
		  String username = principal.toString();
		  return username;
		}
	}
	public LoginedUserDTO getLoginedUserDTONoParam() {
		String loginedUserName = getLoginedUserName();
		return getLoginedUserDTO(loginedUserName);
	}

	public double queryForSum(String sumQuery,Object[] params) {
		
		try {
			//System.out.println(sumQuery);
			double result =  jdbcTemplate.queryForObject(sumQuery,params,Double.class);
			
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println("niilber oloh uyed aldaa garlaa "+e.getMessage());
			return 0;
		}
	}
	public  String getFileExtension(String absolutePath) {
        
        if(absolutePath.lastIndexOf(".") != -1 && absolutePath.lastIndexOf(".") != 0)
        return absolutePath.substring(absolutePath.lastIndexOf(".")+1);
        else return "";
    }
	public String getRenamedName(String fileName) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");  
    	LocalDateTime now = LocalDateTime.now();
    	String formattedStr = dtf.format(now);
    	String fileNameWihtoutEx = fileName.substring(0,fileName.lastIndexOf('.'));
    	//rename
    	String ext1 = getFileExtension(fileName);
    	String renamedName=fileNameWihtoutEx+"-"+formattedStr+"."+ext1;
    	return renamedName ;
	}
	public String genCurrentDateString() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");  
    	LocalDateTime now = LocalDateTime.now().atZone(ZoneId.systemDefault()).toLocalDateTime();
    	String formattedStr = dtf.format(now);
    	return formattedStr;
	}
	
}
