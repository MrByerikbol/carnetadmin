package com.banqtech.model.bay.web;

import java.time.LocalDateTime;

public class ClientNumber {
	private long numberId ;
	private long userId ;
	private int isCalled;
	private LocalDateTime createdDate;
	private String phoneNumber ;
	
	public long getNumberId() {
		return numberId;
	}
	public void setNumberId(long numberId) {
		this.numberId = numberId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public int getIsCalled() {
		return isCalled;
	}
	public void setIsCalled(int isCalled) {
		this.isCalled = isCalled;
	}
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	
	
}
