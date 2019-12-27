package com.banqtech.dto.core;

import java.io.Serializable;



public class CustomerDTO implements Serializable{
	private long customerId = 0;
	private String customerShortAddress = "";
	private String customerName = "";
	public CustomerDTO() {
		
	}
	
	public CustomerDTO(long customerId, String customerShortAddress,String customerName) {
		super();
		this.customerId = customerId;
		this.customerShortAddress = customerShortAddress;
		this.customerName=customerName;
	}


	public long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}
	public String getCustomerShortAddress() {
		return customerShortAddress;
	}
	public void setCustomerShortAddress(String customerShortAddress) {
		this.customerShortAddress = customerShortAddress;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	

}
