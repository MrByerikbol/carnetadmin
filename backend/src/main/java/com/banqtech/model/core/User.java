package com.banqtech.model.core;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.banqtech.model.bay.AnyWorkConfirm;
import com.banqtech.model.bay.AnyWorkPeriod;
import com.banqtech.model.bay.DelProductDetailUserRel;
import com.banqtech.model.bay.DelProductDetailUserRelConfirm;
import com.banqtech.model.bay.DelProductWorkUserRel;
import com.banqtech.model.bay.DelProductWorkUserRelConfirm;
import com.banqtech.model.bay.DeliveryWaiting;
import com.banqtech.model.bay.ListUserRel;
import com.banqtech.model.bay.PvhKusok;
import com.banqtech.model.bay.UserLoan;
import com.banqtech.model.bay.UserSalaryCalculation;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "banqtechcore_user")
public class User {

    private Long id;
    private String username=null;
    private String password=null;
    private List<UserRoleRel> vroles = new ArrayList<UserRoleRel>();
    
    private String customerId = null;  
    private String majorid =  null;
    private String phonenumber = null;
    /*main fields*/
    private Date datecreated;
    private Date datemodified;
    private String createduser_id;
    private String branchid =null;    
    private String lastName = null;
    private String firstName = null;
    private String email = null;
    private String imagepath = null;
    private int isMailSent=0;

    private List<SDelivery> deliveries;
    private List<SDelivery> rdeliveries;
    private List<DeliveryCalculation> deliveryCalculations;
    private List<DeliveryWaiting> waitings;
    //for the baybesik system
    private List<UserLoan> userLoans ;
    private double loanLimit;
    private double loanBalance;
    private Date lastLoanPaidDate;
    private Date lastLoanTakeDate;
    private int userType;
    private List<PvhKusok> pvhKusoks;
    private List<ListUserRel> vLists;
    private List<DelProductWorkUserRel> vWorks;
    private List<DelProductWorkUserRelConfirm> vWorkConfirmers;
    private List<DelProductDetailUserRel> vProductDetails;
    private List<DelProductDetailUserRelConfirm> vProductDetailConfirmers;
    private List<AnyWorkPeriod> anyWorkPeriods;
    
    private List<UserSalaryCalculation> salaries;
    private List<AnyWorkConfirm> anyWorkConfirms;
    private List<DeliveryProduct> products ;
    private String shortIntroduction ;
    
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Column(name="password")
    @JsonIgnore
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    @CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
    @Column(name="datecreated")
    public Date getDatecreated() {
        return datecreated;
    }

    public void setDatecreated(Date datecreated) {
        this.datecreated = datecreated;
    }
    @UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
    @Column(name="datemodified")
    public Date getDatemodified() {
        return datemodified;
    }

    public void setDatemodified(Date datemodified) {
        this.datemodified = datemodified;
    }
    
    @Column(name="createduser_id")
    public String getCreateduser_id() {
        return createduser_id;
    }

    public void setCreateduser_id(String createduser_id) {
        this.createduser_id = createduser_id;
    }

    @OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
    public List<UserRoleRel> getVroles() {
        return vroles;
    }

    public void setVroles(List<UserRoleRel> vroles) {
        this.vroles = vroles;
    }
    
    
    @OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<PvhKusok> getPvhKusoks() {
		return pvhKusoks;
	}
	public void setPvhKusoks(List<PvhKusok> pvhKusoks) {
		this.pvhKusoks = pvhKusoks;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("waiting_id asc")
	public List<DeliveryWaiting> getWaitings() {
		return waitings;
	}
	public void setWaitings(List<DeliveryWaiting> waitings) {
		this.waitings = waitings;
	}
	@Column(name="majorid")
	public String getMajorid() {
		return majorid;
	}
	public void setMajorid(String majorid) {
		this.majorid = majorid;
	}
	@Column(name="phonenumber")
	public String getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}
	
	@Column(name="branchid")
	public String getBranchid() {
		return branchid;
	}
	public void setBranchid(String branchid) {
		this.branchid = branchid;
	}
	

	@Column(name="lastname")
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	@Column(name="firstname")
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	@Column(name="email")
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Column(name="image_path")
	public String getImagepath() {
		return imagepath;
	}
	public void setImagepath(String imagepath) {
		this.imagepath = imagepath;
	}
	
	@Transient
	public int getIsMailSent() {
		return isMailSent;
	}
	public void setIsMailSent(int isMailSent) {
		this.isMailSent = isMailSent;
	}
	

	
	@Column(name="customer_id")
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<SDelivery> getDeliveries() {
		return deliveries;
	}
	public void setDeliveries(List<SDelivery> deliveries) {
		this.deliveries = deliveries;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="rUser", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<SDelivery> getRdeliveries() {
		return rdeliveries;
	}
	public void setRdeliveries(List<SDelivery> rdeliveries) {
		this.rdeliveries = rdeliveries;
	}
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DeliveryCalculation> getDeliveryCalculations() {
		return deliveryCalculations;
	}
	public void setDeliveryCalculations(List<DeliveryCalculation> deliveryCalculations) {
		this.deliveryCalculations = deliveryCalculations;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<UserLoan> getUserLoans() {
		return userLoans;
	}
	public void setUserLoans(List<UserLoan> userLoans) {
		this.userLoans = userLoans;
	}
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("rel_id asc")
	public List<ListUserRel> getvLists() {
		return vLists;
	}
	public void setvLists(List<ListUserRel> vLists) {
		this.vLists = vLists;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("work_confirm_id asc")
	public List<DelProductWorkUserRelConfirm> getvWorkConfirmers() {
		return vWorkConfirmers;
	}
	public void setvWorkConfirmers(List<DelProductWorkUserRelConfirm> vWorkConfirmers) {
		this.vWorkConfirmers = vWorkConfirmers;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("rel_id asc")
	public List<DelProductWorkUserRel> getvWorks() {
		return vWorks;
	}
	public void setvWorks(List<DelProductWorkUserRel> vWorks) {
		this.vWorks = vWorks;
	}
	
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("rel_id asc")
	public List<AnyWorkPeriod> getAnyWorkPeriods() {
		return anyWorkPeriods;
	}
	public void setAnyWorkPeriods(List<AnyWorkPeriod> anyWorkPeriods) {
		this.anyWorkPeriods = anyWorkPeriods;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("calculation_id asc")
	public List<UserSalaryCalculation> getSalaries() {
		return salaries;
	}
	public void setSalaries(List<UserSalaryCalculation> salaries) {
		this.salaries = salaries;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("pvh_user_rel_id asc")
	public List<DelProductDetailUserRel> getvProductDetails() {
		return vProductDetails;
	}
	public void setvProductDetails(List<DelProductDetailUserRel> vProductDetails) {
		this.vProductDetails = vProductDetails;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("pvh_confirm_id asc")
	public List<DelProductDetailUserRelConfirm> getvProductDetailConfirmers() {
		return vProductDetailConfirmers;
	}
	public void setvProductDetailConfirmers(List<DelProductDetailUserRelConfirm> vProductDetailConfirmers) {
		this.vProductDetailConfirmers = vProductDetailConfirmers;
	}
	
	
	
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("any_id asc")
	public List<AnyWorkConfirm> getAnyWorkConfirms() {
		return anyWorkConfirms;
	}
	public void setAnyWorkConfirms(List<AnyWorkConfirm> anyWorkConfirms) {
		this.anyWorkConfirms = anyWorkConfirms;
	}
	@Column(name="loan_limit")
	public double getLoanLimit() {
		return loanLimit;
	}
	public void setLoanLimit(double loanLimit) {
		this.loanLimit = loanLimit;
	}
	@Column(name="loan_balance")
	public double getLoanBalance() {
		return loanBalance;
	}
	public void setLoanBalance(double loanBalance) {
		this.loanBalance = loanBalance;
	}
	@Column(name="last_loan_paid_date")
	public Date getLastLoanPaidDate() {
		return lastLoanPaidDate;
	}
	public void setLastLoanPaidDate(Date lastLoanPaidDate) {
		this.lastLoanPaidDate = lastLoanPaidDate;
	}
	@Column(name="last_loan_take_date")
	public Date getLastLoanTakeDate() {
		return lastLoanTakeDate;
	}
	public void setLastLoanTakeDate(Date lastLoanTakeDate) {
		this.lastLoanTakeDate = lastLoanTakeDate;
	}
	@Column(name="user_type")
	public int getUserType() {
		return userType;
	}
	public void setUserType(int userType) {
		this.userType = userType;
	}
	@Column(name="short_introduction")
	public String getShortIntroduction() {
		return shortIntroduction;
	}
	public void setShortIntroduction(String shortIntroduction) {
		this.shortIntroduction = shortIntroduction;
	}
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DeliveryProduct> getProducts() {
		return products;
	}
	public void setProducts(List<DeliveryProduct> products) {
		this.products = products;
	}
	
	
}
