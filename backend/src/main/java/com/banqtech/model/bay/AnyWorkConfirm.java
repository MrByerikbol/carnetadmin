package com.banqtech.model.bay;

import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.banqtech.model.core.User;
@Entity
@Table(name = "bay_anywork_confirm")
public class AnyWorkConfirm {
	private long anyId ;
	private Date createdDate;
	private Date modiDate;
	private int confirmedCount ;
	private String listId;
	private ListUserRel listWork;
	private String pvhId ;
	private DelProductDetailUserRel pvhWork;
	private String workId;
	private DelProductWorkUserRel workWork;
	private List<AnyWorkPeriod> anyWorkPeriods ;
	private double assignedSalary;
	private double isCalculationConfirmed;
	private Date calcBeginDate;
	private Date calcEndDate;
	private Date calcDate;
	private String calcId ;
	private UserSalaryCalculation userSalaryCalculation;
	private Double unitCalculationCost ;
	private String userId ;
	private User user ;
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="any_id")
	public long getAnyId() {
		return anyId;
	}
	public void setAnyId(long anyId) {
		this.anyId = anyId;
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
	@Column(name="confirmed_count")
	public int getConfirmedCount() {
		return confirmedCount;
	}
	public void setConfirmedCount(int confirmedCount) {
		this.confirmedCount = confirmedCount;
	}
	@Column(name="list_id")
	public String getListId() {
		return listId;
	}
	public void setListId(String listId) {
		this.listId = listId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="list_id", referencedColumnName="rel_id", nullable=false, insertable=false, updatable=false)
	public ListUserRel getListWork() {
		return listWork;
	}
	public void setListWork(ListUserRel listWork) {
		this.listWork = listWork;
	}
	
	
	@Column(name="pvh_id")
	public String getPvhId() {
		return pvhId;
	}
	
	public void setPvhId(String pvhId) {
		this.pvhId = pvhId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="pvh_id", referencedColumnName="pvh_user_rel_id", nullable=false, insertable=false, updatable=false)
	public DelProductDetailUserRel getPvhWork() {
		return pvhWork;
	}
	public void setPvhWork(DelProductDetailUserRel pvhWork) {
		this.pvhWork = pvhWork;
	}
	@Column(name="work_id")
	public String getWorkId() {
		return workId;
	}
	public void setWorkId(String workId) {
		this.workId = workId;
	}
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="work_id", referencedColumnName="work_user_rel_id", nullable=false, insertable=false, updatable=false)
	public DelProductWorkUserRel getWorkWork() {
		return workWork;
	}
	public void setWorkWork(DelProductWorkUserRel workWork) {
		this.workWork = workWork;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="anyWorkConfirm", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("any_work_period_id asc")
	public List<AnyWorkPeriod> getAnyWorkPeriods() {
		return anyWorkPeriods;
	}
	public void setAnyWorkPeriods(List<AnyWorkPeriod> anyWorkPeriods) {
		this.anyWorkPeriods = anyWorkPeriods;
	}
	@Column(name="assigned_salary")
	public double getAssignedSalary() {
		return assignedSalary;
	}
	public void setAssignedSalary(double assignedSalary) {
		this.assignedSalary = assignedSalary;
	}
	@Column(name="is_calculation_confirmed")
	public double getIsCalculationConfirmed() {
		return isCalculationConfirmed;
	}
	public void setIsCalculationConfirmed(double isCalculationConfirmed) {
		this.isCalculationConfirmed = isCalculationConfirmed;
	}
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="calc_begin_date")
	public Date getCalcBeginDate() {
		return calcBeginDate;
	}
	public void setCalcBeginDate(Date calcBeginDate) {
		this.calcBeginDate = calcBeginDate;
	}
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="calc_end_date")
	public Date getCalcEndDate() {
		return calcEndDate;
	}
	public void setCalcEndDate(Date calcEndDate) {
		this.calcEndDate = calcEndDate;
	}
	@Column(name="calc_id")
	public String getCalcId() {
		return calcId;
	}
	public void setCalcId(String calcId) {
		this.calcId = calcId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="calc_id", referencedColumnName="calculation_id", nullable=false, insertable=false, updatable=false)
	public UserSalaryCalculation getUserSalaryCalculation() {
		return userSalaryCalculation;
	}
	public void setUserSalaryCalculation(UserSalaryCalculation userSalaryCalculation) {
		this.userSalaryCalculation = userSalaryCalculation;
	}
	@Column(name="unit_calculation_cost")
	public Double getUnitCalculationCost() {
		return unitCalculationCost;
	}
	public void setUnitCalculationCost(Double unitCalculationCost) {
		this.unitCalculationCost = unitCalculationCost;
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
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="calc_date")
	public Date getCalcDate() {
		return calcDate;
	}
	public void setCalcDate(Date calcDate) {
		this.calcDate = calcDate;
	}
	
	
}
