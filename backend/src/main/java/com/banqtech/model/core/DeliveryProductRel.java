package com.banqtech.model.core;

import java.io.Serializable;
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

import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.bay.DelProductWork;
import com.banqtech.model.bay.ListUserRel;
@Entity
@Table(name = "del_deliveryproduct_rel")
public class DeliveryProductRel implements Serializable{
	private long id ;
	private SDelivery delivery;
	private DeliveryProduct deliveryProduct;
	
	private String deliveryId;
	private String deliveryProductId;
	private double productPrice;
	private int productCount;
	private double totalPrice;
	private int hasDetail ;
	private String wareHouseId ;
	private int isDone ;
	private List<DelProductDetail> details;
	private List<DelProductWork> listWorks;
	private List<ListUserRel> vUsers;
	private int doneCount ;
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="delivery_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public SDelivery getDelivery() {
		return delivery;
	}
	public void setDelivery(SDelivery delivery) {
		this.delivery = delivery;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="product_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProduct getDeliveryProduct() {
		return deliveryProduct;
	}
	public void setDeliveryProduct(DeliveryProduct deliveryProduct) {
		this.deliveryProduct = deliveryProduct;
	}
	@Column(name="delivery_id")
	public String getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(String deliveryId) {
		this.deliveryId = deliveryId;
	}
	@Column(name="product_id")
	public String getDeliveryProductId() {
		return deliveryProductId;
	}
	public void setDeliveryProductId(String deliveryProductId) {
		this.deliveryProductId = deliveryProductId;
	}
	@Column(name="product_price")
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	@Column(name="product_count")
	public int getProductCount() {
		return productCount;
	}
	public void setProductCount(int productCount) {
		this.productCount = productCount;
	}
	@Column(name="total_price")
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="delProductRel", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DelProductDetail> getDetails() {
		return details;
	}
	public void setDetails(List<DelProductDetail> details) {
		this.details = details;
	}
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="delProduct", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DelProductWork> getListWorks() {
		return listWorks;
	}
	public void setListWorks(List<DelProductWork> listWorks) {
		this.listWorks = listWorks;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="delProduct", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<ListUserRel> getvUsers() {
		return vUsers;
	}
	public void setvUsers(List<ListUserRel> vUsers) {
		this.vUsers = vUsers;
	}
	@Column(name="has_detail")
	public int getHasDetail() {
		return hasDetail;
	}
	public void setHasDetail(int hasDetail) {
		this.hasDetail = hasDetail;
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
	@Column(name="done_count")
	public int getDoneCount() {
		return doneCount;
	}
	public void setDoneCount(int doneCount) {
		this.doneCount = doneCount;
	}
	
	
	
}
