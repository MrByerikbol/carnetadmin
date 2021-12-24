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

import com.banqtech.model.core.SDelivery;
import com.banqtech.model.core.User;
@Entity
@Table(name = "bay_user_loan")
public class UserLoan implements Serializable{
	private long id ;
	private Date createdDate;
	private Date modiDate;
	private String userId ;
	
	private int isComp;
	private double loanPrice;
	private String delId ;
	private String loanAcceptUserId;
	private String description;
	
	private SDelivery delivery;
	private User user;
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
	@Column(name="is_comp")
	public int getIsComp() {
		return isComp;
	}
	public void setIsComp(int isComp) {
		this.isComp = isComp;
	}
	@Column(name="loan_price")
	public double getLoanPrice() {
		return loanPrice;
	}
	public void setLoanPrice(double loanPrice) {
		this.loanPrice = loanPrice;
	}
	@Column(name="del_id")
	public String getDelId() {
		return delId;
	}
	public void setDelId(String delId) {
		this.delId = delId;
	}
	@Column(name="loan_accept_user_id")
	public String getLoanAcceptUserId() {
		return loanAcceptUserId;
	}
	public void setLoanAcceptUserId(String loanAcceptUserId) {
		this.loanAcceptUserId = loanAcceptUserId;
	}
	@Column(name="description")
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="del_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public SDelivery getDelivery() {
		return delivery;
	}
	public void setDelivery(SDelivery delivery) {
		this.delivery = delivery;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	
}
