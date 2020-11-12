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
@Table(name = "bay_pvh_kusok")
public class PvhKusok{
	private long kusokId ;
	private String userId ;
	private double totalKusokPrice;
	private User user ;
	private Date createdDate;
	private Date modiDate;
	private String orderNumber ;
	private List<DelProductDetail> relDetails;
	private int kusokStaus;
	private double takenCostByCash;
	private double takenCostByCard; 
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="kusok_id")
	public long getKusokId() {
		return kusokId;
	}
	public void setKusokId(long kusokId) {
		this.kusokId = kusokId;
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
	
	@Column(name="total_kusok_price")
	public double getTotalKusokPrice() {
		return totalKusokPrice;
	}
	public void setTotalKusokPrice(double totalKusokPrice) {
		this.totalKusokPrice = totalKusokPrice;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="pvhKusok",
			cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DelProductDetail> getRelDetails() {
		return relDetails;
	}
	public void setRelDetails(List<DelProductDetail> relDetails) {
		this.relDetails = relDetails;
	}
	@Column(name="order_number")
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	@Column(name="kusok_status")
	public int getKusokStaus() {
		return kusokStaus;
	}
	public void setKusokStaus(int kusokStaus) {
		this.kusokStaus = kusokStaus;
	}
	@Column(name="taken_cost_by_cash")
	public double getTakenCostByCash() {
		return takenCostByCash;
	}
	public void setTakenCostByCash(double takenCostByCash) {
		this.takenCostByCash = takenCostByCash;
	}
	@Column(name="taken_cost_by_card")
	public double getTakenCostByCard() {
		return takenCostByCard;
	}
	public void setTakenCostByCard(double takenCostByCard) {
		this.takenCostByCard = takenCostByCard;
	}
	
}
