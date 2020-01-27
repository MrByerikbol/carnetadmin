package com.banqtech.model.bay;

import java.io.Serializable;

public class ProductRef implements Serializable{
	private long refId ;
	private String refName ;
	public long getRefId() {
		return refId;
	}
	public void setRefId(long refId) {
		this.refId = refId;
	}
	public String getRefName() {
		return refName;
	}
	public void setRefName(String refName) {
		this.refName = refName;
	}
	
	
	
}
