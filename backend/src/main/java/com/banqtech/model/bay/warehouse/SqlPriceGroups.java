package com.banqtech.model.bay.warehouse;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

public class SqlPriceGroups implements PriceGroups{
	private final JdbcTemplate jdbcTemplate;
	public SqlPriceGroups(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate=jdbcTemplate;
	}
	public List<PriceGroup> list(){
		List<PriceGroup> list = new ArrayList<PriceGroup>();
		jdbcTemplate.query("select group_id from books", new RowCallbackHandler() {
			public void processRow(ResultSet resultSet) throws SQLException {
				while (resultSet.next()) {
					long groupId = resultSet.getLong("groupId");
					SqlPriceGroup pg = new SqlPriceGroup(jdbcTemplate,groupId);
					list.add(pg);
				}
			}
		});
		return list;
	}
	public PriceGroup add(String groupName , double groupPrice) {
		KeyHolder keyHolder = new GeneratedKeyHolder();
		long newGroupId ;
		String INSERT_GROUP_PRICE_SQL = " INSERT INTO bay_price_group(group_name,group_price) VALUES(?,?) ";
		jdbcTemplate.update(connection -> {
		         PreparedStatement ps = connection
		         .prepareStatement(INSERT_GROUP_PRICE_SQL);
		         ps.setString(1, groupName);
		         ps.setDouble(2, groupPrice);
		         return ps;
	        }, keyHolder
		);
     	newGroupId= (long)keyHolder.getKey();
     	return new SqlPriceGroup(this.jdbcTemplate, newGroupId);
	}

}
