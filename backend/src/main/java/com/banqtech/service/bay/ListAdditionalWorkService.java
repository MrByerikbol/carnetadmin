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
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.ListWorkDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.model.bay.DelProductWorkUserRel;
import com.banqtech.model.bay.DelProductWorkUserRelConfirm;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.core.BanqtechCoreService;

@Service 
@Transactional
public class ListAdditionalWorkService {
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionTemplate transactionTemplate;
	@PersistenceContext
    EntityManager em ;
	
	@Autowired
	public NamedParameterJdbcTemplate namedJdbcTemplate;
	private static Logger logger = LogManager.getLogger(ListAdditionalWorkService.class);
	@Autowired
	SlicerService slicerService;
	@Autowired 
	AnyWorkService anyWorkService;
	@Autowired
	SalaryCalculationService salaryService;
	/**
	 * busad humuus listiin nemelt ajliig batlah 
	 * tuhain ajliig avsan humuus bugd batalsanaar aguulahaas hasalt hiigdene  
	 * @author Byerikbol Timur 
	 * date  :  2019-03-15 Baybesik
	 * @param confirmId tuhain  batalgaajuulah objectiin id 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean confirmResult = true;
	List<Map<String,String>> createdWorkUserRels = null;
	public boolean confirmDoneAndChargeOff(long workConfirmId) {
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String confirmQuery = " update bay_work_user_rel_confirm set "
								+ "  is_confirmed =  1  where work_confirm_id = ?";
						
						jdbcTemplate.update(confirmQuery, new Object[] {workConfirmId});
						
						 
						String workUserRelIdQuery = " select \r\n" + 
								" work_user_rel_id as workUserRelId ,\r\n" +
								" work_id as workId ,\r\n" +
								
								" user_id as userId \r\n" + 
								
								"from bay_work_user_rel \r\n" + 
								"	where work_user_rel_id "
								+ " in (select work_user_rel_id from bay_work_user_rel_confirm where work_confirm_id = ? )  ";
						
						Map relMap = jdbcTemplate.queryForMap(workUserRelIdQuery, new Object[] {workConfirmId});
						 
						long workUserRelId = Long.valueOf(relMap.get("workUserRelId").toString());
						//batlagdaj baigaa hunii ID 
						long USERID = Long.valueOf(relMap.get("userId").toString());
						
						//tuhain hereglegch maanni idevhtei zusegch uu gdegiig bas shalgah heregtei shde 
						String isActiveQuery =" select is_active from bay_work_user_rel where work_user_rel_id = ? ";
						int isActive= jdbcTemplate.queryForObject(isActiveQuery,new Object[] {workUserRelId},Integer.class);
						
						if(workUserRelId>0 && isActive==1) {
							boolean checkConfirm = existUnconfirmed(workUserRelId);
							
							// ene zuselt buren batalgaajih eseh , mon tuhain list uuriinhen status oloh
							if(!checkConfirm) {
								// ene tohioldold tuhain ajil uuruu batlagdnaa 
								//for the salary calculation
								String currentDoneCountQuery = " select done_work_count from bay_work_user_rel where work_user_rel_id = ? ";
								int currentDoingCount = jdbcTemplate.queryForObject(currentDoneCountQuery,new Object[] {workUserRelId},
										Integer.class);
								//for the salary calculation
								Map<String,String> newSlices =new HashMap<String,String>();
								newSlices.put("itemId", String.valueOf(workUserRelId));
								newSlices.put("currentDoingCount", String.valueOf(currentDoingCount));
								createdWorkUserRels=new ArrayList<>();
								createdWorkUserRels.add(newSlices);
								//end of the salary calculation
								if(!updateAdditionalWorkAndChangeStatus(workUserRelId,currentDoingCount,USERID)) {
									status.setRollbackOnly();
									confirmResult = false;
									return ;
								}
								
								//begining of the sliced workConfirmation
								List<Map<String,String>> resultMapList 
									=anyWorkService.createAnyWorkSalaryCalculationStuff(createdWorkUserRels, "work");
								//end of the sliced workConfirmation
								boolean finalResult = anyWorkService.saveConfirmPeriods(resultMapList);
								if(!finalResult) {
									
									status.setRollbackOnly();
									confirmResult = false;
									return ;
								}
							}
						}
							
					}
					catch(Exception e) {
						e.printStackTrace();
						status.setRollbackOnly();
						System.err.println("an error occured when gluing the pvh "+e.getMessage());
						confirmResult=false;
					}
				}
			});
			return confirmResult;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	// ene tohioldold nemelt ajliig bugd hiigdej duussan esehiig shalgaj tuhain
	// bay_delproduct_rel_work iin status iin uurchlunu 
	public boolean updateAdditionalWorkAndChangeStatus(long workUserRelId,int currentDoingCount , long userId ) {
		try {
			
			String lastConfirmQuery = " update bay_work_user_rel set "
					+ "confirmed_done_work_count=(confirmed_done_work_count+done_work_count) ,  is_confirmed =  1  where work_user_rel_id = ?";
			jdbcTemplate.update(lastConfirmQuery, new Object[] {workUserRelId});
			
			String currentDoneWorkCountQuery = " select done_work_count from bay_work_user_rel where work_user_rel_id = ? ";
			int currentDoingWorkCount = jdbcTemplate.queryForObject(currentDoneWorkCountQuery,new Object[] {workUserRelId},
					
					Integer.class);
			
			String lastDoneCountQuery = "update bay_work_user_rel set "
					+ "done_work_count=0,is_confirmed =  1  where work_user_rel_id = ?";
			jdbcTemplate.update(lastDoneCountQuery, new Object[] {workUserRelId});
			
			
			
			String delProductWorkDetailQuery = "select \r\n" + 
					" r.delivery_id as deliveryId, \r\n" +
					" w.work_count as workCount, \r\n" +
					" w.work_id as workId, \r\n" +
					" w.done_work_count as doneWorkCount \r\n" +
					
					" from \r\n" + 
					" del_deliveryproduct_rel r \r\n" + 
					" left JOIN\r\n" + 
					" bay_delproduct_rel_work w on r.id=w.rel_id\r\n" + 
					" left join bay_work_user_rel wr on w.work_id = wr.work_id\r\n" + 
					" where wr.work_user_rel_id = ?"; 
			
			//System.out.println(delProductIdAndDoneCountQuery+ " " +listUserRelId);
			Map<String,Object> map = jdbcTemplate.queryForMap(delProductWorkDetailQuery,
						new Object[]{workUserRelId});
			
			long workId = Long.valueOf(map.get("workId").toString());
			int workCount = Integer.valueOf(map.get("workCount").toString());
			int doneWorkCount = Integer.valueOf(map.get("doneWorkCount").toString());
			long deliveryId = Long.valueOf(map.get("deliveryId").toString());
			
			//int doingCount = Integer.valueOf(map.get("doingCount").toString());
			
			int updatedDoneWorkCount=doneWorkCount+currentDoingWorkCount;
			
			if(updatedDoneWorkCount>0) {
				int workStatus = workCount==updatedDoneWorkCount ? 2 :
					workCount>=updatedDoneWorkCount ? 1 : -1;
					
				if(workStatus==-1) {
					return false;
				}
				else {
					String mainUpdateQuery = " update bay_delproduct_rel_work set done_work_count = ?,work_status=? where work_id = ? ";
					jdbcTemplate.update(mainUpdateQuery,new Object[] {updatedDoneWorkCount,workStatus,workId});
					
					Map<String,Integer> statusMap = slicerService.getDeliveryStatus(deliveryId);
					//zusegch nariin huvid 
					int listStatus = statusMap.get("deliveryStatus");
					if(listStatus==-1) {
						System.err.println("aldaa uusch zaaval rollback hiih shaardlagatai");
						return false;
					}
					else {
						String listStatusUpdateQuery = " update del_delivery set list_status= ? where id = ?  ";
						jdbcTemplate.update(listStatusUpdateQuery,new Object[] {listStatus,deliveryId});
						String deliveryUpdateQuery = " update del_delivery set del_status = ? where id = ? ";
						
						if(statusMap.containsKey("fullStatus")) {
							int delStatus = statusMap.get("fullStatus");
							if(delStatus==2) {// zahialga ter chigeere duusna 
								jdbcTemplate.update(deliveryUpdateQuery,new Object[] {2,deliveryId});
								
							}
						}	
						else {
							jdbcTemplate.update(deliveryUpdateQuery,new Object[] {1,deliveryId});
						}
						
					}
					
					
					//busad bagiin zusegch nart mon adil zusseneer bichegdene
					boolean memberResult = addDoneCountToConfirmedUsers(currentDoingWorkCount,userId,workId);
					if(!memberResult) {
						return false;
					}
					//client ruu medeelel ochih heseg service call
				}

			}
			return true;
		}
		catch(Exception e ) {
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * Zusegchid zussen toogoo tuhain listend oruulah 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-16 Baybesik
	 * @param userId tuhain zusegchiin id 
	 * @param long workUserRelId tuhain zusegch ajil hoyoriin holbotltiin objectiin id
	 * @param int doneCount zussen too hemjee 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean saveAndDoneResult=true;
	public boolean saveDoneWorkCount(long workId,
			
				int doneWorkCount,long loginedUserId) {
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String relDoneAndWorkUserIdQuery = " select confirmed_done_work_count, work_user_rel_id as workUserRelId"
								+ " from bay_work_user_rel  "
								+ " where work_id = ? and user_id = ?";
						
						Map<String,Object> relMap = jdbcTemplate.queryForMap(relDoneAndWorkUserIdQuery,new Object[] {workId,loginedUserId});
						
						long workUserRelId = Long.valueOf(relMap.get("workUserRelId").toString());
						
						//ene ajliig umnu busad humuus hiisen bsaniig batalaagui bgaa bol ene uildeliig hiih
						// bolomjgui
						if(!existUnconfirmed(workUserRelId)) {
							
							if(workId>0) {
								
								
								String workCountQuery = " select work_count from bay_delproduct_rel_work  where work_id= ? ";
								int currentWorkCount = jdbcTemplate.queryForObject(workCountQuery, new Object[] {workId},Integer.class);
								
								String doneWorkQuery = " select done_work_count from bay_delproduct_rel_work where work_id = ? ";
								int currentDoneWorkCount = jdbcTemplate.queryForObject(doneWorkQuery, new Object[] {workId},Integer.class);
								int updatedDoneWorkCount = currentDoneWorkCount+doneWorkCount;
								// hiih yostoi ajliin too hiigdsen ajliin too bolon odoo
								//hiih toonii niilberees hezeech ers ih baij bolohgui
								
								if(currentWorkCount>=updatedDoneWorkCount) {
									
									int relConfirmedDoneWorkCount = Integer.valueOf(relMap.get("confirmed_done_work_count").toString());
								
									int relUpdatedDoneWorkCount = relConfirmedDoneWorkCount+doneWorkCount;
									
									if(currentWorkCount>=relUpdatedDoneWorkCount) {
										String finalUpdateQuery = " update bay_work_user_rel"
												+ " set done_work_count = ? ,is_confirmed=0 where work_user_rel_id=?";
										//herev ene ajliig hiih , batlah uur hun bhgui
										//bol shuud confirmed bolood 
										//shuud hiigdsen too ene hun dr bichegdej bas status n shalgahdah asuudal yarigdana
										//nevtersen hereglegchiin hiisen batlah shuugchidiig toolj bna 
										String lastCheckQuery = " select "
												+ "	count(rr.work_user_rel_id) "
												+ " from bay_work_user_rel_confirm c"
												+ " left join bay_work_user_rel r on c.work_user_rel_id=r.work_user_rel_id "
												+ " left join bay_work_user_rel rr on c.user_id=rr.user_id "
												
												+ " where r.work_user_rel_id = ? "
												+ " and rr.is_active=1 "
												+ " and rr.user_id != ? "
												
												+ " and r.work_id = rr.work_id ";
										
										long checkCount = jdbcTemplate.queryForObject(lastCheckQuery, new Object[] {workUserRelId,loginedUserId}, Long.class);
										
										System.out.println("ene shalgaltiin toolloogo aldaatai ybaad bna " +checkCount);
										
										if(checkCount==0) { // shuugch baihgui esvel bsanch bugd idevhigui bval 		
											String updateQuery = " update bay_work_user_rel set confirmed_done_work_count="
													+ " ? , done_work_count = 0 , is_confirmed=1 where work_user_rel_id=? ";
											
											System.out.println("ene too dutuu orood ireed bna "+relUpdatedDoneWorkCount);
											coreService.updateRecord(updateQuery, new Object[] {relUpdatedDoneWorkCount,workUserRelId});
											
											//for the salary calculation
											Map<String,String> newSlices =new HashMap<String,String>();
											newSlices.put("itemId", String.valueOf(workUserRelId));
											newSlices.put("currentDoingCount", String.valueOf(doneWorkCount));
											List<Map<String,String>> createdWorkUserRels=new ArrayList<>();
											createdWorkUserRels.add(newSlices);
											//end of the salary calculation
											
											
											//begining of the sliced workConfirmation
											List<Map<String,String>> resultMapList 
												=anyWorkService.createAnyWorkSalaryCalculationStuff(createdWorkUserRels, "work");
											//end of the sliced workConfirmation
											boolean finalResult = anyWorkService.saveConfirmPeriods(resultMapList);
											if(!finalResult) {
												status.setRollbackOnly();
												saveAndDoneResult=false;
												return ;
											}
											
											
											String additionalWorkUpdateQuery = " update bay_delproduct_rel_work set done_work_count = ?  where work_id=? ";
											coreService.updateRecord(additionalWorkUpdateQuery,
													new Object[] {updatedDoneWorkCount,workId});
											//tuhain hiigdej baigaa ajliin status uurchluh
											//tuhain zahialgiin zuseltiin status uurchluh
											//tuhain zahialgiin status uurchluh
											String delProductWorkDetailQuery = "select \r\n" + 
													" r.delivery_id as deliveryId, \r\n" +
													" w.work_count as workCount, \r\n" +
													" w.done_work_count as doneWorkCount \r\n" +
													" from \r\n" + 
													" del_deliveryproduct_rel r \r\n" + 
													" left JOIN\r\n" + 
													" bay_delproduct_rel_work w on r.id=w.rel_id\r\n" + 
													" left join bay_work_user_rel wr on w.work_id = wr.work_id\r\n" + 
													" where wr.work_user_rel_id = ?"; 
											
											//System.out.println(delProductIdAndDoneCountQuery+ " " +listUserRelId);
											Map<String,Object> map = jdbcTemplate.queryForMap(delProductWorkDetailQuery,
														new Object[]{workUserRelId});
											int workCount = Integer.valueOf(map.get("workCount").toString());
											long deliveryId = Long.valueOf(map.get("deliveryId").toString());
											if(updatedDoneWorkCount>0) {
												int workStatus = workCount==doneWorkCount ? 2 :
													workCount>=doneWorkCount ? 1 : -1;
												if(workStatus==-1) {
													//System.out.println("endl ireed bna lda ");
													status.setRollbackOnly();
													saveAndDoneResult=false;
													return ;
												}
												else {
													String mainUpdateQuery = " update bay_delproduct_rel_work set done_work_count = ?,work_status=? where work_id = ? ";
													jdbcTemplate.update(mainUpdateQuery,new Object[] {updatedDoneWorkCount,workStatus,workId});
													
													Map<String,Integer> statusMap = slicerService.getDeliveryStatus(deliveryId);
													//zusegch nariin huvid 
													int listStatus = statusMap.get("deliveryStatus");
													if(listStatus==-1) {
														System.err.println("aldaa uusch zaaval rollback hiih shaardlagatai");
														status.setRollbackOnly();
														saveAndDoneResult=false;
													}
													else {
														String listStatusUpdateQuery = " update del_delivery set list_status= ? where id = ?  ";
														jdbcTemplate.update(listStatusUpdateQuery,new Object[] {listStatus,deliveryId});
														String deliveryUpdateQuery = " update del_delivery set del_status = ? where id = ? ";
														
														if(statusMap.containsKey("fullStatus")) {
															int delStatus = statusMap.get("fullStatus");
															if(delStatus==2) {// zahialga ter chigeere duusna 
																jdbcTemplate.update(deliveryUpdateQuery,new Object[] {2,deliveryId});
																
															}
														}	
														else {
															jdbcTemplate.update(deliveryUpdateQuery,new Object[] {1,deliveryId});
														}		
													}
												}
											}
										}
										else {
											jdbcTemplate.update(finalUpdateQuery,new Object[] {doneWorkCount,workUserRelId});
											//ene zusegchiig batlah humuusiin umnu ene zusegchiin hiisen ajliig batalsan bsang batalaagui bolgoj zasah heregtei
											setJudgesToUnConfirmed(workUserRelId, loginedUserId);
										}
									}
								}
							}
						}
					}
					catch(Exception e) {
						e.printStackTrace();
						saveAndDoneResult=false;
						return ;
					}
				}
			});
			return this.saveAndDoneResult;
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	} 
	
	//umnu ni zussen humuusiin zuseltiig batalgaajuulsan esehiig shalgah function
	public boolean existUnconfirmed(long workUserRelId) {
		try {
			String doingCountQuery = "select done_work_count from bay_work_user_rel where work_user_rel_id =?  ";
			int doingCount = jdbcTemplate.queryForObject(doingCountQuery,
					new Object[] {workUserRelId},Integer.class);
			
			if(doingCount>0) {
				String checkQuery = " select \r\n" + 
						"	count(rr.work_user_rel_id)\r\n" +
						
						"	from bay_work_user_rel_confirm c  \r\n" + 
						"	left join bay_work_user_rel r on c.work_user_rel_id=r.work_user_rel_id\r\n" + 
						"	left join banqtechcore_user u on c.user_id=u.id\r\n" + 
						"	left join bay_work_user_rel rr on u.id = rr.user_id\r\n" + 
						"	where \r\n" + 
						"		rr.is_active=1\r\n" + 
						"		and rr.work_id=r.work_id \r\n" +
						"		and c.is_confirmed=0 \r\n" + 
						"		and r.work_user_rel_id = ?";
				
				long countResult = coreService.getCountingQueryResult(checkQuery, new Object[] {workUserRelId});
				
				boolean result = countResult==0 ? false : true;
				return result;
			}
			else {
				return false;
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return true;
		}
	} 
	/**
	 * Zusegchid tuhain zuseh listiig uurtuu avah ,
	 * tuhain zusegchiin zussen yumnuudiig batlah busad zusegchidiin burtgel baih confirmation 
	 * hiih uguduliin san uusgeh
	 * @author Byerikbol Timur 
	 * date  :  2019-03-04 Baybesik
	 * @param userId tuhain zusegchiin id 
	 * @param relId tuahin zahialga listiin holboosiin objectiin id  
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean result = true;
	public boolean  takeWorkToUser(long userId,long workId) {
		try {
			//ene ajliig avah bolomjtoi eseh 
			if(!slicerService.isPossibleToGetWorkOrInActive(workId, 2)) {
				return false;
			}
			//umnu ene hun ene ajliig avsan esehiig shalgaj bna 
			String checkCountQuery = " select count(work_user_rel_id) from bay_work_user_rel where "
					+ " user_id = ? and work_id = ?";
			long count = coreService.getCountingQueryResult(checkCountQuery, new Object[] {userId,workId});
			if(count==0) { // herev avaagui bol ene ajliig uurtuu avna 
				transactionTemplate.execute(new TransactionCallbackWithoutResult() {
					@Override
					protected void doInTransactionWithoutResult(TransactionStatus status) {
						try {
							
							
							//uuriiguu tuhain ajliig hiiheer burtgej bna
							DelProductWorkUserRel newDelProductWorkUserRel = new DelProductWorkUserRel();
							newDelProductWorkUserRel.setUserId(String.valueOf(userId));
							newDelProductWorkUserRel.setWorkId(String.valueOf(workId));
							newDelProductWorkUserRel.setIsActive(1);
							em.persist(newDelProductWorkUserRel);
							//bagiin busad gishuudiin medeelel avch bna
							String confirmQuery = " select  "
														+ " user_id as userId,   "
														+ " work_user_rel_id as workUserRelId   "
														+ " from bay_work_user_rel where work_id = ? "
														+ " and user_id != ? and is_active = 1";
							List confirmUsers = jdbcTemplate.queryForList(confirmQuery,
										new Object[] {workId,userId});
							
							
							if(confirmUsers.size()>0) {
								for (int k = 0;k<confirmUsers.size();k++) {
									Map<String,Object> user = (Map)confirmUsers.get(k);
									//bagiin busad gishuud n shineer ene ajliig avch bgaa hunii shuugchid buyu batlah humuus bolno
									String cUserId = user.get("userId").toString();
									if(cUserId!=null && !cUserId.isEmpty()) {
										//ireeduid ene hereglegch list zuseh bol edgeer zusegchid batlah yostoi
										String checkerQuery = " select count(work_confirm_id) from bay_work_user_rel_confirm "
												+ "	where user_id = ? and work_user_rel_id = ?";
										Object [] params = {cUserId,newDelProductWorkUserRel.getWorkId()};
										int countResult = jdbcTemplate.queryForObject(checkerQuery, params,Integer.class);
										if(countResult==0) {
											DelProductWorkUserRelConfirm newConfirmer= new DelProductWorkUserRelConfirm();
											newConfirmer.setUserId(cUserId);
											newConfirmer.setWorkUserRelId(newDelProductWorkUserRel.getWorkUserRelId());
											em.persist(newConfirmer);	
										}
									}
								}
								mapTeamUsersAsConfirmUsers(workId,confirmUsers,userId);
							}
							
						}
						catch(Exception e) {
							e.printStackTrace();
							status.setRollbackOnly();
							System.err.println("an error occured when gluing the pvh "+e.getMessage());
							result=false;
						}
					}
				});

			}
			if(count>0) { // herev ene hun {nevtersen hereglegch} ene ajlaas garah gj baigaa bol
				String checkerQuery  = " "
						+ " select "
						+ " is_confirmed as isConfirmed ,"
						+ " work_user_rel_id as workUserRelId ,"
						
						+ " is_active as isActive ,"
						+ " confirmed_done_work_count as confirmedDoneWorkCount from bay_work_user_rel where user_id=? and work_id = ? ";
				
				Map map = jdbcTemplate.queryForMap(checkerQuery, new Object[] {userId,workId});
				
				int confirmedDoneWorkCount = Integer.valueOf(map.get("confirmedDoneWorkCount").toString());
				//int isConfirmed = Integer.valueOf(map.get("isConfirmed").toString());
				long workUserRelId = Long.valueOf(map.get("workUserRelId").toString());
				
				//System.out.println("ene heseg dr l ajilahgu bna isConfirmed : "+isConfirmed+" confirmedDoneCount : "+confirmedDoneCount+" " );
				// herev ene zusegch umnu zuselt hiisen ba tern busad zusegchideer batalgaajij
				// aguulahaas hasalt hiisen bol zuer idevhigui bolno
				if(confirmedDoneWorkCount > 0) {
					int isActive = Integer.valueOf(map.get("isActive").toString());
					int settingActive = isActive==1 ? 0 : 1;
					String updateQuery = " update bay_work_user_rel set is_active = ? where work_user_rel_id = ? ";
					coreService.updateRecord(updateQuery, new Object[] {settingActive,workUserRelId});
					return result;
				}
				
				//long userId,long delProductId
				// ene ajliig hiih busad ajilchidiig shuuh buyu confirm hiih bolomjuud n hasagdah heregtei 
				String conditionalDeleteQuery = " delete from bay_work_user_rel_confirm where work_user_rel_id in \r\n" + 
						" ( select work_user_rel_id from bay_work_user_rel where work_id = "+workId+" ) and user_id = ?";
				
				
				coreService.deleteRecord(conditionalDeleteQuery, new Object[] {userId});
				
				String deleteQuery = " delete from bay_work_user_rel where " + 
										" work_user_rel_id = ?";
				coreService.updateRecord(deleteQuery,new Object[] {workUserRelId});
			}
			
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	
	
	public boolean mapTeamUsersAsConfirmUsers(long delProductWorkId, List<Map<String,Object>> users , long newTeamMemberId) {
		try {
		
			
			users.parallelStream().forEach(map->{
				long otherWorkUserRelId = Long.valueOf(map.get("workUserRelId").toString());
				String checkerQuery = " select count(work_confirm_id) from bay_work_user_rel_confirm "
						+ "	where user_id = ? and work_user_rel_id = ?";
				Object [] params = {newTeamMemberId,otherWorkUserRelId};
				
				long countResult = coreService.getCountingQueryResult(checkerQuery, params);
				//ene shineer ajil avch baigaa hereglegch umnu ni ene bagt bgaa busad zusegch 
				//nariin shuugch baigaagui baih heretei
				
				if(countResult==0) {
					DelProductWorkUserRelConfirm newWorkConfirmer= new DelProductWorkUserRelConfirm();
					newWorkConfirmer.setUserId(String.valueOf(newTeamMemberId));
					newWorkConfirmer.setWorkUserRelId(String.valueOf(otherWorkUserRelId));
					coreService.saveObject(newWorkConfirmer);
				}
			});
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean setJudgesToUnConfirmed(long workUserRelId , long loginedUserId) {
		try {
			String judgesQuery = " 	select user_id as userId from bay_work_user_rel_confirm \r\n" + 
					"			where work_user_rel_id = ? and user_id != ? and is_confirmed=1 ";
			
			
			List<Map<String,Object>> judges = jdbcTemplate.queryForList(judgesQuery , new Object[] {workUserRelId,loginedUserId});
			
			String updateQuery = " update bay_work_user_rel_confirm set is_confirmed=0 where user_id =? ";
			for(Map map:judges) {
				long userId = Long.valueOf(map.get("userId").toString());
				jdbcTemplate.update(updateQuery,new Object[] {userId});
			}
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	 /**
	  * @author Byerikbol
	  * date 2020 - 03 - 14
	  * tuhain hiigdsen ajliig batalsan bagiin  busad gishuuded hamt hiiseneer 
	  * toogiin oruulah
	  * @param doneWorkCount zussen too
	 
	  * @workId tuhain zahialgiin hiigdsen ajliin id  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud false butsaana aldaag hevlene 
	  * @Return true
	  * 
	  * */ 
	boolean confirmedUsersResult = true;
	public boolean addDoneCountToConfirmedUsers(int doneWorkCount ,long userId,long workId) {
		try {
			
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String memberQuery = " select \r\n" + 
								"work_user_rel_id as workUserRelId \r\n" +
								
								"from bay_work_user_rel \r\n" + 
								"	where\r\n" + 
								"	work_id = ? and is_active=1\r\n" + 
								"	and user_id!=? ";
						
						List<Map<String,Object>> members = 
								jdbcTemplate.queryForList(memberQuery,new Object[] {workId,userId});
						
						members.parallelStream().forEach(member ->{
							long workUserRelId = Long.valueOf(member.get("workUserRelId").toString());
							
							String currentConfirmedDoneWorkCountQuery = " select confirmed_done_work_count from bay_work_user_rel where work_user_rel_id = ? ";
							
							int currentConfirmedDoneWorkCount = jdbcTemplate.queryForObject(currentConfirmedDoneWorkCountQuery,
									new Object[] {workUserRelId} ,Integer.class);
							
							int updateConfirmedDoneWorkCount = currentConfirmedDoneWorkCount+doneWorkCount;
							
							String updateQuery = " update bay_work_user_rel set confirmed_done_work_count="
									+ " ? where work_user_rel_id = ?";
							
							
							jdbcTemplate.update(updateQuery,new Object[] {updateConfirmedDoneWorkCount,workUserRelId});
							
							if(createdWorkUserRels!=null) {
								Map<String,String> newSlices = new HashMap<String,String>();
								newSlices.put("itemId", String.valueOf(workUserRelId));
								newSlices.put("currentDoingCount", String.valueOf(doneWorkCount));
								createdWorkUserRels.add(newSlices);
							}
						});
					}
					catch(Exception e) {
						e.printStackTrace();
						confirmedUsersResult=false;
						status.setRollbackOnly();
					}
				}
			});
			
			return confirmedUsersResult;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	/**
	  * @author Byerikbol
	  * date 2020 - 03 - 18 Baybesik
	  * zusegdeh listuudiin nemelt ajluudiig n settleh 
	  * @param List<DelProductDTO> zusegdeh ajluud 
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaana  
	  * @Return List<DelProductDTO> 
	  * 
	  * */ 
	@SuppressWarnings("unchecked")
	public List<DeliveryProductDTO> setDelproductWorks(List<DeliveryProductDTO> takenDelProducts,int delStatus,long userId,String[] dateRange){
		try {
			
			String workQuery = " select \r\n" + 
					"	w.work_id as workId , \r\n" +
					"	wp.work_name as workName , \r\n" +
					"	w.rel_id as relId , \r\n" + 
					"	w.list_work_price_id as listWorkPriceId , \r\n" + 
					
					"	w.work_count as workCount ,\r\n" + 
					"	w.total_work_price as totalWorkPrice ,\r\n" + 
					"	w.done_work_count as doneWorkCount ,\r\n" + 
					"	w.work_status as workStatus\r\n" + 
					
					"from bay_delproduct_rel_work w"
					+ " left join bay_list_work_price wp on wp.id=w.list_work_price_id "
					+ " left join bay_work_user_rel wur on w.work_id=wur.work_id "
						+ " where w.rel_id = ? ";
			final String filter = " and wur.user_id = "+userId+" ";;
			String listWorkDTOPath = "com.banqtech.dto.bay.ListWorkDTO";
	        final String workersQuery =BackendMainQuery.workersQuery;
			final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
			final String myWorkJudgesQuery = BackendMainQuery.myWorkJudgesQuery;
			//System.out.println("myWorkJudgesQuery "+myWorkJudgesQuery);
			final String myWorkConfirmationsQuery=BackendMainQuery.myWorkConfirmationsQuery;
			//System.out.println("myWorkConfirmationsQuery "+myWorkConfirmationsQuery);
			takenDelProducts.parallelStream().forEach(product->{
				//found list works from db
				List<ListWorkDTO> listWorks = (List<ListWorkDTO>)coreService.findAll(delStatus==1 || delStatus==2 ?
							workQuery+filter+ " group by w.work_id " : workQuery + " group by w.work_id ",
							
							new Object[] {product.getRelId()}, listWorkDTOPath);
				
				String unconfirmedDoneCountCheckQuery = " select count(work_user_rel_id) from bay_work_user_rel where " + 
						" is_confirmed=0 and user_id = ? and done_work_count>0 and work_id= ?";
				
				String unconfirmedDoneCountQuery = " select done_work_count from bay_work_user_rel where " + 
						" is_confirmed=0 and user_id = ? and work_id= ?";
				listWorks.parallelStream().forEach(work->{
					//ene ajliig hiih humuusiig oloh
					List<ListUserDTO> worksers = (List<ListUserDTO>)coreService.findAll(workersQuery,
							new Object[] {work.getWorkId()},listUserDTOPath);
					// ene ajliin hiisen humuusiin ajil hiisen bdaliig tsag hugatsaagaarn hiisen ajliinhan toogoor olj bna 
					worksers.parallelStream().forEach(w->salaryService.workUserCalculationConsumer.accept(w, dateRange));
					//ene ajliig hiih olson humuusiig hiiheer setleh
					work.setListUsers(worksers);
					int checkCount=jdbcTemplate.queryForObject(unconfirmedDoneCountCheckQuery,new Object[] {
							userId,work.getWorkId()
					},Integer.class);
					if(checkCount>0) {
						int myUnconfirmedCount = jdbcTemplate.queryForObject(unconfirmedDoneCountQuery,
								new Object[] {userId,work.getWorkId()},
								Integer.class);
						work.setMyUnconfirmedCount(myUnconfirmedCount);
						//ene ajliih hiih nevtersen hereglegchiig shuugchidiig db gees olj bna 
						List<ListUserDTO> judges = (List<ListUserDTO>)coreService.findAll(myWorkJudgesQuery,
								new Object[] {work.getWorkId(),work.getWorkId(),userId},listUserDTOPath);
						//ene ajliin shuugchidiig setelj bgaa heseg
						work.setMyJudges(judges);
					}
					//ene ajliig hiisen batlagdaagui baigaa humuusiig ene nevtersen hereglegch batlah heregtei 
					// ter humuusiig db gees shuuj avch bna 
					List<ListUserDTO> confirmations = (List<ListUserDTO>)coreService.findAll(myWorkConfirmationsQuery,
							new Object[] {userId,work.getWorkId(),work.getWorkId(),userId},listUserDTOPath);
					//ene hunii shuuh humuusiig setelj bgaa heseg
					work.setMyConfirmations(confirmations);
				});
				//setting found works to product 
				product.setListWorks(listWorks);
				
			});
			
			return takenDelProducts;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}

