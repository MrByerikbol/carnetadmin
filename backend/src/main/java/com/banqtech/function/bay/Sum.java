package com.banqtech.function.bay;

import org.springframework.jdbc.core.JdbcTemplate;

@FunctionalInterface
/**
 * ymarch hamaagui niilber oloh query h heregjuuleh interface
 * @author Byerikbol Timur 
 * @version 1
 * @since 2020 
 * */
public interface Sum {
	/**
	 * @description niilber oldog query g damjuulj ur dung avah
	 * @param sumQuery niilberiin query
	 * @param jdbcTemplate uguduliin santai haritsaj query ajiluulah helper
	 * 
	 * @return niilber bodoh query ajilaaad urd dungiin butsaana 
	 * **/
	public double getSum(String sumQuery , JdbcTemplate jdbcTemplate);
}
