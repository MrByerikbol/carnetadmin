package com.banqtech.dto.bay;

import java.util.List;

public class AnyWorkConfirmDTO {
	public AnyWorkConfirmDTO() {}
	private long anyId ;
	private String createdDate ;
	private int confirmedCount ;
	
	private String calcDate;
	private String calcBeginDate;
	private String calcEndDate;
	private int isCalculationConfirmed;
	private double unitCalculationCost;
	
	public String getCalcBeginDate() {
		return calcBeginDate;
	}

	public void setCalcBeginDate(String calcBeginDate) {
		this.calcBeginDate = calcBeginDate;
	}

	public String getCalcEndDate() {
		return calcEndDate;
	}

	public void setCalcEndDate(String calcEndDate) {
		this.calcEndDate = calcEndDate;
	}
	
	
	private List<AnyWorkPeriodDTO> workPeriods ;

	public long getAnyId() {
		return anyId;
	}

	public void setAnyId(long anyId) {
		this.anyId = anyId;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	

	public int getConfirmedCount() {
		return confirmedCount;
	}

	public void setConfirmedCount(int confirmedCount) {
		this.confirmedCount = confirmedCount;
	}

	public List<AnyWorkPeriodDTO> getWorkPeriods() {
		return workPeriods;
	}

	public void setWorkPeriods(List<AnyWorkPeriodDTO> workPeriods) {
		this.workPeriods = workPeriods;
	}
	public String getCalcDate() {
		return calcDate;
	}

	public void setCalcDate(String calcDate) {
		this.calcDate = calcDate;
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
	
	
	
}
