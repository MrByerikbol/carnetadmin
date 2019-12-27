package com.banqtech.model.core;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
@Entity
@Table(name = "del_delivery_calculation")
public class DeliveryCalculation implements Serializable{	
	long id ;
	Date createdDate ;
	Date modiDate ;
	Date calculationDate;
	String userId;
    double incomeAccount;
    double incomeCash;
    double totalOutCome;
    double calculated;  
    double taxIncluded;
    double lastBalance;
    int isConfirmed;
    User user ;
    
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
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
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="calculation_date")
	public Date getCalculationDate() {
		return calculationDate;
	}
	public void setCalculationDate(Date calculationDate) {
		this.calculationDate = calculationDate;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@Column(name="income_account")
	public double getIncomeAccount() {
		return incomeAccount;
	}
	public void setIncomeAccount(double incomeAccount) {
		this.incomeAccount = incomeAccount;
	}
	@Column(name="income_cash")
	public double getIncomeCash() {
		return incomeCash;
	}
	public void setIncomeCash(double incomeCash) {
		this.incomeCash = incomeCash;
	}
	@Column(name="total_outcome")
	public double getTotalOutCome() {
		return totalOutCome;
	}
	public void setTotalOutCome(double totalOutCome) {
		this.totalOutCome = totalOutCome;
	}
	@Column(name="calculated")
	public double getCalculated() {
		return calculated;
	}
	public void setCalculated(double calculated) {
		this.calculated = calculated;
	}
	@Column(name="tax_included")
	public double getTaxIncluded() {
		return taxIncluded;
	}
	public void setTaxIncluded(double taxIncluded) {
		this.taxIncluded = taxIncluded;
	}
	@Column(name="last_balance")
	public double getLastBalance() {
		return lastBalance;
	}
	public void setLastBalance(double lastBalance) {
		this.lastBalance = lastBalance;
	}
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public int getIsConfirmed() {
		return isConfirmed;
	}
	
	@Column(name="is_confirmed")
	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	
}
