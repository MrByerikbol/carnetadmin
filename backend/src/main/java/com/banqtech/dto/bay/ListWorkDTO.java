package com.banqtech.dto.bay;

import java.io.Serializable;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.banqtech.model.bay.DelProductWork;
/**
 * @Author Byerikbol Timur 
 * list zushed hiih ajiliin object ene object n zuseltiin huls avah esehees hamaaraad baij bolno esvel baihgui
 * baij bolno
 * @since 2020 02 06 Baybesik
 */
public class ListWorkDTO implements Serializable{
	private long workId ;
	private long relId ;
	private long listWorkPriceId;
	private int workCount;
	private double totalWorkPrice;
	private int doneWorkCount ;
	private int workStatus;
	private String workName;
	
	//ene ajliig avsan humuus
	List<ListUserDTO> listUsers;
	//nevtersen hereglegchiin batlah shaardlagatai humuus
	List<ListUserDTO> myConfirmations;
	//nevtersen hereglegchiin uildeliig batlah yostoi humuus
	List<ListUserDTO> myJudges;
	private int myUnconfirmedCount ;
	private static Logger logger = LogManager.getLogger(ListWorkDTO.class);
	public ListWorkDTO() {}
	public ListWorkDTO(long workId, long relId, long listWorkPriceId, int workCount, double totalWorkPrice) {
		super();
		this.workId = workId;
		this.relId = relId;
		this.listWorkPriceId = listWorkPriceId;
		this.workCount = workCount;
		this.totalWorkPrice = totalWorkPrice;
	}
	public ListWorkDTO(DelProductWork delProductWork) {
		logger.info("list zuseltiin hulsnii dto objectiin baiguulagch duudagdaj bna ");
		this.workId=delProductWork.getWorkId();
		if(delProductWork.getRelId()!=null)
			this.relId=Long.valueOf(delProductWork.getRelId());
		if(delProductWork.getListWorkPriceId()!=null)
			this.listWorkPriceId=Long.valueOf(delProductWork.getListWorkPriceId());
		this.workCount=delProductWork.getWorkCount();
		this.totalWorkPrice=delProductWork.getTotalWorkPrice();
		
	}
	
	public long getWorkId() {
		return workId;
	}
	public void setWorkId(long workId) {
		this.workId = workId;
	}
	public long getRelId() {
		return relId;
	}
	public void setRelId(long relId) {
		this.relId = relId;
	}
	public long getListWorkPriceId() {
		return listWorkPriceId;
	}
	public void setListWorkPriceId(long listWorkPriceId) {
		this.listWorkPriceId = listWorkPriceId;
	}
	public int getWorkCount() {
		return workCount;
	}
	public void setWorkCount(int workCount) {
		this.workCount = workCount;
	}
	public double getTotalWorkPrice() {
		return totalWorkPrice;
	}
	public void setTotalWorkPrice(double totalWorkPrice) {
		this.totalWorkPrice = totalWorkPrice;
	}
	
	public int getDoneWorkCount() {
		return doneWorkCount;
	}
	public void setDoneWorkCount(int doneWorkCount) {
		this.doneWorkCount = doneWorkCount;
	}
	public static Logger getLogger() {
		return logger;
	}
	public static void setLogger(Logger logger) {
		ListWorkDTO.logger = logger;
	}
	public int getWorkStatus() {
		return workStatus;
	}
	public void setWorkStatus(int workStatus) {
		this.workStatus = workStatus;
	}
	public List<ListUserDTO> getListUsers() {
		return listUsers;
	}
	public void setListUsers(List<ListUserDTO> listUsers) {
		this.listUsers = listUsers;
	}
	public List<ListUserDTO> getMyConfirmations() {
		return myConfirmations;
	}
	public void setMyConfirmations(List<ListUserDTO> myConfirmations) {
		this.myConfirmations = myConfirmations;
	}
	public List<ListUserDTO> getMyJudges() {
		return myJudges;
	}
	public void setMyJudges(List<ListUserDTO> myJudges) {
		this.myJudges = myJudges;
	}
	public String getWorkName() {
		return workName;
	}
	public void setWorkName(String workName) {
		this.workName = workName;
	}
	public int getMyUnconfirmedCount() {
		return myUnconfirmedCount;
	}
	public void setMyUnconfirmedCount(int myUnconfirmedCount) {
		this.myUnconfirmedCount = myUnconfirmedCount;
	}
	
	
}
