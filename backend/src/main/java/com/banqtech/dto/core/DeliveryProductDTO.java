package com.banqtech.dto.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.ListWorkDTO;
import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.core.DeliveryProduct;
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
	List<ListWorkDTO> listWorks;
	long wareHouseId ;
	long catId;
	long colorId;
	long measureId;
	
	String measureName ;
	String colorName ;
	String catName ;
	String wareHouseName ;
	int isDone ;
	boolean hasRelDetail;
	int doneCount;
	int leftCount;
	
	//ene ajliig avsan humuus
	List<ListUserDTO> listUsers;
	//nevtersen hereglegchiin batlah shaardlagatai humuus
	List<ListUserDTO> myConfirmations;
	//nevtersen hereglegchiin uildeliig batlah yostoi humuus
	List<ListUserDTO> myJudges;
	
	int myUnconfirmedCount ;
	
	
	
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
			this.wareHouseId=pRel.getWareHouseId()!=null ? Long.valueOf(pRel.getWareHouseId()) : 0;
			if(deliveryPid!=null && !deliveryPid.trim().isEmpty()) {
				this.deliveryProductId=Long.parseLong(deliveryPid);
			}
			DeliveryProduct delProduct = pRel.getDeliveryProduct();
			if(delProduct!=null) {
				this.catId =delProduct.getCatId()!=null ? Long.valueOf(delProduct.getCatId()) : 0;
				this.colorId =delProduct.getColorId()!=null ? Long.valueOf(delProduct.getColorId()) : 0;
				this.measureId =delProduct.getMeasureId()!=null ? Long.valueOf(delProduct.getMeasureId()) : 0;
			}
				
			if(dId!=null && !dId.trim().isEmpty())
				this.deliveryId=Long.parseLong(dId);
			this.productPrice=pRel.getProductPrice();
			this.productCount=pRel.getProductCount();
			this.totalPrice=pRel.getTotalPrice();
			this.relId=pRel.getId();
			this.isDone=pRel.getIsDone();
			this.doneCount=pRel.getDoneCount();
			if(pRel.getListWorks().size()>0) {
				this.listWorks=new ArrayList();
				pRel.getListWorks().parallelStream().forEach(listWork->{
					this.listWorks.add(new ListWorkDTO(listWork));
				});
			}
			else {
				this.listWorks=new ArrayList();
			}
			if(pRel.getDetails().size()>0) {
				this.hasRelDetail=true;
				this.relDetails=new ArrayList<>();
				for (DelProductDetail productDetail : pRel.getDetails()) {
					DelProductRelDetailDTO relDetailDTO = new DelProductRelDetailDTO(productDetail);
					this.relDetails.add(relDetailDTO);
				}
			}
			else {
				this.hasRelDetail=false;
				this.relDetails=new ArrayList();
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
	
	
	public List<ListWorkDTO> getListWorks() {
		return listWorks;
	}
	public void setListWorks(List<ListWorkDTO> listWorks) {
		this.listWorks = listWorks;
	}
	public long getCatId() {
		return catId;
	}
	public void setCatId(long catId) {
		this.catId = catId;
	}
	public long getColorId() {
		return colorId;
	}
	public void setColorId(long colorId) {
		this.colorId = colorId;
	}
	public long getMeasureId() {
		return measureId;
	}
	public void setMeasureId(long measureId) {
		this.measureId = measureId;
	}
	public boolean isHasRelDetail() {
		return hasRelDetail;
	}
	public void setHasRelDetail(boolean hasRelDetail) {
		this.hasRelDetail = hasRelDetail;
	}
	public int getDoneCount() {
		return doneCount;
	}
	public void setDoneCount(int doneCount) {
		this.doneCount = doneCount;
	}
	public List<ListUserDTO> getListUsers() {
		return listUsers;
	}
	public void setListUsers(List<ListUserDTO> listUsers) {
		this.listUsers = listUsers;
	}
	public List<ListUserDTO> getMyConfirmations() {
		return myConfirmations;
	}
	public void setMyConfirmations(List<ListUserDTO> myConfirmations) {
		this.myConfirmations = myConfirmations;
	}
	public List<ListUserDTO> getMyJudges() {
		return myJudges;
	}
	public void setMyJudges(List<ListUserDTO> myJudges) {
		this.myJudges = myJudges;
	}
	
	public int getMyUnconfirmedCount() {
		return myUnconfirmedCount;
	}
	public void setMyUnconfirmedCount(int myUnconfirmedCount) {
		this.myUnconfirmedCount = myUnconfirmedCount;
	}
	public int getLeftCount() {
		return leftCount;
	}
	public void setLeftCount(int leftCount) {
		this.leftCount = leftCount;
	}
	
	
}
