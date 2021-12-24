package com.banqtech.service.bay;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
@Service
public class AnyWorkService {
	@Autowired
	public JdbcTemplate jdbcTemplate;
	
	@PersistenceContext
    EntityManager em ;
	private static Logger logger = LogManager.getLogger(AnyWorkService.class);
	@Autowired
	public NamedParameterJdbcTemplate namedJdbcTemplate;
	
	/**
	 * zusegchidiig zussen toog bagiinhan busad gishuud batlah burt umnu ni zussen toonii tuuhiig hadgalj ybah 
	 * tuhain zussen toog n batalsan bagiinhan busad gishuudiin medeelel bas hadgaj ybah
	 * @author Byerikbol Timur 
	 * date  :  2019-03-27 Baybesik
	 * @param confirms batalgaajuulaltiin medeeleiig hadgalsan map uudiin jagsaalt {confirmedDoneCount batalgaajih too}
	 * @param workType ajilli turl list , nemelt , pvh 
	
	 * @return true  herev aldaa uusvel rollback hiigeed false butsaana 
	 * 
	 * @throws buh turliin aldaag barina 
	 */
	
	public List<Map<String,String>> createAnyWorkSalaryCalculationStuff(List<Map<String,String>> confirms ,
			String workType) {
		try {
			List<Map<String,String>> periodDatas=null;
			String lastUserAsJudgeDateQuery = null;
			String insertDonePeriodQuery = "insert into "
					+ "	bay_anywork_confirm"
					+ "(confirmed_count,";
			if(workType.equals("list")) {
				insertDonePeriodQuery=insertDonePeriodQuery+ "list_id)";
				lastUserAsJudgeDateQuery
					= " select modi_date from bay_list_user_rel where rel_id = ? ";
			}
			if(workType.equals("work")) {
				insertDonePeriodQuery=insertDonePeriodQuery+ "work_id)";
				lastUserAsJudgeDateQuery
				= " select modi_date from bay_work_user_rel where  work_user_rel_id=? ";
			}
			if(workType.equals("pvh")) {
				insertDonePeriodQuery=insertDonePeriodQuery+ "pvh_id)";
				
				lastUserAsJudgeDateQuery
				= " select modi_date from bay_pvh_user_rel where  pvh_user_rel_id=? ";
			}
			insertDonePeriodQuery=insertDonePeriodQuery+
					" values ( "
					+ ":confirmedCount,"
					+ ":itemId)";
			if(confirms.size()>0) {
				 periodDatas= new ArrayList<Map<String,String>>();
			}
			
			for (Map<String,String> c:confirms) {
				//hiisen ajliin batlagdsan toog batlagdsan hugatsaatain hadgalav
				Map<String,String> periodData = new HashMap<String,String>();
				KeyHolder keyHolder = new GeneratedKeyHolder();
				SqlParameterSource sqlParams = new MapSqlParameterSource()
						.addValue("confirmedCount",c.get("currentDoingCount"))
						.addValue("itemId",c.get("itemId"));
				
				namedJdbcTemplate.update(insertDonePeriodQuery,sqlParams,keyHolder);
				
				if(lastUserAsJudgeDateQuery!=null) {
					periodData.put("lastUsersAsJudgeDateQuery",lastUserAsJudgeDateQuery);
					periodData.put("itemId",c.get("itemId"));
					periodData.put("workType",workType);
					periodData.put("anyWorkId",String.valueOf(keyHolder.getKey().longValue()));
					
					periodDatas.add(periodData);
				}
				else {
					
					break;
				}
				
			}
			return periodDatas;
			
		}
		catch (Exception e) {
			e.printStackTrace();
			logger.error("calculation stuffiin parameteruudiin uyed aldaa garlaa " + e.getMessage());
			
			return null;
		}
	}
	
	
	public boolean saveConfirmPeriods (List<Map<String,String>> confirms) {
		try {
			//odoo uuniig batalsan humuusiig setleh heregtei
			for(Map<String,String> c:confirms) {
				
				String lastUsersAsJudgeDateQuery=c.get("lastUsersAsJudgeDateQuery");
				long itemId = Long.valueOf(c.get("itemId"));
				String workType = c.get("workType");
				final long anyWorkId = Long.valueOf(c.get("anyWorkId"));
				if(lastUsersAsJudgeDateQuery!=null ) {
					String lastUserAsJudgeDate = jdbcTemplate.queryForObject(lastUsersAsJudgeDateQuery,
							new Object[] {itemId},String.class);
					
					String judgeUsersQuery=null;
					
					if(workType.equals("list")) {
						// imactive bolson uduruur n tootsoodl boloh yum bna 
						
						judgeUsersQuery="select"
								+ " c.user_id as userId from bay_list_user_rel_confirm c"
								+ "	left join bay_list_user_rel r on r.rel_id = c.list_user_rel_id "
								
								+ "	left join bay_list_user_rel cr on cr.user_id=c.user_id  "
								
									+ " where r.rel_id = ? "
									+ " and cr.is_active=1 "
									+ " and r.del_product_id=cr.del_product_id "
									+ " and cr.modi_date <= ? group by c.user_id";
						
						
					}
					if(workType.equals("work")) {
						judgeUsersQuery="select"
								+ " c.user_id as userId from bay_work_user_rel_confirm c"
								+ "	left join bay_work_user_rel r on r.work_user_rel_id = c.work_user_rel_id "
								+ "	left join bay_work_user_rel cr on cr.user_id=c.user_id  "
								
									+ " where r.work_user_rel_id = ? "
									+ " and cr.is_active=1 "
									+ " and r.work_id=cr.work_id "
									+ " and cr.modi_date <= ? group by c.user_id";
						
					}
					
					if(workType.equals("pvh")) {
						judgeUsersQuery="select"
								+ " c.user_id as userId from bay_pvh_user_rel_confirm c"
								+ "	left join bay_pvh_user_rel r on r.pvh_user_rel_id = c.pvh_user_rel_id "
								+ "	left join bay_pvh_user_rel cr on cr.user_id=c.user_id  "
								
									+ " where r.pvh_user_rel_id = ? "
									+ " and cr.is_active=1 "
									+ " and r.detail_id=cr.detail_id "
									+ " and cr.modi_date <= ? group by c.user_id";
					}
					final List<Map<String , Object>> judgeUsers=jdbcTemplate.queryForList(judgeUsersQuery, new Object[] {itemId,lastUserAsJudgeDate});
					String insertConfirmPeriodUserQuery = "insert into "
							+ "	bay_anywork_period"
							+ "(any_work_id,"
							+ "user_id)"
							+ " values ( "
								+ ":anyWorkId,"
								+ ":userId)";
					
					
					List<Map<String, Object>> batchValues = new ArrayList<>(judgeUsers.size());
					for (Map<String,Object> j : judgeUsers) {
					    batchValues.add(
					            new MapSqlParameterSource("anyWorkId", anyWorkId)
					                    .addValue("userId", j.get("userId"))
					                    .getValues());
					}

					int[] updateCounts = namedJdbcTemplate.batchUpdate(insertConfirmPeriodUserQuery,
					                           batchValues.toArray(new Map[judgeUsers.size()]));
					
					
				}
			}
			
			return true;
		}
		catch(Exception e) {
			logger.error("confirm period hadaglah uyed aldaa garlaa");
			e.printStackTrace();
			return false;
		}
	}
	
}
