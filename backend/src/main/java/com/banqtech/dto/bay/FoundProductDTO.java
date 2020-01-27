package com.banqtech.dto.bay;

import java.io.Serializable;

public class FoundProductDTO implements Serializable{
	private long id ;
	private double productPrice;
	private double productOutPrice ;
	
	
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	public double getProductOutPrice() {
		return productOutPrice;
	}
	public void setProductOutPrice(double productOutPrice) {
		this.productOutPrice = productOutPrice;
	}
	
	
}
