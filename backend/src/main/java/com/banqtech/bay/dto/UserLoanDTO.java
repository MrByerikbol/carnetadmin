package com.banqtech.bay.dto;

import java.io.Serializable;

public class UserLoanDTO implements Serializable{
	private final boolean result;
	private final double loanLimit;
	private final double loan;
	private final double loanBalance;
	private final double possibleLoan;
	/**
	 * @author Byerikbol Timur
	 * tuhain clientiin zeeliin avah bolomjtoi eseh damjuulah dto
	 * @param result zeel avah bolomjtoi eseh
	 * @param loanLimit tuhain hereglegchiin zeel avah zuvshuurugdsun deed deed hemjee
	 * @param loan husch bui zeeliin hemjee
	 * @param loanBalance umnu n avsan bsan zeeliin hemjee
	 * @param possibleLoan bolomjit zeeliin hemjee
	 * 
	 * @return UserLoanDTO butsaana 
	 */
	public UserLoanDTO(boolean result, double loanLimit, double loan,
				double loanBalance, double possibleLoan) {
		
		this.result = result;
		this.loanLimit = loanLimit;
		this.loan = loan;
		this.loanBalance = loanBalance;
		this.possibleLoan = possibleLoan;
	}
	public boolean isPossible2TakeLoan() {
		return this.result;
	}
	
}
