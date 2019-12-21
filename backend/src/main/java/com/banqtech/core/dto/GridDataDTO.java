package com.banqtech.core.dto;

import java.util.List;

public class GridDataDTO {
	List items ;
	long recordCount ;
	
	public GridDataDTO(List items, long recordCount) {
		super();
		this.items = items;
		this.recordCount = recordCount;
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
	
	
}
