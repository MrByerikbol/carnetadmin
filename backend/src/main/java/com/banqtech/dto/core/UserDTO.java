package com.banqtech.dto.core;

import java.io.Serializable;

public class UserDTO implements Serializable{
	long userId;
	String firstName;
	String lastName ;
	String userPhone;
	String userEmail;
	long userRoleId ;
	int userType;
	double loanLimit;
	String shortIntroduction ;
	
	public UserDTO(long userId, String firstName, 
			String lastName, String userPhone, 
			String userEmail,long roleId,int userType,double loanLimit,String shortIntroduction) {
		super();
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.userPhone = userPhone;
		this.userEmail = userEmail;
		this.userRoleId=roleId;
		this.userType=userType;
		this.loanLimit=loanLimit;
		this.shortIntroduction=shortIntroduction;
		
	}
}
