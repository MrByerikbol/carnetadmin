package com.banqtech.dto.bay;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.bay.PvhKusok;
import com.banqtech.model.core.User;

public class PvhKusokDTO implements Serializable{
	long kusokId;
	long userId;
	double totalKusokPrice;
	String orderNumber ;
	int kusokStatus;
	String userInfo;
	String orderDate ;
	double takenCostByCash;
	double takenCostByCard; 
	
	OrderUserDTO orderUser ;
	List<DelProductRelDetailDTO> relDetails;
	String createdDate ;
	int totalMetr ;
	public PvhKusokDTO() {
		this.kusokId=0;
		this.userId=0;
		
	}
	
	public PvhKusokDTO(PvhKusok dbPvhKusok) {
		this.kusokId=dbPvhKusok.getKusokId();
		this.userId=Long.valueOf(dbPvhKusok.getUserId());
		this.kusokStatus=dbPvhKusok.getKusokStaus();
		this.takenCostByCard=dbPvhKusok.getTakenCostByCard();
		this.takenCostByCash=dbPvhKusok.getTakenCostByCash();
		if (userId>0) {
			User user = dbPvhKusok.getUser();
			String firstName = user.getFirstName();
			String lastName = user.getLastName();
			String phoneNumber=user.getPhonenumber();
			this.orderUser = new OrderUserDTO(this.userId, firstName, lastName, phoneNumber);
		}
		this.totalKusokPrice=dbPvhKusok.getTotalKusokPrice();
		if(dbPvhKusok.getRelDetails().size()>0) {
			this.relDetails=new ArrayList<>();
			for(DelProductDetail pvh: dbPvhKusok.getRelDetails()) {
				this.relDetails.add(new DelProductRelDetailDTO(pvh));
			}
		}
		else {
			this.relDetails=new ArrayList<>();
		}
	}
	public long getKusokId() {
		return kusokId;
	}
	public void setKusokId(long kusokId) {
		this.kusokId = kusokId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public double getTotalKusokPrice() {
		return totalKusokPrice;
	}
	public void setTotalKusokPrice(double totalKusokPrice) {
		this.totalKusokPrice = totalKusokPrice;
	}
	public List<DelProductRelDetailDTO> getRelDetails() {
		return relDetails;
	}
	public void setRelDetails(List<DelProductRelDetailDTO> relDetails) {
		this.relDetails = relDetails;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public OrderUserDTO getOrderUser() {
		return orderUser;
	}

	public void setOrderUser(OrderUserDTO orderUser) {
		this.orderUser = orderUser;
	}

	public int getKusokStatus() {
		return kusokStatus;
	}

	public void setKusokStatus(int kusokStatus) {
		this.kusokStatus = kusokStatus;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public int getTotalMetr() {
		return totalMetr;
	}

	public void setTotalMetr(int totalMetr) {
		this.totalMetr = totalMetr;
	}

	public String getUserInfo() {
		return userInfo;
	}

	public void setUserInfo(String userInfo) {
		this.userInfo = userInfo;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public double getTakenCostByCash() {
		return takenCostByCash;
	}

	public void setTakenCostByCash(double takenCostByCash) {
		this.takenCostByCash = takenCostByCash;
	}

	public double getTakenCostByCard() {
		return takenCostByCard;
	}

	public void setTakenCostByCard(double takenCostByCard) {
		this.takenCostByCard = takenCostByCard;
	}
}
