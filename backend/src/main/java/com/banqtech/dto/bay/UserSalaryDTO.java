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
	
	private int salaryType ;
	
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
	public int getSalaryType() {
		return salaryType;
	}
	public void setSalaryType(int salaryType) {
		this.salaryType = salaryType;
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
	
}
