package com.banqtech.core.dto;
import java.io.Serializable;
public class UserDeliveryStatistic implements Serializable{
	private long totalDeliveryCount ; 
	private long totalDeclinedCount;
	private long totalDoneCount;
	private long totalActiveCount;
	
	
	public UserDeliveryStatistic(
			long totalDeliveryCount,
			long totalDeclinedCount,
			long totalDoneCount,
			long totalActiveCount) {
		super();
		this.totalDeliveryCount = totalDeliveryCount;
		this.totalDeclinedCount = totalDeclinedCount;
		this.totalDoneCount = totalDoneCount;
		this.totalActiveCount = totalActiveCount;
	}
	
}
