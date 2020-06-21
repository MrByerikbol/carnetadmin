package com.banqtech.dto.core;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.banqtech.model.core.DeliveryProductRel;
import com.banqtech.model.core.SDelivery;
public class DeliveryDTO implements Serializable{
	String userId ;
	int isLoan ;
	double loan;
	long deliveryId;
	List<DeliveryProductDTO> deliveryProducts;
	double totalProductPrice;
	double totalCash;
	String orderNumber ;
	String userInfo;
	double listCount ;
	double pvhCount ;
	String orderDate ;
	int delStatus;
	int listStatus;
	int pvhStatus;
	String waitingReason;
	int isWaiting ;
	double takenCostByCard;
	double takenCostByCash;
	long regUserId ;
	double deliveryLoan;
	String regUserInfo;
	
	public void setUserInfo(String userInfo) {
		this.userInfo = userInfo;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	public double getListCount() {
		return listCount;
	}
	public void setListCount(double listCount) {
		this.listCount = listCount;
	}
	public double getPvhCount() {
		return pvhCount;
	}
	public void setPvhCount(double pvhCount) {
		this.pvhCount = pvhCount;
	}
	public DeliveryDTO() {
		
	}
	public DeliveryDTO(SDelivery delivery) {
		
		this.userId=delivery.getUserId();
		if(delivery.getRegUserId()!=null)
			this.regUserId=Long.valueOf(delivery.getRegUserId());
		this.isLoan=delivery.getIsLoan();
		this.deliveryId=delivery.getId();
		this.loan=delivery.getLoan();
		this.totalProductPrice=delivery.getTotalPrice();
		this.totalCash=delivery.getTotalCash();
		this.orderNumber=delivery.getOrderNumber();
		this.listStatus=delivery.getListStatus();
		this.pvhStatus=delivery.getPvhStatus();
		this.takenCostByCard=delivery.getTakenCostByCard();
		this.takenCostByCash=delivery.getTakenCostByCash();
		if(delivery.getvProducts().size()>0) {
			this.deliveryProducts=new ArrayList();
			for(DeliveryProductRel vproduct : delivery.getvProducts()) {
				if(vproduct.getDeliveryProduct()!=null) {
					DeliveryProductDTO product =  new DeliveryProductDTO(vproduct);
					this.deliveryProducts.add(product);
				}
				
			}
		}
		else {
			this.deliveryProducts=new ArrayList();
		}
	}
	
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public List<DeliveryProductDTO> getDeliveryProducts() {
		return deliveryProducts;
	}

	public void setDeliveryProducts(List<DeliveryProductDTO> deliveryProducts) {
		this.deliveryProducts = deliveryProducts;
	}

	public double getTotalProductPrice() {
		return totalProductPrice;
	}

	public void setTotalProductPrice(double totalProductPrice) {
		this.totalProductPrice = totalProductPrice;
	}
	public int getIsLoan() {
		return isLoan;
	}
	public void setIsLoan(int isLoan) {
		this.isLoan = isLoan;
	}
	public double getLoan() {
		return loan;
	}
	public void setLoan(double loan) {
		this.loan = loan;
	}
	public long getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(long deliveryId) {
		this.deliveryId = deliveryId;
	}
	public double getTotalCash() {
		return totalCash;
	}
	public void setTotalCash(double totalCash) {
		this.totalCash = totalCash;
	}
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	public String getUserInfo() {
		return userInfo;
	}
	public int getDelStatus() {
		return delStatus;
	}
	public void setDelStatus(int delStatus) {
		this.delStatus = delStatus;
	}
	public String getWaitingReason() {
		return waitingReason;
	}
	public void setWaitingReason(String waitingReason) {
		this.waitingReason = waitingReason;
	}
	public int getListStatus() {
		return listStatus;
	}
	public void setListStatus(int listStatus) {
		this.listStatus = listStatus;
	}
	public int getPvhStatus() {
		return pvhStatus;
	}
	public void setPvhStatus(int pvhStatus) {
		this.pvhStatus = pvhStatus;
	}
	public int getIsWaiting() {
		return isWaiting;
	}
	public void setIsWaiting(int isWaiting) {
		this.isWaiting = isWaiting;
	}
	public double getTakenCostByCard() {
		return takenCostByCard;
	}
	public void setTakenCostByCard(double takenCostByCard) {
		this.takenCostByCard = takenCostByCard;
	}
	public double getTakenCostByCash() {
		return takenCostByCash;
	}
	public void setTakenCostByCash(double takenCostByCash) {
		this.takenCostByCash = takenCostByCash;
	}
	public long getRegUserId() {
		return regUserId;
	}
	public void setRegUserId(long regUserId) {
		this.regUserId = regUserId;
	}
	public double getDeliveryLoan() {
		return deliveryLoan;
	}
	public void setDeliveryLoan(double deliveryLoan) {
		this.deliveryLoan = deliveryLoan;
	}
	public String getRegUserInfo() {
		return regUserInfo;
	}
	public void setRegUserInfo(String regUserInfo) {
		this.regUserInfo = regUserInfo;
	}
	
}
