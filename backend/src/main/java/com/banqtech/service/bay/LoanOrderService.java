package com.banqtech.service.bay;
import java.util.List;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.service.core.BanqtechCoreService;

@Service
public class LoanOrderService {
	@Autowired
	BanqtechCoreService banqtechCoreService;
	@Autowired
	public NamedParameterJdbcTemplate namedJdbcTemplate;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public boolean saveOrUpdateOrderLoan(String loanJson) {
		try {
			System.out.println("==order loan register service started==");
			JSONObject obj = new JSONObject(loanJson);
			long loanId = obj.getLong("loanId");
			long userId = obj.getLong("userId");
			double takenLoanByCard = obj.getDouble("takenLoanByCard");
			double takenLoanByCash = obj.getDouble("takenLoanByCash");
			String loanDesc = obj.getString("loanDesc");
			if(loanId==0) {
				//String.valueOf(userId),loan, null,loanDescription
				String insertOrderLoanQuery
					= "insert into "
						+ "bay_order_loan"
						+ "(user_id,"
						+ "taken_loan_by_card,"
						+ "taken_loan_by_cash,"
						+ "loan,"
						+ "loan_desc)"
						+ " values ( "
							+ ":userId,"
							+ ":takenLoanByCard,"
							+ ":takenLoanByCash,"
							+ ":loan,"
							+ ":loanDesc "
						+ ")";
				SqlParameterSource sqlParams = new MapSqlParameterSource()
				.addValue("userId",userId)
				.addValue("takenLoanByCard",takenLoanByCard)
				.addValue("takenLoanByCash",takenLoanByCash)
				.addValue("loan",takenLoanByCard+takenLoanByCash)
				.addValue("loanDesc",loanDesc);
				
				namedJdbcTemplate.update(insertOrderLoanQuery,sqlParams);
			}
			else {
				String updateQuery  = " update bay_order_loan "
						+ "	set user_id=? ,"
						+ "	taken_loan_by_card=? ,"
						+ "	taken_loan_by_cash=? ,"
						+ "	loan=? ,"
						+ "	loan_desc=? where loan_id=?";
				jdbcTemplate.update(updateQuery,new Object[] {userId,takenLoanByCard,takenLoanByCash,
						(takenLoanByCash+takenLoanByCard),loanDesc,loanId});
				
			}
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	public GridDataDTO getOrderLoanList(String ctx){
		try {
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 
			 String filter=ctxObj.getString("filter");
			 String filterQuery = null;
			 
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " where "
				 		+ " UPPER(u.firstname) like UPPER('%"+filter+"%') or"
				 		+ " UPPER(u.phonenumber) like UPPER('%"+filter+"%') or"
				 		+ " UPPER(u.lastname) like UPPER('%"+filter+"%') ";
				 
			 }
			 
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select\r\n" +
					"l.loan_id as loanId, \r\n" +
			 		"l.loan as loan, \r\n" + 
			 		"l.taken_loan_by_card as takenLoanByCard, \r\n" + 
			 		"l.taken_loan_by_cash as takenLoanByCash, \r\n" + 
			 		"l.loan_desc as loanDesc,\r\n" + 
			 		"date_format(l.created_date,'%Y-%m-%d %H:%i') as createdDate,\r\n" + 
			 		"u.firstname as firstName , \r\n" + 
			 		"u.phonenumber as phoneNumber , \r\n" + 
			 		"u.lastname as lastName \r\n" + 
			 		"from bay_order_loan l left join banqtechcore_user u on l.user_id=u.id\r\n" ;
			 
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			String dateQuery=null;
			if(!beginDate.trim().isEmpty()) {
				String dateRange = null;
				if(filterQuery!=null) {
					dateRange = endDate.isEmpty() ?
								"and date(l.created_date) ='"+beginDate+"'" :
								"and date(l.created_date) >='"+beginDate+"' and  date(l.created_date) <= '"+endDate+"'";
				}
				else {
					dateRange = endDate.isEmpty() ?
							" where date(l.created_date) ='"+beginDate+"'" :
							" where date(l.created_date) >='"+beginDate+"' and  date(l.created_date) <= '"+endDate+"'";
				}
				dateQuery = dateRange;
			}
			if(dateQuery!=null) {
				query = query + dateQuery;
			}
			String groupQuery = " group by u.id ";
			String orderQuery = "  order by l.loan ";
			query = query+ groupQuery + orderQuery;
			String recordQuery = query+" limit ? , ?"; 	
			//System.out.println(recordQuery);
			List resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			String countQuery = "select count(*) from ("+query+") t";
			long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			return new GridDataDTO(resultList,recordCount);
			 
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
}
