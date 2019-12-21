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
@Table(name = "bay_warehouse_product_static_rel")
public class WareHouseProductStaticRel implements Serializable{
	private long id ;
	private Date createdDate;
	private Date modiDate;
	private String userId;
	private String updateUserId;
	
	private String wareHouseId;
	private String productId;
	private int productCount;
	private WareHouse wareHouse;
	private DeliveryProduct product;
	private Date lastChargeDate ;
	private Date lastChargeOffDate ;
	private int preCount;
	private Double sumOfPrice ;
	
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
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@Column(name="update_user_id")
	public String getUpdateUserId() {
		return updateUserId;
	}
	
	public void setUpdateUserId(String updateUserId) {
		this.updateUserId = updateUserId;
	}
	@Column(name="warehouse_id")
	public String getWareHouseId() {
		return wareHouseId;
	}
	
	public void setWareHouseId(String wareHouseId) {
		this.wareHouseId = wareHouseId;
	}
	@Column(name="product_id")
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	@Column(name="product_count")
	public int getProductCount() {
		return productCount;
	}
	public void setProductCount(int productCount) {
		this.productCount = productCount;
	}
	
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="warehouse_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public WareHouse getWareHouse() {
		return wareHouse;
	}
	public void setWareHouse(WareHouse wareHouse) {
		this.wareHouse = wareHouse;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="product_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProduct getProduct() {
		return product;
	}
	public void setProduct(DeliveryProduct product) {
		this.product = product;
	}
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="last_charge_date")
	public Date getLastChargeDate() {
		return lastChargeDate;
	}
	public void setLastChargeDate(Date lastChargeDate) {
		this.lastChargeDate = lastChargeDate;
	}
	public int getPreCount() {
		return preCount;
	}
	@Column(name="pre_count")
	public void setPreCount(int preCount) {
		this.preCount = preCount;
	}
	@Column(name="sum_of_price")
	public Double getSumOfPrice() {
		return sumOfPrice;
	}
	public void setSumOfPrice(Double sumOfPrice) {
		this.sumOfPrice = sumOfPrice;
	}
	
	@Column(name="last_chargeoff_date")
	public Date getLastChargeOffDate() {
		return lastChargeOffDate;
	}
	public void setLastChargeOffDate(Date lastChargeOffDate) {
		this.lastChargeOffDate = lastChargeOffDate;
	}
	
}
