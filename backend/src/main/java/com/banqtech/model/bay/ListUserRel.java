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

import com.banqtech.model.core.DeliveryProductRel;
import com.banqtech.model.core.User;

@Entity
@Table(name = "bay_list_user_rel")
public class ListUserRel {
	private long relId ;
	private Date createdDate ;
	private Date modiDate ;
	private User user ;
	private String userId ;
	private DeliveryProductRel delProduct;
	private String delProductId;
	private int doneCount ;
	private int isConfirmed;
	private List<ListUserRelConfirm> confirms ;
	private List<AnyWorkConfirm> anyConfirms ;
	
	
	private double calculatedSalary;
	private int isCalculationConfirmed;
	private double unitCalculationCost;
	private UserSalaryCalculation userSalaryCalculation;
	private String calcId;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="rel_id")
	public long getRelId() {
		return relId;
	}
	public void setRelId(long relId) {
		this.relId = relId;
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
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="del_product_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProductRel getDelProduct() {
		return delProduct;
	}
	public void setDelProduct(DeliveryProductRel delProduct) {
		this.delProduct = delProduct;
	}
	@Column(name="del_product_id")
	public String getDelProductId() {
		return delProductId;
	}
	public void setDelProductId(String delProductId) {
		this.delProductId = delProductId;
	}
	@Column(name="done_count")
	public int getDoneCount() {
		return doneCount;
	}
	public void setDoneCount(int doneCount) {
		this.doneCount = doneCount;
	}
	@Column(name="is_confirmed")
	public int getIsConfirmed() {
		return isConfirmed;
	}
	public void setIsConfirmed(int isConfirmed) {
		this.isConfirmed = isConfirmed;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="listUserRel", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=true)
	@OrderBy("confirm_id asc")
	public List<ListUserRelConfirm> getConfirms() {
		return confirms;
	}
	public void setConfirms(List<ListUserRelConfirm> confirms) {
		this.confirms = confirms;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="listWork", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=true)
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
