package com.banqtech.dto.bay;

public class AnyWorkPeriodDTO {
	public AnyWorkPeriodDTO() {}
	private long anyWorkPeriodId;
	private ListUserDTO periodUser;
	private long userId ;
	
	public long getAnyWorkPeriodId() {
		return anyWorkPeriodId;
	}
	public void setAnyWorkPeriodId(long anyWorkPeriodId) {
		this.anyWorkPeriodId = anyWorkPeriodId;
	}
	public ListUserDTO getPeriodUser() {
		return periodUser;
	}
	public void setPeriodUser(ListUserDTO periodUser) {
		this.periodUser = periodUser;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	
}
