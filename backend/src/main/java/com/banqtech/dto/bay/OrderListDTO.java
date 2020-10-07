package com.banqtech.dto.bay;

import java.io.Serializable;
import java.util.Map;

import com.banqtech.dto.core.GridDataDTO;

public class OrderListDTO implements Serializable{
	double sumOfOrderPrice = 0;
	int sumOfOrderPvh =0;
	int sumOfOrderList = 0;
	
	GridDataDTO gridData ;
	Map<String,Object> clientLoanInformation;
	
	public OrderListDTO() {}
	public OrderListDTO(double sumOfOrderPrice, int sumOfOrderPvh, int sumOfOrderList, GridDataDTO gridData) {
		this.sumOfOrderPrice = sumOfOrderPrice;
		this.sumOfOrderPvh = sumOfOrderPvh;
		this.sumOfOrderList = sumOfOrderList;
		this.gridData = gridData;
	}

	public double getSumOfOrderPrice() {
		return sumOfOrderPrice;
	}

	public void setSumOfOrderPrice(double sumOfOrderPrice) {
		this.sumOfOrderPrice = sumOfOrderPrice;
	}

	public int getSumOfOrderPvh() {
		return sumOfOrderPvh;
	}

	public void setSumOfOrderPvh(int sumOfOrderPvh) {
		this.sumOfOrderPvh = sumOfOrderPvh;
	}

	public int getSumOfOrderList() {
		return sumOfOrderList;
	}

	public void setSumOfOrderList(int sumOfOrderList) {
		this.sumOfOrderList = sumOfOrderList;
	}

	public GridDataDTO getGridData() {
		return gridData;
	}

	public void setGridData(GridDataDTO gridData) {
		this.gridData = gridData;
	}
	public Map<String, Object> getClientLoanInformation() {
		return clientLoanInformation;
	}
	public void setClientLoanInformation(Map<String, Object> clientLoanInformation) {
		this.clientLoanInformation = clientLoanInformation;
	}
	

}
