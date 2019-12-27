package com.banqtech.dto.core;

import java.io.Serializable;
import java.util.List;

public class ReportDTO implements Serializable{
	private long declinedCount;
	private long sucCount;
	private List items;
	private long recordCount;
	private double totalCost;
	
	
	
	
	public long getDeclinedCount() {
		return declinedCount;
	}
	public void setDeclinedCount(long declinedCount) {
		this.declinedCount = declinedCount;
	}
	public long getSucCount() {
		return sucCount;
	}
	public void setSucCount(long sucCount) {
		this.sucCount = sucCount;
	}
	public List getItems() {
		return items;
	}
	public void setItems(List items) {
		this.items = items;
	}
	public long getRecordCount() {
		return recordCount;
	}
	public void setRecordCount(long recordCount) {
		this.recordCount = recordCount;
	}
	public double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}

	

}
