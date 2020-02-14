package com.banqtech.dto.bay;

import java.io.Serializable;

public class ListWorkPriceRef implements Serializable{
	
	private long id ;
	private long catId ;
	private double workPrice ;
	private double workerPrice ;
	
	private String workName;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getCatId() {
		return catId;
	}

	public void setCatId(long catId) {
		this.catId = catId;
	}

	public double getWorkPrice() {
		return workPrice;
	}

	public void setWorkPrice(double workPrice) {
		this.workPrice = workPrice;
	}

	public double getWorkerPrice() {
		return workerPrice;
	}

	public void setWorkerPrice(double workerPrice) {
		this.workerPrice = workerPrice;
	}

	public String getWorkName() {
		return workName;
	}

	public void setWorkName(String workName) {
		this.workName = workName;
	}
	
}
