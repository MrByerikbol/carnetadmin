package com.banqtech.dto.bay;

import java.io.Serializable;
import java.util.List;

public class UserSalaryDTO implements Serializable{
	private String calcBeginDate;
	private String calcEndDate;
	private long calcId;
	private long userId;
	private String createdDate;
	private String modiDate;
	
	private double bonusSalary;
	private String bonusDescription;
	private double taxSalary;
	private String taxDescription;
	private double byCard;
	private double byCash;
	private double listSalarySum ;
	private double workSalarySum ;
	private double pvhSalarySum ;
	private double currentAssignedSalary;
	private double currentBalance;
	
	
	private long calcultedSalary;
	private int isCalculationConfirmed;
	
	List<SalaryCalculationDetailDTO> salaryDetails;
	
	public long getCalcId() {
		return calcId;
	}
	public void setCalcId(long calcId) {
		this.calcId = calcId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getModiDate() {
		return modiDate;
	}
	public void setModiDate(String modiDate) {
		this.modiDate = modiDate;
	}
	public double getBonusSalary() {
		return bonusSalary;
	}
	public void setBonusSalary(double bonusSalary) {
		this.bonusSalary = bonusSalary;
	}
	public String getBonusDescription() {
		return bonusDescription;
	}
	public void setBonusDescription(String bonusDescription) {
		this.bonusDescription = bonusDescription;
	}
	public double getTaxSalary() {
		return taxSalary;
	}
	public void setTaxSalary(double taxSalary) {
		this.taxSalary = taxSalary;
	}
	public String getTaxDescription() {
		return taxDescription;
	}
	public void setTaxDescription(String taxDescription) {
		this.taxDescription = taxDescription;
	}
	public double getByCard() {
		return byCard;
	}
	public void setByCard(double byCard) {
		this.byCard = byCard;
	}
	public double getByCash() {
		return byCash;
	}
	public void setByCash(double byCash) {
		this.byCash = byCash;
	}
	public long getCalcultedSalary() {
		return calcultedSalary;
	}
	public void setCalcultedSalary(long calcultedSalary) {
		this.calcultedSalary = calcultedSalary;
	}
	public int getIsCalculationConfirmed() {
		return isCalculationConfirmed;
	}
	public void setIsCalculationConfirmed(int isCalculationConfirmed) {
		this.isCalculationConfirmed = isCalculationConfirmed;
	}
	public List<SalaryCalculationDetailDTO> getSalaryDetails() {
		return salaryDetails;
	}
	public void setSalaryDetails(List<SalaryCalculationDetailDTO> salaryDetails) {
		this.salaryDetails = salaryDetails;
	}
	
	public String getCalcBeginDate() {
		return calcBeginDate;
	}
	public void setCalcBeginDate(String calcBeginDate) {
		this.calcBeginDate = calcBeginDate;
	}
	public String getCalcEndDate() {
		return calcEndDate;
	}
	public void setCalcEndDate(String calcEndDate) {
		this.calcEndDate = calcEndDate;
	}
	public double getListSalarySum() {
		return listSalarySum;
	}
	public void setListSalarySum(double listSalarySum) {
		this.listSalarySum = listSalarySum;
	}
	public double getWorkSalarySum() {
		return workSalarySum;
	}
	public void setWorkSalarySum(double workSalarySum) {
		this.workSalarySum = workSalarySum;
	}
	public double getCurrentAssignedSalary() {
		return currentAssignedSalary;
	}
	public void setCurrentAssignedSalary(double currentAssignedSalary) {
		this.currentAssignedSalary = currentAssignedSalary;
	}
	public double getCurrentBalance() {
		return currentBalance;
	}
	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}
	public double getPvhSalarySum() {
		return pvhSalarySum;
	}
	public void setPvhSalarySum(double pvhSalarySum) {
		this.pvhSalarySum = pvhSalarySum;
	}
	
	
}
