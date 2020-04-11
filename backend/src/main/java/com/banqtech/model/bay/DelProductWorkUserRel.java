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

import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.model.core.User;
@Entity
@Table(name = "bay_work_user_rel")
public class DelProductWorkUserRel {
	private String workUserRelId ;
	private User user;
	private String userId;
	private Date createdDate ;
	private Date modiDate ;
	private int isConfirmed;
	private int isActive;
	private int doneWorkCount;
	private int confirmedDoneWorkCount;
	private String workId ;
	private DelProductWork delProductWork;
	private List<DelProductWorkUserRelConfirm> confirms;
	
	private List<AnyWorkConfirm> anyConfirms;
	
	
	private int isCalculationConfirmed;
	private double unitCalculationCost;
	private double calculatedSalary;
	private UserSalaryCalculation userSalaryCalculation;
	private String calcId;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="work_user_rel_id")
	public String getWorkUserRelId() {
		return workUserRelId;
	}

	public void setWorkUserRelId(String workUserRelId) {
		this.workUserRelId = workUserRelId;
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
	
	
	@Column(name="done_work_count")
	public int getDoneWorkCount() {
		return doneWorkCount;
	}

	public void setDoneWorkCount(int doneWorkCount) {
		this.doneWorkCount = doneWorkCount;
	}

	@Column(name="confirmed_done_work_count")
	public int getConfirmedDoneWorkCount() {
		return confirmedDoneWorkCount;
	}

	public void setConfirmedDoneWorkCount(int confirmedDoneWorkCount) {
		this.confirmedDoneWorkCount = confirmedDoneWorkCount;
	}

	@Column(name="is_active")
	public int getIsActive() {
		return isActive;
	}
	public void setIsActive(int isActive) {
		this.isActive = isActive;
	}
	@Column(name="is_confirmed")
	public int getIsConfirmed() {
		return isConfirmed;
	}

	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	

	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="workUserRel", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=true)
	@OrderBy("work_confirm_id asc")
	public List<DelProductWorkUserRelConfirm> getConfirms() {
		return confirms;
	}

	public void setConfirms(List<DelProductWorkUserRelConfirm> confirms) {
		this.confirms = confirms;
	}
	
	
	@Column(name="work_id")
	public String getWorkId() {
		return workId;
	}

	public void setWorkId(String workId) {
		this.workId = workId;
	}

	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="work_id", referencedColumnName="work_id", nullable=false, insertable=false, updatable=false)
	public DelProductWork getDelProductWork() {
		return delProductWork;
	}
	
	public void setDelProductWork(DelProductWork delProductWork) {
		this.delProductWork = delProductWork;
	}
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="workWork", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=true)
	@OrderBy("any_id asc")
	public List<AnyWorkConfirm> getAnyConfirms() {
		return anyConfirms;
	}

	public void setAnyConfirms(List<AnyWorkConfirm> anyConfirms) {
		this.anyConfirms = anyConfirms;
	}

	@Column(name="calculated_salary")
	public double getCalculatedSalary() {
		return calculatedSalary;
	}

	public void setCalculatedSalary(double calculatedSalary) {
		this.calculatedSalary = calculatedSalary;
	}
	@Column(name="is_calculation_confirmed")
	public int getIsCalculationConfirmed() {
		return isCalculationConfirmed;
	}

	public void setIsCalculationConfirmed(int isCalculationConfirmed) {
		this.isCalculationConfirmed = isCalculationConfirmed;
	}
	@Column(name="unit_calculation_cost")
	public double getUnitCalculationCost() {
		return unitCalculationCost;
	}

	public void setUnitCalculationCost(double unitCalculationCost) {
		this.unitCalculationCost = unitCalculationCost;
	}
	
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="calc_id", referencedColumnName="calculation_id", nullable=false, insertable=false, updatable=false)
	public UserSalaryCalculation getUserSalaryCalculation() {
		return userSalaryCalculation;
	}

	public void setUserSalaryCalculation(UserSalaryCalculation userSalaryCalculation) {
		this.userSalaryCalculation = userSalaryCalculation;
	}
	@Column(name="calc_id")
	public String getCalcId() {
		return calcId;
	}

	public void setCalcId(String calcId) {
		this.calcId = calcId;
	}
	

}
