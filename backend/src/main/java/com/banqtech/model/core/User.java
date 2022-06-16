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
@Table(name = "umscore_user")
public class User {
    private Long id;
    private String username=null;
    private String password=null;
    private List<UserRoleRel> vroles = new ArrayList<UserRoleRel>();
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
    private int userType;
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
    @OneToMany(fetch=FetchType.LAZY, mappedBy="user", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
    public List<UserRoleRel> getVroles() {
        return vroles;
    }
    public void setVroles(List<UserRoleRel> vroles) {
        this.vroles = vroles;
    }
	@Column(name="phonenumber")
	public String getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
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
	@Column(name="sys_user_type")
	public int getUserType() {
		return userType;
	}
	public void setUserType(int userType) {
		this.userType = userType;
	}
}
