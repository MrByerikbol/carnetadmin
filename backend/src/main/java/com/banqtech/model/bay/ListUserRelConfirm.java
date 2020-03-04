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

@Entity
@Table(name = "bay_list_user_rel_confirm")
public class ListUserRelConfirm {
	private long confirmId ;
	private Date createdDate ;
	private Date modiDate ;
	
	private ListUserRel listUserRel ;
	private String listUserRelId;
	private String userId;
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="confirm_id")
	public long getConfirmId() {
		return confirmId;
	}
	public void setConfirmId(long confirmId) {
		this.confirmId = confirmId;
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
    @JoinColumn(name="list_user_rel_id", referencedColumnName="rel_id", nullable=false, insertable=false, updatable=false)
	public ListUserRel getListUserRel() {
		return listUserRel;
	}
	public void setListUserRel(ListUserRel listUserRel) {
		this.listUserRel = listUserRel;
	}
	
	@Column(name="list_user_rel_id")
	public String getListUserRelId() {
		return listUserRelId;
	}
	public void setListUserRelId(String listUserRelId) {
		this.listUserRelId = listUserRelId;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	

}
