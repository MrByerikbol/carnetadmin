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

import com.banqtech.model.core.User;
@Entity
@Table(name = "bay_pvh_user_rel_confirm")
public class DelProductDetailUserRelConfirm {
	private long pvhConfirmId ;
	private Date createdDate;
	private Date modiDate;
	private int isConfirmed;
	private String pvhUserRelId;
	private DelProductDetailUserRel productDetailUserRel;
	private String userId;
	private User user ;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="pvh_confirm_id")
	public long getPvhConfirmId() {
		return pvhConfirmId;
	}
	public void setPvhConfirmId(long pvhConfirmId) {
		this.pvhConfirmId = pvhConfirmId;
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
	@Column(name="pvh_user_rel_id")
	public String getPvhUserRelId() {
		return pvhUserRelId;
	}
	public void setPvhUserRelId(String pvhUserRelId) {
		this.pvhUserRelId = pvhUserRelId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="pvh_user_rel_id", referencedColumnName="pvh_user_rel_id", nullable=false, insertable=false, updatable=false)
	public DelProductDetailUserRel getProductDetailUserRel() {
		return productDetailUserRel;
	}
	public void setProductDetailUserRel(DelProductDetailUserRel productDetailUserRel) {
		this.productDetailUserRel = productDetailUserRel;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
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
