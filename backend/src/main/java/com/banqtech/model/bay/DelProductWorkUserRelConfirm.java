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
@Table(name = "bay_work_user_rel_confirm")
public class DelProductWorkUserRelConfirm {
	private long wokrConfirmId;
	private int isConfirmed;
	private String workUserRelId;
	private Date createdDate;
	private Date modiDate;
	private DelProductWorkUserRel workUserRel;
	private String userId ;
	private User user ;
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="work_confirm_id")
	public long getWokrConfirmId() {
		return wokrConfirmId;
	}
	public void setWokrConfirmId(long wokrConfirmId) {
		this.wokrConfirmId = wokrConfirmId;
	}
	@Column(name="is_confirmed")
	public int getIsConfirmed() {
		return isConfirmed;
	}
	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	@Column(name="work_user_rel_id")
	public String getWorkUserRelId() {
		return workUserRelId;
	}
	public void setWorkUserRelId(String workUserRelId) {
		this.workUserRelId = workUserRelId;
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
	public Date getModiDate() {
		return modiDate;
	}
	@UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="modi_date")
	public void setModiDate(Date modiDate) {
		this.modiDate = modiDate;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="work_user_rel_id", referencedColumnName="work_user_rel_id", nullable=false, insertable=false, updatable=false)
	public DelProductWorkUserRel getWorkUserRel() {
		return workUserRel;
	}
	public void setWorkUserRel(DelProductWorkUserRel workUserRel) {
		this.workUserRel = workUserRel;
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
