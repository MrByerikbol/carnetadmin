package com.banqtech.function.bay;

import org.springframework.jdbc.core.JdbcTemplate;

public class ExtraImpl {
	public static double getSum(String sumQuery,JdbcTemplate jdbcTemplate,
				Sum sum) {
		return sum.getSum(sumQuery, jdbcTemplate);
	}
}
