package com.banqtech.core.dto;

import java.io.Serializable;

public class UserDTO implements Serializable{
	long userId;
	String firstName;
	String lastName ;
	String userPhone;
	String userEmail;
	long userRoleId ;
	public UserDTO(long userId, String firstName, String lastName, String userPhone, String userEmail,long roleId) {
		super();
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.userPhone = userPhone;
		this.userEmail = userEmail;
		this.userRoleId=roleId;
	}
}
