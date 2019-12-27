package com.banqtech.dto.core;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class DynamicRowMapper implements RowMapper{
	
	public DynamicRowMapper() {
		
	}
	
	public DynamicRowMapper mapRow(ResultSet rs, int rowNum) throws SQLException {
        //Employee emp = new Employee();
        
//        emp.setId(rs.getInt("EMPLOYEE_ID"));
//        emp.setName(rs.getString("EMPLOYEE_FULLNAME"));
//        emp.setDesignation(rs.getString("EMPLOYEE_DESIGNATION"));
//        emp.setSalary(rs.getInt("EMPLOYEE_SALARY"));
        
 
        return null;
    }
}
