package com.banqtech.service.bay;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.model.bay.AnyWorkConfirm;
import com.banqtech.model.bay.AnyWorkPeriod;
@Service
public class AnyWorkService {
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionTemplate transactionTemplate;
	@PersistenceContext
    EntityManager em ;
	private static Logger logger = LogManager.getLogger(AnyWorkService.class);
	
	boolean anyWorkResult = true;
	
	/**
	 * zusegchidiig zussen toog bagiinhan busad gishuud batlah burt umnu ni zussen toonii tuuhiig hadgalj ybah 
	 * tuhain zussen toog n batalsan bagiinhan busad gishuudiin medeelel bas hadgaj ybah
	 * @author Byerikbol Timur 
	 * date  :  2019-03-27 Baybesik
	 * @param confirmedCount batlagdaj baigaa hiisen ajliin too 
	 * @param tuhain ajil bolon ajilching holboson objectiin id {listuserrel ,pvhuserrel , workuserrel}
	 * @param ajliin tutul list , nemelt ajil esvel naalt pvh
	 * @return true  herev aldaa uusvel rollback hiigeed false butsaana 
	 * 
	 * @throws buh turliin aldaag barina 
	 */
	public boolean createAnyWorkSalaryCalculationStuff(int confirmedCount,long itemId , 
			String workType) {
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				@SuppressWarnings("unused")
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						AnyWorkConfirm anyWorkConfirm=new AnyWorkConfirm();
						anyWorkConfirm.setConfirmedCount(confirmedCount);
						String lastUserAsJudgeDateQuery = null;
						String lastUserAsJudgeDate = null;
						
						List<Map<String , Object>> judgeUsers = null;
						if(workType.equals("list")) {
							anyWorkConfirm.setListId(String.valueOf(itemId));
							lastUserAsJudgeDateQuery
								= " select modi_date from bay_list_user_rel where rel_id = ? ";
						}
						if(workType.equals("work")) {
							anyWorkConfirm.setWorkId(String.valueOf(itemId));
							
							lastUserAsJudgeDateQuery
							= " select modi_date from bay_work_user_rel where  work_user_rel_id=? ";
						}
						if(workType.equals("pvh")) {
							anyWorkConfirm.setPvhId(String.valueOf(itemId));
							lastUserAsJudgeDateQuery
							= " select modi_date from bay_pvh_user_rel where  pvh_user_rel_id=? ";
						}
						//hiisen ajliin batlagdsan toog batlagdsan hugatsaatain hadgalav
						em.persist(anyWorkConfirm);
						lastUserAsJudgeDate=jdbcTemplate.queryForObject(lastUserAsJudgeDateQuery, 
								new Object[] {itemId},String.class);
						
						//odoo uuniig batalsan humuusiig setleh heregtei
						if(lastUserAsJudgeDateQuery!=null && lastUserAsJudgeDate!=null) {
							lastUserAsJudgeDate = jdbcTemplate.queryForObject(lastUserAsJudgeDateQuery,
									new Object[] {itemId},String.class);
							
							String judgeUsersQuery=null;
							
							if(workType.equals("list")) {
								// imactive bolson uduruur n tootsoodl boloh yum bna 
								
								judgeUsersQuery="select"
										+ " c.user_id as userId from bay_list_user_rel_confirm c"
										+ "	left join bay_list_user_rel r on r.rel_id = c.list_user_rel_id "
											+ "where c.list_user_rel_id = ? and r.is_active=1 and c.created_date <= ? group by c.user_id";
								
								
							}
							if(workType.equals("work")) {
								judgeUsersQuery="select user_id as userId from bay_work_user_rel_confirm "
									+ "where work_user_rel_id = ? and created_date <= ?";
							}
							
							if(workType.equals("pvh")) {
								judgeUsersQuery="select user_id as userId from bay_pvh_user_rel_confirm "
									+ "where pvh_user_rel_id = ? and created_date <= ?";
							}
							
							judgeUsers=jdbcTemplate.queryForList(judgeUsersQuery, new Object[] {itemId,lastUserAsJudgeDate});
							
							if(judgeUsers!=null) {
								judgeUsers.parallelStream().forEach(u->{
									AnyWorkPeriod newAnyPeriod = new AnyWorkPeriod();
									newAnyPeriod.setAnyWorkId(String.valueOf(anyWorkConfirm.getAnyId()));
									newAnyPeriod.setUserId(String.valueOf(u.get("userId")));
									em.persist(newAnyPeriod);
								});
							}
						}
					}
					catch (Exception e) {
						logger.error("calculation stuffiin parameteruudiin uyed aldaa garlaa " + e.getMessage());
						e.printStackTrace();
						anyWorkResult=false;
						status.setRollbackOnly();
					}
				}
			});
			return this.anyWorkResult;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
