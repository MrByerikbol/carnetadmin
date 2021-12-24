package com.banqtech.dto.bay;

import java.io.Serializable;

import com.banqtech.dto.core.GridDataDTO;

public class PvhKusokListDTO implements Serializable{
	
	private GridDataDTO gridData;
	private double pvhKusokTotalPrice;
	
	public PvhKusokListDTO() {}
	
	public PvhKusokListDTO(GridDataDTO gridData,double pvhKusokTotalPrice) {
		this.pvhKusokTotalPrice = pvhKusokTotalPrice;
		this.gridData = gridData;
		
	}

	public double getPvhKusokTotalPrice() {
		return pvhKusokTotalPrice;
	}
	public void setPvhKusokTotalPrice(double pvhKusokTotalPrice) {
		this.pvhKusokTotalPrice = pvhKusokTotalPrice;
	}
	public GridDataDTO getGridData() {
		return gridData;
	}
	public void setGridData(GridDataDTO gridData) {
		this.gridData = gridData;
	}

}
