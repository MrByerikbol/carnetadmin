package com.banqtech.dto.bay;

import java.io.Serializable;

public class WorkPriceRef implements Serializable {
	private long id ;
	private double workPrice ;
	private double workerPrice;
	private String workName ;
	private int workTypeId ;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public double getWorkPrice() {
		return workPrice;
	}
	public void setWorkPrice(double workPrice) {
		this.workPrice = workPrice;
	}
	public String getWorkName() {
		return workName;
	}
	public void setWorkName(String workName) {
		this.workName = workName;
	}
	public int getWorkTypeId() {
		return workTypeId;
	}
	public void setWorkTypeId(int workTypeId) {
		this.workTypeId = workTypeId;
	}
	public double getWorkerPrice() {
		return workerPrice;
	}
	public void setWorkerPrice(double workerPrice) {
		this.workerPrice = workerPrice;
	}
}
