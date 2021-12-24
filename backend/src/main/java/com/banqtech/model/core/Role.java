package com.banqtech.model.core;
import java.util.ArrayList;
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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "banqtechcore_role")
@JsonIgnoreProperties({ "vmenus","vusers"})
public class Role {
    private Long id;
    private String name=null;
    private List<RoleMenuRel> vmenus=new ArrayList<RoleMenuRel>();
    private List<UserRoleRel> vusers = new ArrayList<UserRoleRel>();
    private String defination = null;


    public Role() {
    	
    }

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Role(String name) {
        this.name = name;
    }
    @Column(name="name")
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }



    @OneToMany(fetch=FetchType.LAZY, mappedBy="role", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
   
    public List<UserRoleRel> getVusers() {
        return vusers;
    }

    public void setVusers(List<UserRoleRel> vusers) {
        this.vusers = vusers;
    }
    @OneToMany(fetch=FetchType.LAZY, mappedBy="role", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")

    public List<RoleMenuRel> getVmenus() {
        return vmenus;
    }

    public void setVmenus(List<RoleMenuRel> vmenus) {
        this.vmenus = vmenus;
    }

    @Column(name="defination")
	public String getDefination() {
		return defination;
	}

	public void setDefination(String defination) {
		this.defination = defination;
	}   
}
