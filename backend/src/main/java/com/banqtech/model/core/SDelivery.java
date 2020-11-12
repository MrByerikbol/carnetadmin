package com.banqtech.model.core;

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

import com.banqtech.model.bay.DeliveryWaiting;
import com.banqtech.model.bay.UserLoan;

@Entity
@Table(name = "del_delivery")
public class SDelivery {
	private long id;
	private Date createdDate ;
	private Date modiDate;
	private Date deliveryDate ;
	private Date deletedDate ;
	private String description ;
	private DeliveryShop deliveryShop;
	private User user ;
	private String userId ;
	private String deliveryShopId;
	private int delStatus;
	private List<DeliveryProductRel> vProducts;
	private List<DeliveryWaiting> waitings;
	private List<UserLoan> userLoans ;
	private String orderNumber ;
	
	private String destinationOrg;
	private String destinationOrgAddress;
	Date confirmedDate ;
	String regUserId;
	User rUser ;
	
	private double totalPrice ;
	private int isLoan ;
	private int deliveryCost;
	//begining of the ordering 
	private double loan ;
	private double totalCash;
	private int isWaiting;
	private int listStatus;
	private int pvhStatus;
	
	private double takenCostByCash;
	private double takenCostByCard;
	
 
	public SDelivery() {
		
		
	}
	//for usage for initialize
	public SDelivery(String type) {
		if("init".equals(type)) {
			this.id=0;
		}
	}
	
	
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
	@Column(name="delivery_date")
	public Date getDeliveryDate() {
		return deliveryDate;
	}
	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	@Column(name="deleted_date")
	public Date getDeletedDate() {
		return deletedDate;
	}
	public void setDeletedDate(Date deletedDate) {
		this.deletedDate = deletedDate;
	}
	@Column(name="description")
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="delivery_shop_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryShop getDeliveryShop() {
		return deliveryShop;
	}
	public void setDeliveryShop(DeliveryShop deliveryShop) {
		this.deliveryShop = deliveryShop;
	}
	
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="delivery", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<UserLoan> getUserLoans() {
		return userLoans;
	}
	public void setUserLoans(List<UserLoan> userLoans) {
		this.userLoans = userLoans;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@Column(name="delivery_shop_id")
	public String getDeliveryShopId() {
		return deliveryShopId;
	}
	public void setDeliveryShopId(String deliveryShopId) {
		this.deliveryShopId = deliveryShopId;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="delivery", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DeliveryProductRel> getvProducts() {
		return vProducts;
	}
	public void setvProducts(List<DeliveryProductRel> vProducts) {
		this.vProducts = vProducts;
	}
	
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="delivery", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("waiting_id asc")
	public List<DeliveryWaiting> getWaitings() {
		return waitings;
	}
	public void setWaitings(List<DeliveryWaiting> waitings) {
		this.waitings = waitings;
	}
	public String getDestinationOrg() {
		return destinationOrg;
	}
	@Column(name="destination_org")
	public void setDestinationOrg(String destinationOrg) {
		this.destinationOrg = destinationOrg;
	}
	@Column(name="destination_org_address")
	public String getDestinationOrgAddress() {
		return destinationOrgAddress;
	}
	public void setDestinationOrgAddress(String destinationOrgAddress) {
		this.destinationOrgAddress = destinationOrgAddress;
	}
	
	@Column(name="reg_user_id")
	public String getRegUserId() {
		return regUserId;
	}
	public void setRegUserId(String regUserId) {
		this.regUserId = regUserId;
	}
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="reg_user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getrUser() {
		return rUser;
	}
	public void setrUser(User rUser) {
		this.rUser = rUser;
	}
	
	@Column(name="del_status")
	public int getDelStatus() {
		return delStatus;
	}
	public void setDelStatus(int delStatus) {
		this.delStatus = delStatus;
	}
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="confirmed_date")
	public Date getConfirmedDate() {
		return confirmedDate;
	}
	public void setConfirmedDate(Date confirmedDate) {
		this.confirmedDate = confirmedDate;
	}
	
	@Column(name="delivery_cost")
	public int getDeliveryCost() {
		return deliveryCost;
	}
	public void setDeliveryCost(int deliveryCost) {
		this.deliveryCost = deliveryCost;
	}
	@Column(name="total_cost")
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	@Column(name="is_loan")
	public int getIsLoan() {
		return isLoan;
	}
	public void setIsLoan(int isLoan) {
		this.isLoan = isLoan;
	}
	@Column(name="loan")
	public double getLoan() {
		return loan;
	}
	public void setLoan(double loan) {
		this.loan = loan;
	}
	@Column(name="total_cash")
	public double getTotalCash() {
		return totalCash;
	}
	public void setTotalCash(double totalCash) {
		this.totalCash = totalCash;
	}
	@Column(name="order_number")
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	@Column(name="is_waiting")
	public int getIsWaiting() {
		return isWaiting;
	}
	public void setIsWaiting(int isWaiting) {
		this.isWaiting = isWaiting;
	}
	@Column(name="list_status")
	public int getListStatus() {
		return listStatus;
	}
	public void setListStatus(int listStatus) {
		this.listStatus = listStatus;
	}
	@Column(name="pvh_status")
	public int getPvhStatus() {
		return pvhStatus;
	}
	public void setPvhStatus(int pvhStatus) {
		this.pvhStatus = pvhStatus;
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
