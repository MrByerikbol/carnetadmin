package com.banqtech.model.core;


import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name = "banqtechcore_rolemenurel")
public class RoleMenuRel implements Serializable {

	
	private Long id;
	
    private String menu_id = null;
    private String role_id = null;

    private Role role;
    private Menu menu;

    public RoleMenuRel() {
    	
    }

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    @Column(name = "menu_id")
    public String getMenu_id() {
        return menu_id;
    }

    public void setMenu_id(String menu_id) {
        this.menu_id = menu_id;
    }

    @Column(name = "role_id")
    public String getRole_id() {
        return role_id;
    }

    public void setRole_id(String role_id) {
        this.role_id = role_id;
    }

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="role_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
  
    public Role getRole() {
        return role;
    }


    public void setRole(Role role) {
        this.role = role;
    }

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="menu_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
   
    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
