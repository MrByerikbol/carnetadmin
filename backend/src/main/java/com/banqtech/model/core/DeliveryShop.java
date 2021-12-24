package com.banqtech.model.core;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "del_delivery_shop")
public class DeliveryShop {
	private long id ;
	private String name ;
	private Date createdDate;
	private Date modiDate;
	private String address;
	private String phone;
	private List<SDelivery> deliveries;
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	
	@Column(name="name")
    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name="address")
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
    @Column(name="phone")
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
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
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="deliveryShop", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<SDelivery> getDeliveries() {
		return deliveries;
	}
	public void setDeliveries(List<SDelivery> deliveries) {
		this.deliveries = deliveries;
	}
}
