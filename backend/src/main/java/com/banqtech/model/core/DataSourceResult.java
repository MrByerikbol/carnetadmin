package com.banqtech.model.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DataSourceResult implements Serializable{
	private long total;
	
	private List<Object> data = new ArrayList<>();
	
	public long getTotal() { return this.total; }
	
	public void setTotal(long total) {
	  this.total = total;
	}
	public List<Object> getData() {
	  return this.data;
	}
	public void setData(List<Object> data) {
	  this.data = data;
	}
}