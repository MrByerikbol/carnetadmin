package com.banqtech.model.bay.warehouse;

import org.springframework.jdbc.core.JdbcTemplate;

public class SqlPriceGroup implements PriceGroup{
	private final JdbcTemplate jdbcTemplate;
	private final long groupId;
	public SqlPriceGroup(JdbcTemplate jdbcTemplate,long groupId) {
		this.jdbcTemplate=jdbcTemplate;
		this.groupId=groupId;
	}
	public long groupId() {
		return this.groupId;
	}
	public String groupName() {
		return jdbcTemplate.queryForObject(
				"select group_id from bay_price_group where group_id = ?",
				new Object[] {this.groupId}, String.class);
	}
	public double groupPrice() {
		return jdbcTemplate.queryForObject(
				"select group_price from bay_price_group where group_id = ?",
				new Object[] {this.groupId}, Double.class);
	}
}
