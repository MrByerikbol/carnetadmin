package com.banqtech.core.service;

import com.banqtech.core.dao.UserDAO;
import com.banqtech.core.model.Role;
import com.banqtech.core.model.User;
import com.banqtech.core.model.UserRoleRel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


@Service(value = "userService")
public class UserServiceImpl implements UserDetailsService, UserService {

	@Autowired
	private UserDAO userDao;

	@Override
	public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
		User user = userDao.findByUsername(userId);
		if(user == null){
			throw new UsernameNotFoundException("Invalid username or password.");
		}

		List<Role> roles = null;
		if(user.getVroles().size()>0){
			roles=new ArrayList<Role>();
			for(UserRoleRel vrole : user.getVroles()){
				roles.add(vrole.getRole());
			}
			return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), translate(roles));
		}
		else {
			// when the role not found must find thr main role
			throw new UsernameNotFoundException("Invalid username or password.");
		}


	}


	/**
	 * Translates the List<Role> to a List<GrantedAuthority>
	 * @param roles the input list of roles.
	 * @return a list of granted authorities
	 */
	private Collection<? extends GrantedAuthority> translate(List<Role> roles) {
		List<GrantedAuthority> authorities = new ArrayList<>();
		for (Role role : roles) {
			String name = role.getName().toUpperCase();
			//Make sure that all roles start with "ROLE_"
			if (!name.startsWith("ROLE_"))
				name = "ROLE_" + name;
			authorities.add(new SimpleGrantedAuthority(name));
		}
		return authorities;
	}

	/*private List<SimpleGrantedAuthority> getAuthority() {

		return Arrays.asList(new SimpleGrantedAuthority("ROLE_ADMIN"));

	}*/


}
