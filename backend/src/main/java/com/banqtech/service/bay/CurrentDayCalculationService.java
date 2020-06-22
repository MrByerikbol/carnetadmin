package com.banqtech.service.bay;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class CurrentDayCalculationService {
	@Autowired
	JdbcTemplate jdbcTemplate;
	public Map<String,Object> getCurrentDayCalculationInfo(String tableName ,String operationType, String beginDate ,String endDate){
		try {
			String sumQuery=null;
			if("kusok".equals(operationType)) {
				 sumQuery= " select"
						+ " sum(taken_cost_by_card) as sumByCard ,\r\n"
						+ " sum(taken_cost_by_cash) as sumByCash, \r\n"
						+ " sum(total_kusok_price-(taken_cost_by_card+taken_cost_by_cash)) as sumLoan \r\n"
						
						+ " from "+tableName+" where \r\n"
						+ " date(created_date)>=? and date(created_date)<=?  ";
			}
			if("delivery".equals(operationType)) {
				 sumQuery= " select"
						+ " sum(taken_cost_by_card) as sumByCard ,\r\n"
						+ " sum(taken_cost_by_cash) as sumByCash, \r\n"
						+ " sum(total_cost-(taken_cost_by_card+taken_cost_by_cash)) as sumLoan \r\n"
						
						+ " from "+tableName+" where \r\n"
						+ " date(created_date)>=? and date(created_date)<=?  ";
			}
			if("loan".equals(operationType)) {
				 sumQuery= " select"
						+ " sum(taken_loan_by_card) as sumByCard ,\r\n"
						+ " sum(taken_loan_by_cash) as sumByCash, \r\n"
						+ " 0 as sumLoan \r\n"
						
						+ " from "+tableName+" where \r\n"
						+ " date(created_date)>=? and date(created_date)<=?  ";
			}
			return jdbcTemplate.queryForMap(sumQuery,new Object[] {beginDate,endDate});
					
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
