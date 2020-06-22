package com.banqtech.dto.core;

import java.io.Serializable;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.banqtech.dto.bay.ListUserDTO;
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
	int isDirect ;
	long workPriceId ;
	String colorName ;
	String measureName ;
	String catName ;
	String wareHouseName ;
	int isDone ;
	double workPrice ;
	
	long catId ;
	long colorId ;
	long measureId ;
	int doneCount;
	long pvhKusokId;
	int doingCount ;
	String workName ;
	
	//ene ajliig avsan humuus
	List<ListUserDTO> listUsers;
	//nevtersen hereglegchiin batlah shaardlagatai humuus
	List<ListUserDTO> myConfirmations;
	//nevtersen hereglegchiin uildeliig batlah yostoi humuus
	List<ListUserDTO> myJudges;
	private int myUnconfirmedCount ;
	
	private static Logger logger = LogManager.getLogger(DelProductRelDetailDTO.class);
	//listiin naaltiin undsen baiguulagch
	public DelProductRelDetailDTO() {}
	
	public DelProductRelDetailDTO(DelProductDetail detail) {
		try {
			this.detailId=detail.getId();
			this.productPrice=detail.getProductPrice();
			this.productCount=detail.getProductCount();
			this.totalPrice=detail.getTotalPrice()+detail.getWorkPrice();
			this.isDone=detail.getIsDone();
			this.doneCount=detail.getDoneCount();
			
			if(detail.getRelId()!=null && !detail.getRelId().isEmpty()) {
				this.relId = Long.parseLong(detail.getRelId());
			}
			else {
				this.relId=0;
			}
			this.productName=detail.getProduct().getProductName();
			this.productId=detail.getProduct().getId();
			
			if(detail.getWareHouseId()!=null)
				this.wareHouseId=Long.valueOf(detail.getWareHouseId());
			this.catId=Long.valueOf(detail.getProduct().getCatId());
			this.colorId=Long.valueOf(detail.getProduct().getColorId());
			this.measureId = Long.valueOf(detail.getProduct().getMeasureId());
			if(detail.getWorkPriceId()!=null) {
				this.workPriceId=Long.valueOf(detail.getWorkPriceId());
			}
			
			
			if(detail.getPvhKusokId()!=null) {
				this.pvhKusokId=Long.valueOf(detail.getPvhKusokId());
			}
			else {
				this.pvhKusokId=0;
			}
			this.isDirect=detail.getIsDirect();
			//negjiin ajil heregtei ene uyed DTO butsaah uyed shde 
			this.workPrice=detail.getWorkPrice() / detail.getProductCount();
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

	public int getIsDirect() {
		return isDirect;
	}

	public void setIsDirect(int isDirect) {
		this.isDirect = isDirect;
	}

	public long getWorkPriceId() {
		return workPriceId;
	}

	public void setWorkPriceId(long workPriceId) {
		this.workPriceId = workPriceId;
	}

	public String getColorName() {
		return colorName;
	}

	public void setColorName(String colorName) {
		this.colorName = colorName;
	}

	public String getMeasureName() {
		return measureName;
	}

	public void setMeasureName(String measureName) {
		this.measureName = measureName;
	}

	public String getCatName() {
		return catName;
	}

	public void setCatName(String catName) {
		this.catName = catName;
	}

	public static Logger getLogger() {
		return logger;
	}

	public static void setLogger(Logger logger) {
		DelProductRelDetailDTO.logger = logger;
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

	public double getWorkPrice() {
		return workPrice;
	}

	public void setWorkPrice(double workPrice) {
		this.workPrice = workPrice;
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

	public long getPvhKusokId() {
		return pvhKusokId;
	}

	public void setPvhKusokId(long pvhKusokId) {
		this.pvhKusokId = pvhKusokId;
	}

	public int getDoneCount() {
		return doneCount;
	}

	public void setDoneCount(int doneCount) {
		this.doneCount = doneCount;
	}

	public int getDoingCount() {
		return doingCount;
	}

	public void setDoingCount(int doingCount) {
		this.doingCount = doingCount;
	}

	public String getWorkName() {
		return workName;
	}

	public void setWorkName(String workName) {
		this.workName = workName;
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
	
	
	
}
