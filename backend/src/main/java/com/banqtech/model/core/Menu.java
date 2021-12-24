package com.banqtech.model.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "banqtechcore_menu")
@JsonIgnoreProperties({ "parent","vroles","parent_id","datecreated","datecreated","listquery","datemodified",
	"createduser_id","isbadge","iswrapper","handler","hibernateLazyInitializer"})
public class Menu implements Serializable{

    private  String listquery =
    		" select "
    		+ "name as name , "
    		+ "url as url ,"
    		+ "icon as icon from banqtechcore_menu where name is not null ";
    
	
    private Long id ;
    private String name=null;
    private String url = null;
    private String icon = null;
    private Menu parent ;
    private List<Menu> children = new ArrayList<Menu>();
    private List<RoleMenuRel> vroles = new ArrayList<RoleMenuRel>();
    private String parent_id = null;

    /*main fields*/
    private String datecreated;
    private String datemodified;
    private String createduser_id;
    /*for styling*/
    
    private int isbadge=0;
    private int title=0;
    /*end styling*/
    MenuBadge badge;
    
    public Menu(){

    }
    
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    
   
    @Column(name = "isbadge")
    public int getIsbadge() {
        return isbadge;
    }
    public void setIsbadge(int isbadge) {
        this.isbadge = isbadge;
    }

    @OneToOne(fetch = FetchType.LAZY, cascade =  CascadeType.ALL, mappedBy = "menu")
    public MenuBadge getBadge() {
        return badge;
    }
    public void setBadge(MenuBadge badge) {
        this.badge = badge;
    }

    @Column(name = "title")
    public int getTitle() {
        return title;
    }
    public void setTitle(int title) {
        this.title = title;
    }
    
    @Column(name = "name")
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "url")
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

    @Column(name = "icon")
    public String getIcon() {
        return icon;
    }
    public void setIcon(String icon) {
        this.icon = icon;
    }

    @OneToMany(fetch=FetchType.LAZY, mappedBy="menu", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
    
    public List<RoleMenuRel> getVroles() {
        return vroles;
    }
	public void setVroles(List<RoleMenuRel> vroles) {
        this.vroles = vroles;
    }
	
	@Column(name = "datecreated")
    public String getDatecreated() {
        return datecreated;
    }
    public void setDatecreated(String datecreated) {
        this.datecreated = datecreated;
    }

    @Column(name = "datemodified")
    public String getDatemodified() {
        return datemodified;
    }
    public void setDatemodified(String datemodified) {
        this.datemodified = datemodified;
    }

    @Column(name = "createduser_id")
    public String getCreateduser_id() {
        return createduser_id;
    }
    public void setCreateduser_id(String createduser_id) {
        this.createduser_id = createduser_id;
    }

    @OneToMany(fetch=FetchType.LAZY, mappedBy="parent", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
   
    public List<Menu> getChildren() {
        return children;
    }
    public void setChildren(List<Menu> children) {
        this.children = children;
    }

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="parent_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
   
    public Menu getParent() {
        return parent;
    }
    public void setParent(Menu parent) {
        this.parent = parent;
    }
    
    @Column(name = "parent_id")
    public String getParent_id() {
        return parent_id;
    }
    public void setParent_id(String parent_id) {
        this.parent_id = parent_id;
    }
   
    @Transient
	public String getListquery() {
		return listquery;
	}

	public void setListquery(String listquery) {
		this.listquery = listquery;
	}
    
    

    
    
}
