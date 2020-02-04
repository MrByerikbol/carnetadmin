package com.banqtech.dto.core;

import java.io.Serializable;
import java.util.List;

import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.core.DeliveryProductRel;

public class DeliveryProductDTO implements Serializable {
	
	long deliveryProductId;
	long deliveryId;
	double productPrice;
	int productCount;
	double totalPrice;
	long relId;
	String productName;
	List<DelProductRelDetailDTO> relDetails;
	long wareHouseId ;
	String measureName ;
	String colorName ;
	String catName ;
	String wareHouseName ;
	int isDone ;
	public String getMeasureName() {
		return measureName;
	}
	public void setMeasureName(String measureName) {
		this.measureName = measureName;
	}
	public String getColorName() {
		return colorName;
	}
	public void setColorName(String colorName) {
		this.colorName = colorName;
	}
	public DeliveryProductDTO() {
		
	}
	public DeliveryProductDTO(String productName,
			double productPrice,int productCount,double totalPrice) {
		this.productName=productName;
		this.productPrice=productPrice;
		this.productCount=productCount;
		this.totalPrice=totalPrice;
		
	}
	public DeliveryProductDTO(long deliveryProductId, long deliveryId, double productPrice, int productCount,
			double totalPrice,long relId) {
		super();
		this.deliveryProductId = deliveryProductId;
		this.deliveryId = deliveryId;
		this.productPrice = productPrice;
		this.productCount = productCount;
		this.totalPrice = totalPrice;
		this.relId=relId;
	}
	
	public long getDeliveryProductId() {
		return deliveryProductId;
	}
	public void setDeliveryProductId(long deliveryProductId) {
		this.deliveryProductId = deliveryProductId;
	}
	public long getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(long deliveryId) {
		this.deliveryId = deliveryId;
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
	
	public List<DelProductRelDetailDTO> getRelDetails() {
		return relDetails;
	}
	public void setRelDetails(List<DelProductRelDetailDTO> relDetails) {
		this.relDetails = relDetails;
	}
	public DeliveryProductDTO (DeliveryProductRel pRel) {
		try {
			String deliveryPid = pRel.getDeliveryProductId();
			String dId = pRel.getDeliveryId();
			if(deliveryPid!=null && !deliveryPid.trim().isEmpty())
				this.deliveryProductId=Long.parseLong(deliveryPid);
			if(dId!=null && !dId.trim().isEmpty())
				this.deliveryId=Long.parseLong(dId);
			this.productPrice=pRel.getProductPrice();
			this.productCount=pRel.getProductCount();
			this.totalPrice=pRel.getTotalPrice();
			this.relId=pRel.getId();
			for (DelProductDetail productDetail : pRel.getDetails()) {
				DelProductRelDetailDTO relDetailDTO = new DelProductRelDetailDTO(productDetail);
				this.relDetails.add(relDetailDTO);
			}
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public long getWareHouseId() {
		return wareHouseId;
	}
	public void setWareHouseId(long wareHouseId) {
		this.wareHouseId = wareHouseId;
	}
	public String getCatName() {
		return catName;
	}
	public void setCatName(String catName) {
		this.catName = catName;
	}
	public String getWareHouseName() {
		return wareHouseName;
	}
	public void setWareHouseName(String wareHouseName) {
		this.wareHouseName = wareHouseName;
	}
	public int getIsDone() {
		return isDone;
	}
	public void setIsDone(int isDone) {
		this.isDone = isDone;
	}
	
	
	
}
