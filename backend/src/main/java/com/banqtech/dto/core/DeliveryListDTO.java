package com.banqtech.dto.core;

import java.io.Serializable;
import java.util.List;

import com.banqtech.model.core.DeliveryCalculation;

public class DeliveryListDTO implements Serializable{
	List<DeliveryDTO> deliveryies;
	double totalPrice;
	int totalRows;
	long totalSuccess;
	long totalDecline;
	double totalDeliveryCost ;
	//for calculation 
	DeliveryCalculation deliveryCalculation;
	public DeliveryListDTO(){
		
	}
	public DeliveryListDTO(List<DeliveryDTO> deliveryies, 
			double totalPrice,int totalRows,double totalDeliveryCost) {
		super();
		this.deliveryies = deliveryies;
		this.totalPrice = totalPrice;
		this.totalRows=totalRows;
		this.totalDeliveryCost=totalDeliveryCost;
		
	}
	public List<DeliveryDTO> getDeliveryies() {
		return deliveryies;
	}
	public void setDeliveryies(List<DeliveryDTO> deliveryies) {
		this.deliveryies = deliveryies;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public int getTotalRows() {
		return totalRows;
	}
	public void setTotalRows(int totalRows) {
		this.totalRows = totalRows;
	}
	public DeliveryCalculation getDeliveryCalculation() {
		return deliveryCalculation;
	}
	public void setDeliveryCalculation(DeliveryCalculation deliveryCalculation) {
		this.deliveryCalculation = deliveryCalculation;
	}
	public long getTotalSuccess() {
		return totalSuccess;
	}
	public void setTotalSuccess(long totalSuccess) {
		this.totalSuccess = totalSuccess;
	}
	public long getTotalDecline() {
		return totalDecline;
	}
	public void setTotalDecline(long totalDecline) {
		this.totalDecline = totalDecline;
	}
	public double getTotalDeliveryCost() {
		return totalDeliveryCost;
	}
	public void setTotalDeliveryCost(double totalDeliveryCost) {
		this.totalDeliveryCost = totalDeliveryCost;
	}
	
	
	
	
}
