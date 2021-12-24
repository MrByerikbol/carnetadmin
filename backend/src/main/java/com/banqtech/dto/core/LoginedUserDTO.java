package com.banqtech.dto.core;

import java.util.List;

import com.banqtech.model.core.User;

public class LoginedUserDTO {
	private long userId = 0;
	private String lastName = null;
	private String firstName = null;
	private String imagePath=null;
	
	private String userEmail= "";
	private String userPhone = "";
	private long customerId = 0;
	
	private CustomerDTO customer ;
	private List<LoginedUserRoleDTO> roles ;
	public LoginedUserDTO() {
		
	}
	public LoginedUserDTO(User dbUser) {
		this.userId=dbUser.getId();
		this.lastName=dbUser.getLastName();
		this.firstName=dbUser.getFirstName();
		this.userEmail=dbUser.getEmail();
		this.userPhone=dbUser.getPhonenumber();
		this.customerId=  dbUser.getCustomerId() !=null ? Long.parseLong(dbUser.getCustomerId()) : 0;
		
		
		
	}
	public LoginedUserDTO(long userId, String lastName, String firstName, String imagePath, String userEmail,
			String userPhone, long customerId, CustomerDTO customer, List<LoginedUserRoleDTO> roles) {
		super();
		this.userId = userId;
		this.lastName = lastName;
		this.firstName = firstName;
		this.imagePath = imagePath;
		this.userEmail = userEmail;
		this.userPhone = userPhone;
		this.customerId = customerId;
		this.customer = customer;
		this.roles = roles;
	}
	
	
	
	
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public List<LoginedUserRoleDTO> getRoles() {
		return roles;
	}
	public void setRoles(List<LoginedUserRoleDTO> roles) {
		this.roles = roles;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserPhone() {
		return userPhone;
	}
	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}
	
	public long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}
	public CustomerDTO getCustomer() {
		return customer;
	}
	public void setCustomer(CustomerDTO customer) {
		this.customer = customer;
	}
	
}
