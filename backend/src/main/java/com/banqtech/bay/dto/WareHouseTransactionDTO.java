package com.banqtech.bay.dto;

import java.io.Serializable;
import java.util.List;

public class WareHouseTransactionDTO implements Serializable{
	private List items ;
	private double sumOfPrice ;
	private long recordCount;
	private long sumOfProductCount;
	public WareHouseTransactionDTO(List items, 
			double sumOfPrice,long recordCount,long sumOfProductCount) {
		super();
		this.items = items;
		this.sumOfPrice = sumOfPrice;
		this.recordCount=recordCount;
		this.sumOfProductCount=sumOfProductCount;
	}

}
