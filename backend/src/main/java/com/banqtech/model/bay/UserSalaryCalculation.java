package com.banqtech.model.bay;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.banqtech.model.core.User;
@Entity
@Table(name = "bay_user_salary_calculation")
public class UserSalaryCalculation {

	private long calculationId ;
	private String userId ;
	private User user ;
	private Date createdDate;
	private Date modiDate;
	
	private Date calculationDate;
	private int isConfirmed;
	private double totalAssignedSalary;
	
	private double bonusSalary ;
	private String bonusDescription;
	private double taxSalary;
	private String taxDescription;
	private double byCash;
	private double byCard;
	
	private double currentAssignedSalary ;
	private double currentBalance;
	
	

	
	private Double listSalarySum;
	private Double workSalarySum;
	private Double pvhSalarySum ;
	
	private Date calcBeginDate;
	private Date calcEndDate;
	private List<AnyWorkConfirm> anyWorkConfirms ;
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="calculation_id")
	public long getCalculationId() {
		return calculationId;
	}
	public void setCalculationId(long calculationId) {
		this.calculationId = calculationId;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="created_date")
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	@UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="modi_date")
	public Date getModiDate() {
		return modiDate;
	}
	public void setModiDate(Date modiDate) {
		this.modiDate = modiDate;
	}
	@Column(name="calculation_date")
	public Date getCalculationDate() {
		return calculationDate;
	}
	public void setCalculationDate(Date calculationDate) {
		this.calculationDate = calculationDate;
	}
	@Column(name="is_confirmed")
	public int getIsConfirmed() {
		return isConfirmed;
	}
	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	
	
	@Column(name="total_assigned_salary")
	public double getTotalAssignedSalary() {
		return totalAssignedSalary;
	}
	public void setTotalAssignedSalary(double totalAssignedSalary) {
		this.totalAssignedSalary = totalAssignedSalary;
	}

	
	@Column(name="by_cash")
	public double getByCash() {
		return byCash;
	}
	public void setByCash(double byCash) {
		this.byCash = byCash;
	}
	@Column(name="by_card")
	public double getByCard() {
		return byCard;
	}
	public void setByCard(double byCard) {
		this.byCard = byCard;
	}
	
	@Column(name="current_assigned_salary")
	public double getCurrentAssignedSalary() {
		return currentAssignedSalary;
	}
	public void setCurrentAssignedSalary(double currentAssignedSalary) {
		this.currentAssignedSalary = currentAssignedSalary;
	}
	@Column(name="current_balance")
	public double getCurrentBalance() {
		return currentBalance;
	}
	public void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="calc_begin_date")
	public Date getCalcBeginDate() {
		return calcBeginDate;
	}
	
	public void setCalcBeginDate(Date calcBeginDate) {
		this.calcBeginDate = calcBeginDate;
	}
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="calc_end_date")
	public Date getCalcEndDate() {
		return calcEndDate;
	}
	public void setCalcEndDate(Date calcEndDate) {
		this.calcEndDate = calcEndDate;
	}
	@Column(name="bonus_salary")
	public double getBonusSalary() {
		return bonusSalary;
	}
	public void setBonusSalary(double bonusSalary) {
		this.bonusSalary = bonusSalary;
	}
	@Column(name="tax_salary")
	public double getTaxSalary() {
		return taxSalary;
	}
	public void setTaxSalary(double taxSalary) {
		this.taxSalary = taxSalary;
	}
	@Column(name="bonus_description")
	public String getBonusDescription() {
		return bonusDescription;
	}
	public void setBonusDescription(String bonusDescription) {
		this.bonusDescription = bonusDescription;
	}
	@Column(name="tax_description")
	public String getTaxDescription() {
		return taxDescription;
	}
	public void setTaxDescription(String taxDescription) {
		this.taxDescription = taxDescription;
	}
	@Column(name="list_salary_sum")
	public Double getListSalarySum() {
		return listSalarySum;
	}
	public void setListSalarySum(Double listSalarySum) {
		this.listSalarySum = listSalarySum;
	}
	@Column(name="work_salary_sum")
	public Double getWorkSalarySum() {
		return workSalarySum;
	}
	public void setWorkSalarySum(Double workSalarySum) {
		this.workSalarySum = workSalarySum;
	}
	@Column(name="pvh_salary_sum")
	public Double getPvhSalarySum() {
		return pvhSalarySum;
	}
	public void setPvhSalarySum(Double pvhSalarySum) {
		this.pvhSalarySum = pvhSalarySum;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="userSalaryCalculation",
				cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("any_id asc")
	public List<AnyWorkConfirm> getAnyWorkConfirms() {
		return anyWorkConfirms;
	}
	public void setAnyWorkConfirms(List<AnyWorkConfirm> anyWorkConfirms) {
		this.anyWorkConfirms = anyWorkConfirms;
	}
	
	
}
