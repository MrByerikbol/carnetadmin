package com.banqtech.model.bay;

import java.io.Serializable;

public class ProductRef implements Serializable{
	private long refId ;
	private String refName ;
	private long catId ;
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
	public long getCatId() {
		return catId;
	}
	public void setCatId(long catId) {
		this.catId = catId;
	}	
}
