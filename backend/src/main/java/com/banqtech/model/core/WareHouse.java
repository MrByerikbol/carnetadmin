package com.banqtech.model.core;

import java.io.Serializable;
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
@Entity
@Table(name = "del_warehouse")
public class WareHouse implements Serializable{
	long id ;
	String wareHouseName ;
	List<WareHouseProductRel> vProducts;
	List<WareHouseProductOutRel> vOutProducts;
	List<WareHouseProductStaticRel> vStaticProducts;
	
	
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	@Column(name="warehouse_name")
	public String getWareHouseName() {
		return wareHouseName;
	}
	public void setWareHouseName(String wareHouseName) {
		this.wareHouseName = wareHouseName;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="wareHouse", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<WareHouseProductRel> getvProducts() {
		return vProducts;
	}
	public void setvProducts(List<WareHouseProductRel> vProducts) {
		this.vProducts = vProducts;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="wareHouse", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<WareHouseProductOutRel> getvOutProducts() {
		return vOutProducts;
	}
	public void setvOutProducts(List<WareHouseProductOutRel> vOutProducts) {
		this.vOutProducts = vOutProducts;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="wareHouse", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<WareHouseProductStaticRel> getvStaticProducts() {
		return vStaticProducts;
	}
	public void setvStaticProducts(List<WareHouseProductStaticRel> vStaticProducts) {
		this.vStaticProducts = vStaticProducts;
	}
	
	
}
