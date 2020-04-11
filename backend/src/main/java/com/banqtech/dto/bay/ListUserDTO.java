package com.banqtech.dto.bay;

import java.util.List;

public class ListUserDTO {
	//del_deliveryproduct_rel id
	private long relId ;
	//deliveryproductrelwork work_id
	private long workId ;
	//deliveryproductreldetail detail_id
	private long detailId;
	//list zusegch hoyoriin holbogson objectiin id
	private long listUserRelId;
	//nemelt ajil zusegch hoyoriin holbogson objectiin id
	private long workUserRelId ;
	//pvh naagch hoyoriin holbogson objectiin id
	private long pvhUserRelId;
	
	private String relUserInfo;
	private long userId;
	private int doneCount ;
	private long confirmId ;
	private int isActive ;
	private int confirmedDoneCount;
	private double calculatedSalary;
	private int isCalculationConfirmed;
	private double unitCalculationCost;

	List<AnyWorkConfirmDTO> anyWorkConfirms;
	public ListUserDTO() {}
	public ListUserDTO(long relId, 
				String relUserInfo,long confirmId,long userId) {
		
		this.relId = relId;
		this.relUserInfo = relUserInfo;
		this.confirmId=confirmId;
		this.userId=userId;
	}
	public long getRelId() {
		return relId;
	}
	public void setRelId(long relId) {
		this.relId = relId;
	}
	public String getRelUserInfo() {
		return relUserInfo;
	}
	public void setRelUserInfo(String relUserInfo) {
		this.relUserInfo = relUserInfo;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public long getConfirmId() {
		return confirmId;
	}
	public void setConfirmId(long confirmId) {
		this.confirmId = confirmId;
	}
	public int getDoneCount() {
		return doneCount;
	}
	public void setDoneCount(int doneCount) {
		this.doneCount = doneCount;
	}
	public int getIsActive() {
		return isActive;
	}
	public void setIsActive(int isActive) {
		this.isActive = isActive;
	}
	public int getConfirmedDoneCount() {
		return confirmedDoneCount;
	}
	public void setConfirmedDoneCount(int confirmedDoneCount) {
		this.confirmedDoneCount = confirmedDoneCount;
	}
	public List<AnyWorkConfirmDTO> getAnyWorkConfirms() {
		return anyWorkConfirms;
	}
	public void setAnyWorkConfirms(List<AnyWorkConfirmDTO> anyWorkConfirms) {
		this.anyWorkConfirms = anyWorkConfirms;
	}
	public double getCalculatedSalary() {
		return calculatedSalary;
	}
	public void setCalculatedSalary(double calculatedSalary) {
		this.calculatedSalary = calculatedSalary;
	}
	public int getIsCalculationConfirmed() {
		return isCalculationConfirmed;
	}
	public void setIsCalculationConfirmed(int isCalculationConfirmed) {
		this.isCalculationConfirmed = isCalculationConfirmed;
	}
	public double getUnitCalculationCost() {
		return unitCalculationCost;
	}
	public void setUnitCalculationCost(double unitCalculationCost) {
		this.unitCalculationCost = unitCalculationCost;
	}
	
	public long getWorkUserRelId() {
		return workUserRelId;
	}
	public void setWorkUserRelId(long workUserRelId) {
		this.workUserRelId = workUserRelId;
	}
	public long getPvhUserRelId() {
		return pvhUserRelId;
	}
	public void setPvhUserRelId(long pvhUserRelId) {
		this.pvhUserRelId = pvhUserRelId;
	}
	public long getListUserRelId() {
		return listUserRelId;
	}
	public void setListUserRelId(long listUserRelId) {
		this.listUserRelId = listUserRelId;
	}
	public long getWorkId() {
		return workId;
	}
	public void setWorkId(long workId) {
		this.workId = workId;
	}
	public long getDetailId() {
		return detailId;
	}
	public void setDetailId(long detailId) {
		this.detailId = detailId;
	}
	
	
}
