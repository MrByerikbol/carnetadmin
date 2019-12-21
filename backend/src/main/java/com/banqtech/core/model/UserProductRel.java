package com.banqtech.core.model;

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
@Table(name = "del_user_product_rel")
public class UserProductRel implements Serializable{
	long id ;
	DeliveryProduct deliveryProduct;
	User user ;
	String productId;
	String userId;
	long fromUserId;
	long fromWareHouseId;
	long toWareHouseId;
	Date createdDate;
	Date modiDate ;
	int productCount;
	int isConfirmed;
	int preCount;
	int chargedCount;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="product_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProduct getDeliveryProduct() {
		return deliveryProduct;
	}

	public void setDeliveryProduct(DeliveryProduct deliveryProduct) {
		this.deliveryProduct = deliveryProduct;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	@Column(name="product_id")
	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	@Column(name="product_count")
	public int getProductCount() {
		return productCount;
	}

	public void setProductCount(int productCount) {
		this.productCount = productCount;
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
	
	@Column(name="is_confirmed")
	public int getIsConfirmed() {
		return isConfirmed;
	}

	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	
	@Column(name="pre_count")
	public int getPreCount() {
		return preCount;
	}

	public void setPreCount(int preCount) {
		this.preCount = preCount;
	}

	@Column(name="from_user_id")
	public long getFromUserId() {
		return fromUserId;
	}

	public void setFromUserId(long fromUserId) {
		this.fromUserId = fromUserId;
	}
	
	@Column(name="from_warehouse_id")
	public long getFromWareHouseId() {
		return fromWareHouseId;
	}

	public void setFromWareHouseId(long fromWareHouseId) {
		this.fromWareHouseId = fromWareHouseId;
	}

	@Column(name="to_warehouse_id")
	public long getToWareHouseId() {
		return toWareHouseId;
	}
	public void setToWareHouseId(long toWareHouseId) {
		this.toWareHouseId = toWareHouseId;
	}

	@Column(name="charged_count")
	public int getChargedCount() {
		return chargedCount;
	}

	public void setChargedCount(int chargedCount) {
		this.chargedCount = chargedCount;
	}
	
	
	
	
}
