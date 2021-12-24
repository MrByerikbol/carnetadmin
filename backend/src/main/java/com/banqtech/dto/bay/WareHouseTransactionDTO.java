package com.banqtech.dto.bay;

import java.io.Serializable;
import java.util.List;

import com.banqtech.dto.core.GridDataDTO;

public class WareHouseTransactionDTO implements Serializable{
	private List items ;
	private double sumOfPrice ;
	private long recordCount;
	private long sumOfProductCount;
	
	private GridDataDTO dataList;
	
	public WareHouseTransactionDTO(List items, 
			double sumOfPrice,long recordCount,long sumOfProductCount) {
		super();
		this.items = items;
		this.sumOfPrice = sumOfPrice;
		this.recordCount=recordCount;
		this.sumOfProductCount=sumOfProductCount;
	}

	public GridDataDTO getDataList() {
		return dataList;
	}

	public void setDataList(GridDataDTO dataList) {
		this.dataList = dataList;
	}
	

}
