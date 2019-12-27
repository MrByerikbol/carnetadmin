package com.banqtech.dto.core;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.banqtech.model.core.DeliveryProductRel;
import com.banqtech.model.core.SDelivery;
public class DeliveryDTO implements Serializable{
	long userId ;
	int isLoan ;
	double loan;
	long deliveryId;
	List<DeliveryProductDTO> deliveryProducts;
	double totalProductPrice;
	double totalCash;
	
	public DeliveryDTO() {
		
	}
	public DeliveryDTO(SDelivery delivery) {
		String userId = delivery.getUserId();
		if(userId!=null && !userId.trim().isEmpty())
			this.userId=Long.parseLong(userId);
		this.isLoan=delivery.getIsLoan();
		this.deliveryId=delivery.getId();
		this.loan=delivery.getLoan();
		this.totalProductPrice=delivery.getTotalPrice();
		this.totalCash=delivery.getTotalCash();
		if(delivery.getvProducts().size()>0) {
			deliveryProducts=new ArrayList();
			for(DeliveryProductRel vproduct : delivery.getvProducts()) {
				if(vproduct.getDeliveryProduct()!=null) {
					DeliveryProductDTO product =  new DeliveryProductDTO(vproduct);
					deliveryProducts.add(product);
				}
				
			}
		}
	}
	
	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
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
}
