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
@Table(name = "bay_warehouse_product_out_rel")
public class WareHouseProductOutRel implements Serializable{
	private long id ;
	private Date createdDate;
	private Date modiDate;
	private String userId;
	private String updateUserId;
	
	private String wareHouseId;
	private String productId;
	private int productCount;
	private double productPrice;
	private WareHouse wareHouse;
	private DeliveryProduct product;
	private Date chargeOffDate ;
	private String defination ;
	private int isNew ;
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
	@Column(name="product_price")
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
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
	@Column(name="charge_off_date")
	public Date getChargeOffDate() {
		return chargeOffDate;
	}
	public void setChargeOffDate(Date chargeOffDate) {
		this.chargeOffDate = chargeOffDate;
	}
	@Column(name = "defination")
	public String getDefination() {
		return defination;
	}
	public void setDefination(String defination) {
		this.defination = defination;
	}
	@Column(name="is_new")
	public int getIsNew() {
		return isNew;
	}
	public void setIsNew(int isNew) {
		this.isNew = isNew;
	}
	
	
}
