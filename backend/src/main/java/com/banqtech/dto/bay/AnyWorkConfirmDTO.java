package com.banqtech.dto.bay;

import java.util.List;

public class AnyWorkConfirmDTO {
	public AnyWorkConfirmDTO() {}
	private long anyId ;
	private String createdDate ;
	private int confirmedCount ;
	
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
	
	
}
