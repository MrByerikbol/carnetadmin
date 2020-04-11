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
@Table(name = "bay_pvh_user_rel")
public class DelProductDetailUserRel {
	private long pvhUserRelId ;
	private Date createdDate;
	private Date modiDate;
	private DelProductDetail productDetail;
	private String detailId ;
	private String userId ;
	private User user;
	private int isConfirmed ;
	private int donePvhCount ;
	private int confirmedDonePvhCount;
	private int isActive ;
	private List<DelProductDetailUserRelConfirm> confirms;
	private List<AnyWorkConfirm> anyConfirms;
	
	private int isCalculationConfirmed;
	private double unitCalculationCost;
	private double calculatedSalary;
	private UserSalaryCalculation userSalaryCalculation;
	private String calcId;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="pvh_user_rel_id")
	public long getPvhUserRelId() {
		return pvhUserRelId;
	}
	public void setPvhUserRelId(long pvhUserRelId) {
		this.pvhUserRelId = pvhUserRelId;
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
	@Column(name="detail_id")
	public String getDetailId() {
		return detailId;
	}
	public void setDetailId(String detailId) {
		this.detailId = detailId;
	}
	@Column(name="user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@Column(name="is_confirmed")
	public int getIsConfirmed() {
		return isConfirmed;
	}
	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	@Column(name="done_pvh_count")
	public int getDonePvhCount() {
		return donePvhCount;
	}
	public void setDonePvhCount(int donePvhCount) {
		this.donePvhCount = donePvhCount;
	}
	@Column(name="confirmed_done_pvh_count")
	public int getConfirmedDonePvhCount() {
		return confirmedDonePvhCount;
	}
	public void setConfirmedDonePvhCount(int confirmedDonePvhCount) {
		this.confirmedDonePvhCount = confirmedDonePvhCount;
	}
	@Column(name="is_active")
	public int getIsActive() {
		return isActive;
	}
	public void setIsActive(int isActive) {
		this.isActive = isActive;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="detail_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DelProductDetail getProductDetail() {
		return productDetail;
	}
	public void setProductDetail(DelProductDetail productDetail) {
		this.productDetail = productDetail;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="productDetailUserRel", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=true)
	@OrderBy("pvh_user_rel_id asc")
	public List<DelProductDetailUserRelConfirm> getConfirms() {
		return confirms;
	}
	public void setConfirms(List<DelProductDetailUserRelConfirm> confirms) {
		this.confirms = confirms;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="pvhWork", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=true)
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
