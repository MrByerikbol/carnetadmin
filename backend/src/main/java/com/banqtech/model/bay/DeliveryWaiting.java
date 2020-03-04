package com.banqtech.model.bay;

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

import com.banqtech.model.core.SDelivery;
import com.banqtech.model.core.User;

@Entity
@Table(name = "bay_del_waiting")
public class DeliveryWaiting {
	private long waitingId;
	private Date createdDate;
	private Date modiDate;
	private SDelivery delivery;
	private String deliveryId ;
	private String waitingReason;
	private User user ;
	private String userId;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="waiting_id")
	public long getWaitingId() {
		return waitingId;
	}
	public void setWaitingId(long waitingId) {
		this.waitingId = waitingId;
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
	
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="delivery_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public SDelivery getDelivery() {
		return delivery;
	}
	public void setDelivery(SDelivery delivery) {
		this.delivery = delivery;
	}
	@Column(name="delivery_id")
	public String getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(String deliveryId) {
		this.deliveryId = deliveryId;
	}
	@Column(name="waiting_reason")
	public String getWaitingReason() {
		return waitingReason;
	}
	public void setWaitingReason(String waitingReason) {
		this.waitingReason = waitingReason;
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
	
}
