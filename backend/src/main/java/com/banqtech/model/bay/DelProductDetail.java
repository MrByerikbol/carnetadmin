package com.banqtech.model.bay;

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

import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.model.core.DeliveryProductRel;
@Entity
@Table(name = "bay_delproduct_rel_detail")
public class DelProductDetail implements Serializable{
	private long id ; 
	private Date createdDate ;
	private Date modiDate ;
	private String userId ;
	private String relId ;
	private String productId ;
	private int productCount;
	private double productPrice;
	private double totalPrice ;
	private DeliveryProductRel delProductRel;
	private DeliveryProduct product;
	private int isDirect ;
	private String workPriceId ;
	private String wareHouseId ;
	private int isDone;
	private double workPrice;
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
	@Column(name="rel_id")
	public String getRelId() {
		return relId;
	}
	public void setRelId(String relId) {
		this.relId = relId;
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
	@Column(name="total_price")
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="rel_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProductRel getDelProductRel() {
		return delProductRel;
	}
	public void setDelProductRel(DeliveryProductRel delProductRel) {
		this.delProductRel = delProductRel;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="product_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProduct getProduct() {
		return product;
	}
	public void setProduct(DeliveryProduct product) {
		this.product = product;
	}
	@Column(name = "is_direct")
	public int getIsDirect() {
		return isDirect;
	}
	public void setIsDirect(int isDirect) {
		this.isDirect = isDirect;
	}
	@Column(name="work_price_id")
	public String getWorkPriceId() {
		return workPriceId;
	}
	public void setWorkPriceId(String workPriceId) {
		this.workPriceId = workPriceId;
	}
	@Column(name="warehouse_id")
	public String getWareHouseId() {
		return wareHouseId;
	}
	public void setWareHouseId(String wareHouseId) {
		this.wareHouseId = wareHouseId;
	}
	@Column(name="is_done")
	public int getIsDone() {
		return isDone;
	}
	public void setIsDone(int isDone) {
		this.isDone = isDone;
	}
	@Column(name="work_price")
	public double getWorkPrice() {
		return workPrice;
	}
	public void setWorkPrice(double workPrice) {
		this.workPrice = workPrice;
	}
}
