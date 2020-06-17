package com.banqtech.dto.bay;

public class OrderLoanDTO {
	private long userId;
	private long loanId;
	private double takenLoanByCard;
	private double takenLoanByCash;
	private String loanDesc;
	public long getLoanId() {
		return loanId;
	}
	public void setLoanId(long loanId) {
		this.loanId = loanId;
	}
	public double getTakenLoanByCard() {
		return takenLoanByCard;
	}
	public void setTakenLoanByCard(double takenLoanByCard) {
		this.takenLoanByCard = takenLoanByCard;
	}
	public double getTakenLoanByCash() {
		return takenLoanByCash;
	}
	public void setTakenLoanByCash(double takenLoanByCash) {
		this.takenLoanByCash = takenLoanByCash;
	}
	public String getLoanDesc() {
		return loanDesc;
	}
	public void setLoanDesc(String loanDesc) {
		this.loanDesc = loanDesc;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	
	

}
