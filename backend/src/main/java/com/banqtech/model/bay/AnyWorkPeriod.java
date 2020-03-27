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
@Table(name = "bay_anywork_period")
public class AnyWorkPeriod {
	private long anyWorkPeriodId;
	private Date createdDate;
	private Date modiDate;
	private String anyWorkId;
	private String userId;
	AnyWorkConfirm anyWorkConfirm;
	User user ;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="any_work_period_id")
	public long getAnyWorkPeriodId() {
		return anyWorkPeriodId;
	}
	public void setAnyWorkPeriodId(long anyWorkPeriodId) {
		this.anyWorkPeriodId = anyWorkPeriodId;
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
	@Column(name="any_work_id")
	public String getAnyWorkId() {
		return anyWorkId;
	}
	public void setAnyWorkId(String anyWorkId) {
		this.anyWorkId = anyWorkId;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="any_work_id", referencedColumnName="any_id", nullable=false, insertable=false, updatable=false)
	public AnyWorkConfirm getAnyWorkConfirm() {
		return anyWorkConfirm;
	}
	public void setAnyWorkConfirm(AnyWorkConfirm anyWorkConfirm) {
		this.anyWorkConfirm = anyWorkConfirm;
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
