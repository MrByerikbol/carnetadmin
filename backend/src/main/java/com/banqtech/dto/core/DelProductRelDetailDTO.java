package com.banqtech.dto.core;

import java.io.Serializable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.banqtech.model.bay.DelProductDetail;

public class DelProductRelDetailDTO implements Serializable{
	long detailId ;
	
	double productPrice;
	int productCount;
	double totalPrice;
	long relId;
	long productId;
	String productName;
	long wareHouseId;
	private static Logger logger = LogManager.getLogger(DelProductRelDetailDTO.class);
	//listiin naaltiin undsen baiguulagch
	public DelProductRelDetailDTO() {}
	
	public DelProductRelDetailDTO(DelProductDetail detail) {
		try {
			this.detailId=detail.getId();
			this.productPrice=detail.getProductPrice();
			this.productCount=detail.getProductCount();
			this.totalPrice=detail.getTotalPrice();
			this.relId = Long.parseLong(detail.getRelId());
			this.productName=detail.getProduct().getProductName();
			this.productId=detail.getProduct().getId();
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			logger.error("tuhain listiin baazad bui naaltaar naaltiin dto uusgeh hesegt aldaa garlaa "+e.getMessage());
		}
	}

	public long getDetailId() {
		return detailId;
	}

	public void setDetailId(long detailId) {
		this.detailId = detailId;
	}

	public double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}

	public int getProductCount() {
		return productCount;
	}

	public void setProductCount(int productCount) {
		this.productCount = productCount;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public long getRelId() {
		return relId;
	}

	public void setRelId(long relId) {
		this.relId = relId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public long getProductId() {
		return productId;
	}

	public void setProductId(long productId) {
		this.productId = productId;
	}

	public long getWareHouseId() {
		return wareHouseId;
	}

	public void setWareHouseId(long wareHouseId) {
		this.wareHouseId = wareHouseId;
	}
	
	
}
