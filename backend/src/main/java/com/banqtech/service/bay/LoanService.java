package com.banqtech.service.bay;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.dto.bay.UserLoanDTO;
import com.banqtech.model.bay.UserLoan;
import com.banqtech.model.bay.UserLoanOut;
import com.banqtech.service.core.BanqtechCoreService;

@Service
@Transactional
public class LoanService {
	@Autowired
	BanqtechCoreService coreService;
	private static Logger logger = LogManager.getLogger(WareHouseService.class);
	
	/**
	 * @author Byerikbol.T
	 * tuhain zahialga ugch baigaa hereglegchid zeel uguh bolojmtoi esehiig shalgah service
	 * @param userId zeel avah gj baigaa hereglegchiin id
	 * @param loan avah gj bui zeel
	  
	 * @return herev aldaa uusvlee shuud false , 
	 * hereglegchiin zeeliin hemjeetei tentseh esvel baga bol true busad tohioldold false butsaana 
	 */
	public UserLoanDTO isUserPossibleToBorrow(long userId , double loan) {
		JSONObject resultJSON = new JSONObject();
		try {
			
			String singleFieldQuery ="select loan_limit from banqtechcore_user where id = ?";
			//eronhii zeeleh hemjee yum
			double loanLimit = Double.parseDouble(coreService.getCurrentFieldQuery(singleFieldQuery, new Object[] {userId}));
			//odoogiin bdlaarhi zeeliin hemjee
			String singleFieldLoanBalanceQuery ="select loan_balance from banqtechcore_user where id = ?";
			double loanBalance = Double.parseDouble(coreService.getCurrentFieldQuery(singleFieldLoanBalanceQuery, new Object[] {userId}));
			
			
			if(loanBalance>=loanLimit) {
				return new UserLoanDTO(false,loanLimit,loan,loanBalance,0);
			}
			else { // ern zeel avah bolomjtoi nuhtsul
				double possibleLoan = loanLimit-loanBalance;
				if(possibleLoan>=loan ) {//ymarch asuudalgui zeel garna
					return new UserLoanDTO(true,loanLimit,loan,loanBalance,possibleLoan);
				}
				else { // zeel avah bolomjtoi hediich hussen hemjeegeere zeel avch chadahgui
					return new UserLoanDTO(false,loanLimit,loan,loanBalance,possibleLoan);
				}
			}
		}
		catch(Exception e) {
			logger.error("zeel uguh bolomjtoi hereglegch esehiin shalgah uyed aldaa garlaa!!!");
			return null;
		}
	}
	
	/**
	 * @author Byerikbol.T
	 * tuhain hereglegchid zeel burtgeh
	 * @param userId zeel avch bui hereglegchiin id
	 * @param loan avch bui zeeliin hemjee
	 * @return tuhain hereglegchiin zeeliig burtgej true butsaana herev aldaa uusvel false butsaana
	 */
	@Transactional
	public boolean addLoanToCurrentUser (String userId , 
			double loan,String delId , String description) {
		
		try {
			UserLoan newUserLoan = new UserLoan();
			newUserLoan.setDelId(delId);
			newUserLoan.setDescription(description);
			newUserLoan.setLoanAcceptUserId(String.valueOf(coreService.getLoginedUser().getId()));
			newUserLoan.setLoanPrice(loan);
			newUserLoan.setUserId(userId);
			coreService.saveObject(newUserLoan);
			
			//update the user loanLastBalance 
			double currentBalance = 0;
			String gettingCurrentBalanceQuery = "select loan_balance from banqtechcore_user where id=?";
			currentBalance = Double.parseDouble(
					coreService.getCurrentFieldQuery(gettingCurrentBalanceQuery, new Object[] {userId}).toString());
			
			double updatedValue = currentBalance-loan;
			
			String updateQuery = "update banqtechcore_user set loan_balance set loan_balance = ? ";
			coreService.updateRecord(updateQuery, new Object[] {updatedValue});
			
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("zeel burtgehed aldaa uuslee "+ e.getMessage());
			return false;
		}
	
	}
	/**
	 * @author Byerikbol.T
	 * tuhain hereglegch zeel tuluh function 
	 * @param userId zeel tulj bui hereglegchiin id
	 * @param loan tulj bui zeeliin hemjee
	 * @return zeel amjilttai tulugduvel true butsaana herev aldaa uusvel false butsaana
	 */
	public boolean payLoan (String userId , 
			double loan,String delId , String description) {
		
		try {
			UserLoanOut newUserOutLoan = new UserLoanOut();
			newUserOutLoan.setDelId(delId);
			newUserOutLoan.setDescription(description);
			newUserOutLoan.setLoanAcceptUserId(String.valueOf(coreService.getLoginedUser().getId()));
			newUserOutLoan.setLoanPrice(loan);
			newUserOutLoan.setUserId(userId);
			coreService.saveObject(newUserOutLoan);
			
			this.updateUserUserLoanBalance("out",userId,loan);
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.error("zeel burtgehed aldaa uuslee "+ e.getMessage());
			return false;
		}
	
	}
	/***
	 * @author Byerikbol.T
	 * hereglegchiin zeeliin etseiin uldegdeliig update hiih herev zeel nemj avch bval nemne , 
	 * zeel tulj baival zeeliin uldegdelees hasalt hiine  
	 * @param type zeel tulj baigaa esvel avch bgaag ylgah flug "in" bol zeel avch bgaa "out" bol zeel tulj baigaa 
	 * @param userId zeel tulj , esvel avch baigaa hereglegchiin id
	 * @param newLoanValue tulult esvel avaltiin hemjee
	 */
	public void updateUserUserLoanBalance(String type, String userId , double newLoanValue) {
		
		try {
			double currentBalance = 0;
			String gettingCurrentBalanceQuery = "select loan_balance from banqtechcore_user where id=?";
			currentBalance = Double.parseDouble(
					coreService.getCurrentFieldQuery(gettingCurrentBalanceQuery, new Object[] {userId}).toString());
			
			double updatedValue = "in".equals(type) ? currentBalance+newLoanValue : currentBalance-newLoanValue;
			
			String updateQuery = "update banqtechcore_user set loan_balance set loan_balance = ? ";
			coreService.updateRecord(updateQuery, new Object[] {updatedValue});
		} 
		catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			logger.error("zeeliin etsesiin uldegdeliig bodoh uyed aldaa garlaa "+e.getMessage());
		}
	}
	
	
}
