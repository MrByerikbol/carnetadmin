package com.banqtech.model.bay;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.banqtech.model.core.DeliveryProductRel;

@Entity
@Table(name = "bay_delproduct_rel_work")
public class DelProductWork {
	private long workId ;
	private String relId ;
	private String listWorkPriceId;
	private int workCount;
	private double totalWorkPrice;
	private double workPrice;
	private int doneWorkCount ;
	private int workStatus; 
	
	DeliveryProductRel delProduct;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="work_id")
	public long getWorkId() {
		return workId;
	}
	public void setWorkId(long workId) {
		this.workId = workId;
	}
	
	@Column(name="list_work_price_id")
	public String getListWorkPriceId() {
		return listWorkPriceId;
	}
	public void setListWorkPriceId(String listWorkPriceId) {
		this.listWorkPriceId = listWorkPriceId;
	}
	@Column(name="work_count")
	public int getWorkCount() {
		return workCount;
	}
	public void setWorkCount(int workCount) {
		this.workCount = workCount;
	}
	
	@Column(name="total_work_price")
	public double getTotalWorkPrice() {
		return totalWorkPrice;
	}
	public void setTotalWorkPrice(double totalWorkPrice) {
		this.totalWorkPrice = totalWorkPrice;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="rel_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public DeliveryProductRel getDelProduct() {
		return delProduct;
	}
	public void setDelProduct(DeliveryProductRel delProduct) {
		this.delProduct = delProduct;
	}
	@Column(name="rel_id")
	public String getRelId() {
		return relId;
	}
	public void setRelId(String relId) {
		this.relId = relId;
	}
	@Column(name="work_price")
	public double getWorkPrice() {
		return workPrice;
	}
	public void setWorkPrice(double workPrice) {
		this.workPrice = workPrice;
	}
	@Column(name="done_work_count")
	public int getDoneWorkCount() {
		return doneWorkCount;
	}
	public void setDoneWorkCount(int doneWorkCount) {
		this.doneWorkCount = doneWorkCount;
	}
	@Column(name="work_status")
	public int getWorkStatus() {
		return workStatus;
	}
	public void setWorkStatus(int workStatus) {
		this.workStatus = workStatus;
	}
	
}
