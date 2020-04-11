package com.banqtech.dto.bay;

import java.io.Serializable;

public class SalaryCalculationDetailDTO implements Serializable{
	//for the form post
	private long itemId;
	private int salaryType;
	
	
	//for the calculation
	private double unitCalculationCost ;
	private double userWorkRelId;
	private int memberCount ;
	private double assignedUnitCalculationCost;
	private double assginedSalary;
	
	
	public long getItemId() {
		return itemId;
	}
	public void setItemId(long itemId) {
		this.itemId = itemId;
	}
	public int getSalaryType() {
		return salaryType;
	}
	public void setSalaryType(int salaryType) {
		this.salaryType = salaryType;
	}
	
	
	
	//for the calculation
	public double getUnitCalculationCost() {
		return unitCalculationCost;
	}
	public void setUnitCalculationCost(double unitCalculationCost) {
		this.unitCalculationCost = unitCalculationCost;
	}
	public double getUserWorkRelId() {
		return userWorkRelId;
	}
	public void setUserWorkRelId(double userWorkRelId) {
		this.userWorkRelId = userWorkRelId;
	}
	public int getMemberCount() {
		return memberCount;
	}
	public void setMemberCount(int memberCount) {
		this.memberCount = memberCount;
	}
	public double getAssignedUnitCalculationCost() {
		return assignedUnitCalculationCost;
	}
	public void setAssignedUnitCalculationCost(double assignedUnitCalculationCost) {
		this.assignedUnitCalculationCost = assignedUnitCalculationCost;
	}
	public double getAssginedSalary() {
		return assginedSalary;
	}
	public void setAssginedSalary(double assginedSalary) {
		this.assginedSalary = assginedSalary;
	}
}
