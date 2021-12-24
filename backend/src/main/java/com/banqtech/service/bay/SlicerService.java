package com.banqtech.service.bay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.config.core.BanqtechClassLoader;
import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.DeliveryWaiting;
import com.banqtech.model.bay.ListUserRel;
import com.banqtech.model.bay.ListUserRelConfirm;
import com.banqtech.model.core.User;
import com.banqtech.model.core.WareHouseProductOutRel;
import com.banqtech.service.core.BanqtechCoreService;

@Service 
@Transactional
public class SlicerService {
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionTemplate transactionTemplate;
	@PersistenceContext
    EntityManager em ;
	@Autowired
	WareHouseService wareHouseService;
	@Autowired
	public NamedParameterJdbcTemplate namedJdbcTemplate;
	@Autowired
	ListAdditionalWorkService workService;
	@Autowired
	PvhService pvhService;
	@Autowired
	AnyWorkService anyWorkService;
	private static Logger logger = LogManager.getLogger(SlicerService.class);
	/**
	 * tuhain zuseltiin ajliig  
	 * @author Byerikbol Timur 
	 * date  :  2019-03-05 Baybesik
	 * @param confirmId tuhain  batalgaajuulah objectiin id 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	@Transactional
	public boolean sendToWaitingWithReason(long deliveryId , long userId,String reason) {
		String updateQuery = " update del_delivery set is_waiting = 1 where id= ? ";
		coreService.updateRecord(updateQuery, new Object[] {deliveryId});
		
		DeliveryWaiting newWaiting = new DeliveryWaiting();
		newWaiting.setWaitingReason(reason);
		newWaiting.setDeliveryId(String.valueOf(deliveryId));
		newWaiting.setUserId(String.valueOf(userId));
		
		coreService.saveObject(newWaiting);
		
		
		return true;
		
	}
	
	/**
	 * busad humuus zussen listiig batlah 
	 * tuhain ajliig avsan humuus bugd batalsanaar aguulahaas hasalt hiigdene  
	 * @author Byerikbol Timur 
	 * date  :  2019-03-04 Baybesik
	 * @param confirmId tuhain  batalgaajuulah objectiin id 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean confirmResult = true;
	List<Map<String,String>> createdListUserRels = null;
	public boolean confirmDoneAndChargeOff(long confirmId) {
		//User loginedUser= coreService.getLoginedUser();
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String confirmQuery = " update bay_list_user_rel_confirm set "
								+ "  is_confirmed =  1  where confirm_id = ?";
						jdbcTemplate.update(confirmQuery, new Object[] {confirmId});
						String listUserRelIdQuery = " select \r\n" + 
								" rel_id as relId ,\r\n" + 
								" user_id as userId \r\n" + 
								"from bay_list_user_rel \r\n" + 
								"	where rel_id in (select list_user_rel_id from bay_list_user_rel_confirm where confirm_id = ? )  ";
						Map relMap = jdbcTemplate.queryForMap(listUserRelIdQuery, new Object[] {confirmId});
						long listUserRelId = Long.valueOf(relMap.get("relId").toString());
						long USERID = Long.valueOf(relMap.get("userId").toString());
						
						
						if(listUserRelId>0 && isActiveSlicer(listUserRelId)) {
							boolean checkConfirm = existUnconfirmed(listUserRelId);
							if(!checkConfirm) {
								createdListUserRels=new ArrayList<Map<String,String>>();
								String currentDoneCountQuery = " select done_count from bay_list_user_rel where rel_id = ? ";
								int currentDoingCount = jdbcTemplate.queryForObject(currentDoneCountQuery,new Object[] {listUserRelId},
										Integer.class);
								//for the salary calculation
								Map<String,String> newSlices =new HashMap<String,String>();
								newSlices.put("itemId", String.valueOf(listUserRelId));
								newSlices.put("currentDoingCount", String.valueOf(currentDoingCount));
								createdListUserRels=new ArrayList<>();
								createdListUserRels.add(newSlices);
								//end of the salary calculation
								
								if(!chargeOffWareHouseAndChangeStatus(listUserRelId,currentDoingCount,USERID)) {
									status.setRollbackOnly();
									confirmResult = false;
									return ;
								}
								//begining of the sliced workConfirmation
								List<Map<String,String>> resultMapList 
									=anyWorkService.createAnyWorkSalaryCalculationStuff(createdListUserRels, "list");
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
						return ;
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
	
	
	
	
	
	
	
	// ene tohioldold zussen list aguulahaas hasalt hiigdene
	// mon tuhain listiig bugd zusegdej duussan esehiig shalgaj tuhain
	// del_product_rel iin status iin uurchlunu 
	public boolean chargeOffWareHouseAndChangeStatus(long listUserRelId,int currentDoingCount,long userId) {
		try {
			String lastConfirmQuery = " update bay_list_user_rel set "
					+ "confirmed_done_count=(confirmed_done_count+done_count) ,  is_confirmed =  1  where rel_id = ?";
			jdbcTemplate.update(lastConfirmQuery, new Object[] {listUserRelId});
			String lastDoneCountQuery = "update bay_list_user_rel set "
					+ "done_count=0,is_confirmed =  1  where rel_id = ?";
			jdbcTemplate.update(lastDoneCountQuery, new Object[] {listUserRelId});
			
			String delProductIdAndDoneCountQuery = " select \r\n" + 
					"pr.product_count as productCount , \r\n" + 
					"pr.done_count as doneCount , \r\n" +
					"pr.warehouse_id as wareHouseId , \r\n" +
					"pr.product_id as productId , \r\n" +
					"pr.product_count as productCount , \r\n" +
					"pr.product_price as productPrice , \r\n" +
					"pr.id as relId , \r\n" +
					"r.confirmed_done_count as doingCount \r\n" + 
					
					"\r\n" + 
					"from bay_list_user_rel r \r\n" + 
					"left join del_deliveryproduct_rel pr on r.del_product_id=pr.id\r\n" + 
					"	where r.rel_id = ?  " ;
			//System.out.println(delProductIdAndDoneCountQuery+ " " +listUserRelId);
			Map<String,Object> map = jdbcTemplate.queryForMap(delProductIdAndDoneCountQuery,
						new Object[]{listUserRelId});
			long relId = Long.valueOf(map.get("relId").toString());
			int productCount = Integer.valueOf(map.get("productCount").toString());
			int doneCount = Integer.valueOf(map.get("doneCount").toString());
			//int doingCount = Integer.valueOf(map.get("doingCount").toString());
			
			int updatedDoneCount=doneCount+currentDoingCount;
			
			if(updatedDoneCount>0) {
				int isDone = productCount==updatedDoneCount ? 2 :
					productCount>=updatedDoneCount ? 1 : -1;
				if(isDone==-1) {
					return false;
				}
				else {
					String mainUpdateQuery = " update del_deliveryproduct_rel set done_count = ?,is_done=? where id = ? ";
					jdbcTemplate.update(mainUpdateQuery,new Object[] {updatedDoneCount,isDone,relId});
					String wareHouseId = map.get("wareHouseId").toString();
					String productId = map.get("productId").toString();
					
					double productPrice = Double.valueOf(map.get("productPrice").toString());
					
					//begining of the chargeOff from warehouse
					WareHouseProductOutRel outRel=
							wareHouseService.saveAndGetWareHouseOutHistory(wareHouseId, productId, currentDoingCount, productPrice);
					System.out.println("wareHouseChargeOfResult "+wareHouseService.chargeOffWareHouse(outRel));
					//end of the chargeOff from warehouse
					
					//end status iin oorchloh	
					String deliveryIdQuery = "select delivery_id from del_deliveryproduct_rel where id = ?";
					long deliveryId = jdbcTemplate.queryForObject(deliveryIdQuery, new Object[] {relId} ,Long.class);
					
					Map<String,Integer> statusMap = getDeliveryStatus(deliveryId);
					
					//zusegch nariin huvid 
					int listStatus = statusMap.get("deliveryStatus");
					if(listStatus==-1) {
						logger.error("list status oloh uyed aldaa garlaa");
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
					// zahialgiin pvh status oloh
					boolean isChangedPvhResult = pvhService.changeOrderPvhStatus(deliveryId);
					if(!isChangedPvhResult) {
						logger.error("pvh status oloh uyed aldaa garlaa");
						return false;
					}
					
					//busad bagiin zusegch nart mon adil zusseneer bichegdene
					
					boolean memberResult = addDoneCountToConfirmedUsers(currentDoingCount,userId,relId);
					
					if(!memberResult) {
						logger.error("busad bagiin gishuud zuzeh uyed alda garlaa");
						return false;
					}
					//client ruu medeelel ochih heseg service call
				}
			}
			else{
				logger.error("aguulahaas hasalt hiij status uurchluh uyed aldaa garlaa");
				return false;
			}
		}
		catch(Exception e) {
			
			logger.error("aguulahaas hasalt hiij status uurchluh uyed (eronhii ) aldaa garlaa");
			return false;
		}
		return true;
	}
	
	
	
	
	/**
	 * Zusegchid zussen toogoo tuhain listend oruulah 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-04 Baybesik
	 * @param userId tuhain zusegchiin id 
	 * @param long listUserRelId tuhain hereglegch list hoyoriin holbotltiin objectiin id
	 * @param int doneCount zussen too hemjee 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	public boolean saveDoneCount(long delProductId,
				int doneCount,long loginedUserId) {
		try {
			String relDoneAndListUserIdQuery = 
					"  select confirmed_done_count , "
					+" rel_id as listUserRelId from bay_list_user_rel "
							
					+ " where del_product_id = ? and user_id = ?";
			
			Map<String,Object> relMap = jdbcTemplate.queryForMap(relDoneAndListUserIdQuery,new Object[] {delProductId,loginedUserId});
			long listUserRelId = Long.valueOf(relMap.get("listUserRelId").toString());
			
			//tuhain listiin zuseltiig batlaagui bol ene uildeliig hiih bolomjgui
			//bas ene uildeliig hiih gj baigaa zusegch idevhitei baih heregtei
			if(!existUnconfirmed(listUserRelId) && isActiveSlicer(listUserRelId)) {	
				if(delProductId>0) {
					
					
					String productCountQuery = " select product_count from del_deliveryproduct_rel  where id= ? ";
					int currentProductCount = jdbcTemplate.queryForObject(productCountQuery, new Object[] {delProductId},Integer.class);
					String doneCountQuery = " select done_count from del_deliveryproduct_rel where id = ? ";
					int currentDoneCount =jdbcTemplate.queryForObject(doneCountQuery, new Object[] {delProductId},Integer.class);
					int updatedDoneCount = currentDoneCount+doneCount;
					// zussen toon odoo zusegdeegui uldsen baigaa toonoos hezeech ih baij bolohgui 
					if(currentProductCount>=updatedDoneCount) {
						int relConfirmedDoneCount = Integer.valueOf(relMap.get("confirmed_done_count").toString());
						int relUpdatedDoneCount = relConfirmedDoneCount+doneCount;
						
						if(currentProductCount>= relUpdatedDoneCount) {
							String finalUpdateQuery = " update bay_list_user_rel set done_count = ? ,is_confirmed=0 where rel_id=?";
							
							//herev ene listiig zusch baigaa uur hun baihgui bol shuud confirmed bolood 
							//aguulahaas hasalt hiigdene
							
							String lastCheckQuery = " select "
									+ "	count(rr.rel_id) "
									
									+ " from bay_list_user_rel_confirm c"
									+ " left join bay_list_user_rel r on c.list_user_rel_id=r.rel_id "
									+ " left join bay_list_user_rel rr on c.user_id=rr.user_id "
									
									+ "  where r.rel_id = ? "
									+ " and rr.is_active=1 "
									+ " and rr.user_id != ? "
									
									+ " and r.del_product_id = rr.del_product_id ";
							
							int checkCount = jdbcTemplate.queryForObject(lastCheckQuery, new Object[] {listUserRelId,loginedUserId}, Integer.class);
							
							//batalgaajuulagch baihgui esvel batlagdagsad bugd idevhugui baival
							if(checkCount==0) {
								//tuahin zusegchiin zussen toog hadgalah
								String updateQuery = " update bay_list_user_rel set confirmed_done_count="
										+ " ? , done_count = 0 , is_confirmed=1 where rel_id=? ";
								coreService.updateRecord(updateQuery, new Object[] {relUpdatedDoneCount,listUserRelId});
								
								//tuhain zusegchiin zussen toog tuhain listend hadgalah
								String productDelvieryUpdateQuery = " update del_deliveryproduct_rel set done_count = ?  where id=? ";
								coreService.updateRecord(productDelvieryUpdateQuery,
										new Object[] {updatedDoneCount,delProductId});
								String mapQuery = " select "
													+ "warehouse_id as wareHouseId , "
													+ "product_id as productId ,"
													+ "delivery_id as deliveryId ,"
													+ "product_price as productPrice "
													+ " from del_deliveryproduct_rel where id = ?";
								
								Map map = jdbcTemplate.queryForMap(mapQuery,new Object[] {delProductId});
								String wareHouseId = map.get("wareHouseId").toString();
								String productId = map.get("productId").toString();
								double productPrice = Double.valueOf(map.get("productPrice").toString());
								
								//chargeoff from wareHouse
								WareHouseProductOutRel outRel= wareHouseService.saveAndGetWareHouseOutHistory(wareHouseId, productId, doneCount, productPrice);
								wareHouseService.chargeOffWareHouse(outRel);
								
								//tuhain listiin status uurchluv
								int delProductStatus = this.getDeliveryProductStatus(delProductId).get("listResult");
								//System.out.println("ene bol listStatus " + delProductStatus);
								if(delProductStatus==-1) {
									return false;
								}
								String delProductStatusQuery = " update del_deliveryproduct_rel set is_done = ? where id=? ";
								jdbcTemplate.update(delProductStatusQuery,new Object[] {delProductStatus,delProductId});
								
								//tuhain zahialgiin zuseltiin status uurchluh
								long deliveryId =Long.valueOf(map.get("deliveryId").toString());
								Map<String,Integer> deliveryStatusMap =this.getDeliveryStatus(deliveryId);
								
								int deliveryStatus = deliveryStatusMap.get("deliveryStatus");
								
								if(deliveryStatus==-1) {
									return false;
								}
								
								//ene zusegchiig batlah humuusiin umnu ene zusegchiin zuseltiig batalsan bsang batalaagui bolgoj zasah heregtei
								this.setJudgesToUnConfirmed(listUserRelId, loginedUserId);
								
								//zusegdsen esehiin status
								String deliveryStatusQuery = " update del_delivery set list_status=? where id = ? ";
								jdbcTemplate.update(deliveryStatusQuery,new Object[] {deliveryStatus,deliveryId});
								
								// tuahin zahialaga ter chigeere duussan eseh
								if(deliveryStatusMap.containsKey("fullStatus")) {
									int fullStatus = deliveryStatusMap.get("fullStatus");
									if(fullStatus==2) {// zahialaga ter chigeere duusch baigaa yum da
										String deliveryFullStatusQuery = " update del_delivery set del_status=? where id = ? ";
										jdbcTemplate.update(deliveryFullStatusQuery,new Object[] {fullStatus,deliveryId});
									}
								}
								else {
									// hiigdej baigaa gsen ug
									String deliveryFullStatusQuery = " update del_delivery set del_status=? where id = ? ";
									jdbcTemplate.update(deliveryFullStatusQuery,new Object[] {1,deliveryId});
									
								}
								
								// zahialgiin pvh status oloh
								boolean isChangedPvhResult = pvhService.changeOrderPvhStatus(deliveryId);
								if(!isChangedPvhResult) {
									System.err.println("pvh status uurchluh uyed aldaa garalaa ");
									return false;
								}
								
								//for the salary calculation
								Map<String,String> newSlices =new HashMap<String,String>();
								newSlices.put("itemId", String.valueOf(listUserRelId));
								newSlices.put("currentDoingCount", String.valueOf(doneCount));
								List<Map<String,String>> createdListUserRels=new ArrayList<>();
								createdListUserRels.add(newSlices);
								//end of the salary calculation

								//begining of the sliced workConfirmation
								List<Map<String,String>> resultMapList 
									=anyWorkService.createAnyWorkSalaryCalculationStuff(createdListUserRels, "list");
								//end of the sliced workConfirmation
								boolean finalResult = anyWorkService.saveConfirmPeriods(resultMapList);
								if(!finalResult) {
									
									return false;
								}
								
								return true;
							}
							
							coreService.updateRecord(finalUpdateQuery,new Object[] {doneCount,listUserRelId});
							//ene zusegchiig batlah humuusiin umnu ene zusegchiin zuseltiig batalsan bsang batalaagui bolgoj zasah heregtei
							this.setJudgesToUnConfirmed(listUserRelId, loginedUserId);
							return true;
						}
					}
					
				}
			}
			
			return false;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	} 
	
	//umnu ni zussen humuusiin zuseltiig batalgaajuulsan esehiig shalgah function
	public boolean existUnconfirmed(long listUserRelId) {
		try {
			//System.out.println("listUserRelId from existsUnconfirmed method "+listUserRelId);
			String doingCountQuery = "select done_count from bay_list_user_rel where rel_id =?  ";
			int doingCount = jdbcTemplate.queryForObject(doingCountQuery,
					new Object[] {listUserRelId},Integer.class);
			
			if(doingCount>0) {
				
				String checkQuery = " select \r\n" + 
						"	count(rr.rel_id)\r\n" +
						
						"	from bay_list_user_rel_confirm c  \r\n" + 
						"	left join bay_list_user_rel r on c.list_user_rel_id=r.rel_id\r\n" + 
						"	left join banqtechcore_user u on c.user_id=u.id\r\n" + 
						"	left join bay_list_user_rel rr on u.id = rr.user_id\r\n" + 
						"	where \r\n" + 
						"		rr.is_active=1\r\n" + 
						"		and rr.del_product_id=r.del_product_id \r\n" +
						"		and c.is_confirmed=0 \r\n" + 
						"		and r.rel_id = ?";
				//System.out.println("checkQuery "+checkQuery);				
				long countResult = jdbcTemplate.queryForObject(checkQuery, new Object[] {listUserRelId},Long.class);
				boolean result = countResult==0 ? false : true;
				
				return result;
				
			}
			return false;
			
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
	 * @param delProductId tuahin zahialga listiin holboosiin objectiin id  
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean result = true;
	public boolean  takeListToUser(long userId,long delProductId) {
		try {
			//ene ajliig avah bolomjtoi eseh 
			if(!isPossibleToGetWorkOrInActive(delProductId, 1)) {
				return false;
			}
			String checkCountQuery = " select count(rel_id) from bay_list_user_rel where "
					+ " user_id = ? and del_product_id = ?";
			long count = coreService.getCountingQueryResult(checkCountQuery, new Object[] {userId,delProductId});
			if(count==0) {
				
				transactionTemplate.execute(new TransactionCallbackWithoutResult() {
					@Override
					protected void doInTransactionWithoutResult(TransactionStatus status) {
						try {
							
							
							//uuriiguu tuhain ajliig hiiheer burtgej bna
							ListUserRel newListUserRel = new ListUserRel();
							newListUserRel.setUserId(String.valueOf(userId));
							newListUserRel.setDelProductId(String.valueOf(delProductId));
							em.persist(newListUserRel);
							
							//bagiin busad gishuudiin medeelel avch bna
							String confirmQuery = " select  "
														+ " user_id as userId ,  "
														+ " rel_id as otherMembersRelId   "
														+ " from bay_list_user_rel where del_product_id = ? "
														+ " and user_id != ? and is_active = 1 group by user_id";
							List confirmUsers = jdbcTemplate.queryForList(confirmQuery,
										new Object[] {delProductId,userId});
							
							
							if(confirmUsers.size()>0) {
								for (int k = 0;k<confirmUsers.size();k++) {
									Map<String,Object> user = (Map)confirmUsers.get(k);
									String cUserId = user.get("userId").toString();
									if(cUserId!=null && !cUserId.isEmpty()) {
										//ireeduid ene hereglegch list zuseh bol edgeer zusegchid batlah yostoi
										String checkerQuery = " select count(confirm_id) from bay_list_user_rel_confirm "
												+ "	where user_id = ? and list_user_rel_id = ?";
										Object [] params = {cUserId,newListUserRel.getRelId()};
										long countResult = coreService.getCountingQueryResult(checkerQuery, params);
										if(countResult==0) {
											ListUserRelConfirm newConfirmer= new ListUserRelConfirm();
											newConfirmer.setUserId(cUserId);
											newConfirmer.setListUserRelId(String.valueOf(newListUserRel.getRelId()));
											em.persist(newConfirmer);
										}
									}
								}
							}
							// busad bagiin gishuudiin bas batalgaajuulagch 
							//long delProductId ,List<Map<String,Object>> users,long newTeamMemberId
							mapTeamUsersAsConfirmUsers(delProductId,confirmUsers,userId);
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
			if(count>0) {
				String checkerQuery  = " "
						+ " select "
						+ " is_confirmed as isConfirmed ,"
						+ " rel_id as listUserRelId ,"
						+ " is_active as isActive ,"
						+ " confirmed_done_count as confirmedDoneCount from bay_list_user_rel where user_id=? and del_product_id = ? ";
				
				Map map = jdbcTemplate.queryForMap(checkerQuery, new Object[] {userId,delProductId});
				int confirmedDoneCount = Integer.valueOf(map.get("confirmedDoneCount").toString());
				//int isConfirmed = Integer.valueOf(map.get("isConfirmed").toString());
				long listUserRelId = Long.valueOf(map.get("listUserRelId").toString());
				// herev ene zusegch umnu zuselt hiisen ba tern busad zusegchideer batalgaajij
				// aguulahaas hasalt hiisen
				// esvel busad humuusiin zusseng batalgaajuulsan bol zuer idevhigui bolno
				
				if(confirmedDoneCount > 0) { // butsaad idevhitei boloh esvel butsaad idevhigui boloh
					int isActive = Integer.valueOf(map.get("isActive").toString());
					int settingActive = isActive==1 ? 0 : 1;
					
					String updateQuery = " update bay_list_user_rel set is_active = ? where rel_id = ? ";
					coreService.updateRecord(updateQuery, new Object[] {settingActive,listUserRelId});
					return result;
				}
				
				//long userId,long delProductId
				String conditionalDeleteQuery = " delete from bay_list_user_rel_confirm where list_user_rel_id in \r\n" + 
				
						" ( select rel_id from bay_list_user_rel where del_product_id = "+delProductId+" ) and user_id = ?";
				coreService.deleteRecord(conditionalDeleteQuery, new Object[] {userId});
				
				String deleteQuery = " delete from bay_list_user_rel where " + 
										" user_id = ? and  del_product_id = ?";
				coreService.updateRecord(deleteQuery,new Object[] {userId,delProductId});
			}
			
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * shineer ajil avah esvel tur idevhigui boloh bolomjtoi eseh 
	 * @author Byerikbol Timur 
	 * date  :  2019-05-16 Baybesik
	 * @param generalWorkId ern eronhii hiih ajluudiin id ===>  delproductid (id),detaiId , workId  
	 * @return herev yag ene uildeliig hiih uyed ene ajil dr busad humuus ajil hiitsen ba terniigee busad 
	 * batalgaajuulah yostoi hunen batlaagui bol false batalsan bol true butsaana   
	 * 
	 * ymar negen aldaa garval shuud false butsaana     
	 */
	public boolean isPossibleToGetWorkOrInActive(long generalWorkId,int type) {
		try {
			String countingQuery = null;
			if(type==1) {//list
				countingQuery = "select count(rel_id) from bay_list_user_rel"
						+ " where  is_confirmed=0 and done_count>0 and del_product_id = ? ";
			}
			if(type==2) {//nemelt ajil
				countingQuery = "select count(work_user_rel_id) from bay_work_user_rel"
						+ " where  is_confirmed=0 and done_work_count>0 and work_id = ? ";
			}
			if(type==3) {//pvh naalt
				countingQuery = "select count(pvh_user_rel_id) from bay_pvh_user_rel"
						+ " where  is_confirmed=0 and done_pvh_count>0 and detail_id = ? ";
			}
			if(countingQuery!=null) {
				long countResult = coreService.getCountingQueryResult(countingQuery, new Object[] {generalWorkId});
				if(countResult==0) {
					return true;
				}
			}
			return false;
			
		}
		catch(Exception e) {
			logger.error("butsaad idevhitei boloh esvel ajil avah uyed aldaa garlaa");
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * zushed belen bolson listuudiin jagsaaltiig ajilchidiin 
	 * tsonhond avah { shine ajil bh yum bol daraalalaar zovhon negiig avna 
	 * ajiliin status n listStatus gsen filtereer avna }
	 * @author Byerikbol Timur 
	 * date  :  2019-03-04 Baybesik
	 * @param ctx  bootstrap vue jsiin grid component json object  
	 * @return OrderListDTO  
	 * 
	 * ymar negen aldaa garval shuud null    
	 */
	public OrderListDTO getOrderList(String ctx) {
		try {
			
			User loginedUser = coreService.getLoginedUser();
			JSONObject ctxObj = new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			
			int delStatus = ctxObj.getInt("delStatus");
			String statusString=null;
			if(delStatus!=-1) {
				 statusString= delStatus==0 || delStatus==1 ? 
							 "(0,1)" : "(2)";
			}
			
			else {
				statusString="(0,1)";
			}
			
			
			//System.out.println(beginPage + " " +perPage);
			String selectQuery = 
					"   select \r\n" + 
					"	d.id as deliveryId , \r\n" + 
					
					"	d.user_id as userId ,\r\n" + 
					"	d.del_status as delStatus ,\r\n" +
					"	d.list_status as listStatus ,\r\n" +
					"	d.pvh_status as pvhStatus ,\r\n" +
					"   d.total_cost as totalProductPrice , \r\n" + 
					"   d.order_number as orderNumber , \r\n" + 
					"   date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" + 
					"	w.waiting_reason as waitingReason ,\r\n" + 
					"	d.total_cash as totalCash ,\r\n" + 
					"	(select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 	
					"	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id " +
								" left join del_deliveryproduct_rel pr on d.id = pr.delivery_id\r\n" + 
								" left join bay_del_waiting w on d.id = w.delivery_id \r\n" +
								" left join bay_list_user_rel ur on pr.id = ur.del_product_id "+
								" left join bay_delproduct_rel_work wk on pr.id = wk.rel_id " +
								" left join bay_work_user_rel wur on wk.work_id = wur.work_id "
								 
								+ "where list_status in "+statusString+" ";
			
			
			
			String waitinQuery = " and d.is_waiting=0";
			if(delStatus==-1) {
				waitinQuery = " and d.is_waiting=1";
			}
			query = query+waitinQuery;
			
			String userFilter = null;
			if(delStatus==1 || delStatus==2) {
				
				userFilter=" and (case \r\n" + 
						"		when \r\n" + 
						"		 (select count(rel_id) from bay_list_user_rel where user_id="+loginedUser.getId()+" and rel_id=ur.rel_id) > 0 \r\n" + 
						"			then\r\n" + 
						"				\r\n" + 
						"				ur.user_id = "+loginedUser.getId()+"\r\n" + 
						"			\r\n" + 
						"			else \r\n" + 
						"				wur.user_id = "+loginedUser.getId()+"\r\n" + 
						"	end) ";
			}
			if(userFilter!=null) {
				query = query+userFilter;
			}
			
			String filter=ctxObj.getString("filter");
			String filterQuery = null;
			if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
					 				+ " ( UPPER(d.order_number) like UPPER('%"+filter+"%') or  "
					 				+ " UPPER(u.firstname) like UPPER('%"+filter+"%') or "
					 				+ " UPPER(u.phonenumber) like UPPER('%"+filter+"%') or "
					 				
					 				+ " UPPER(u.lastname) like UPPER('%"+filter+"%') ) ";
				 
			}
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String dateQuery = null;
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			if(!beginDate.trim().isEmpty()) {
				String dateRange = null;
				if(filterQuery!=null) {
					dateRange = endDate.isEmpty() ?
								"and date(d.created_date) ='"+beginDate+"'" :
								"and date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
				}
				else {
					
					dateRange = endDate.isEmpty() ?
							" and date(d.created_date) ='"+beginDate+"'" :
							" and date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
				}
				dateQuery = dateRange;
			}
			if(dateQuery!=null) {
				query = query + dateQuery;
			}
			String groupQuery = " group by d.id ";
			String orderQuery = "  order by d.order_number ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			
			String countQuery = "select count(*) from ("+query+") t";
		
			long recordCount = delStatus> 0 ? coreService.getCountingQueryResult(countQuery, null) : 1;
			
			String recordQuery = delStatus==0  ? query+" limit 1" :query+" limit ? , ?"; 
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = null;
			if(delStatus!=0) {
				params = new Object[]{beginPage,perPage};
			}
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        final  String  delListQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQuery");
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	        
	        final String myJudgesQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"myJudgesQuery");
	        //System.out.println("muJudgeseQuery "+ myJudgesQuery);
	        final String myConfirmationsQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"myConfirmationsQuery");
	        //System.out.println("myConfirmationsQuery "+ myConfirmationsQuery);
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(delListQuery,new Object[] {
								deliveryDTO.getDeliveryId()
					}, deliveryProductClassPath);
				
					//listiig zuseheer avsan zusegchidiig settelj bna 
					deliveryProducts.parallelStream().forEach(list->{
						List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(delListUserQuery, 
								new Object[] {list.getRelId()}, listUserDTOPath);
					list.setListUsers(listUsers);
					
				});
				//edgeer ajluudad bugded n nemelt ajiliig n ugch bna 
				deliveryProducts = workService.setDelproductWorks(deliveryProducts,delStatus,loginedUser.getId(),new String[] {beginDate,endDate});
				
				if(delStatus==1 || delStatus==2) {
					//nevtersen hereglegchiig batlah humuusiig setelj bna 
					deliveryProducts.parallelStream().forEach(list->{
						//zusegdeed batalagdaagui list baih yum bol batalgaajuulah /judges/ humuusiig setleh		
						long currentListId = list.getRelId();
						String countCheckQuery = " select count(rel_id) from bay_list_user_rel where "
								+ " done_count>0 and is_confirmed=0 and user_id = ? and del_product_id= ?";
						long checkCount = coreService.getCountingQueryResult(countCheckQuery,
								new Object[] {loginedUser.getId(),list.getRelId()});
						if(checkCount>0) {
							String unconfirmedDoneCountQuery = " select done_count from bay_list_user_rel where " + 
																	" is_confirmed=0 and user_id = ? and del_product_id= ?";
							
							int myUnconfirmedCount = jdbcTemplate.queryForObject(unconfirmedDoneCountQuery,
									new Object[] {loginedUser.getId(),list.getRelId()},
									Integer.class);
							list.setMyUnconfirmedCount(myUnconfirmedCount);
							List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(myJudgesQuery, 
									new Object[] {currentListId,currentListId,loginedUser.getId()}, listUserDTOPath);
							//zovhon nevtersen baigaa zusegchiig batlah yostoi shuugch nariin shuuj avah
							list.setMyJudges(listUsers);
						}
						//nevtersen hereglegchiin batlah humuusiig setelj bna
						List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(myConfirmationsQuery, 
								new Object[] {loginedUser.getId(),list.getRelId(),list.getRelId(),loginedUser.getId()},listUserDTOPath);
						list.setMyConfirmations(listUsers);
					});
					
					
				} 
				//zahialgiin list g setelj baigaa heseg
				if(delStatus>0) {
					List<DeliveryProductDTO> filteredProducts = new ArrayList<DeliveryProductDTO>();
					deliveryProducts.stream().forEach(p->{
						
						p.getListUsers().stream().forEach(u->{
							if(u.getUserId()==loginedUser.getId()) {
								filteredProducts.add(p);
							}
						});
						//herev ene listiig avaagui zuer listend hiigdsen ajliig avsan baij bolno
					
						p.getListWorks().stream().forEach(work->{
							work.getListUsers().stream().forEach(workUser->{
								if(workUser.getUserId()==loginedUser.getId()) {
									int checkCount=filteredProducts.stream().filter(addedList->addedList.getRelId()==work.getRelId())
									.collect(Collectors.toList()).size();
									//System.out.println(checkCount);
									if(checkCount==0) {
										filteredProducts.add(p);
									}
								}
							});
						});
					});
					deliveryDTO.setDeliveryProducts(filteredProducts);
					
					
				}
				else {
					
					deliveryDTO.setDeliveryProducts(deliveryProducts);
				}
				
			};
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("ajilchidiin tsonhond listiin jagsaalt avah uyed aldaa garlaa "+e.getMessage());
			return null;
		}
		
	}	
	
	
	public Map<String,Integer> getDeliveryStatus(long deliveryId) {
		Map<String , Integer> resultMap=null;
		try {
			resultMap = new HashMap<String,Integer>();
			String productQuery = " select id as delProductId from del_deliveryproduct_rel where delivery_id = ? ";
			List<Map<String,Object>> delProducts = jdbcTemplate.queryForList(productQuery,new Object[] {deliveryId});
			List<Map<String,Integer>> results = new ArrayList();
			
			for(Map map:delProducts) {
				long delProductId =Long.valueOf(map.get("delProductId").toString());
				Map lMap = this.getDeliveryProductStatus(delProductId);
				results.add(lMap);
			}
			int newCount=results.parallelStream().filter(doneMap->doneMap.get("listResult")==0)
					.collect(Collectors.toList()).size();
			int inProgressCount=results.parallelStream().filter(doneMap->doneMap.get("listResult")==1)
									.collect(Collectors.toList()).size();
			int completedCount=results.parallelStream().filter(doneMap->doneMap.get("listResult")==2)
					.collect(Collectors.toList()).size();
			
			int inProgressPvhCount=results.parallelStream().filter(doneMap->doneMap.get("pvhResult")==1)
									.collect(Collectors.toList()).size();
			int completedPvhCount=results.parallelStream().filter(doneMap->doneMap.get("pvhResult")==2)
					.collect(Collectors.toList()).size();
			
			if(completedPvhCount==results.size()) { // pvh ter chigeere naagaagui dussan
				resultMap.put("pvhStatus", 2);
			}
			else {
				if(inProgressPvhCount>0) {// ymar negen baidlaar naagdaj baigaa naagdaj baigaa
					resultMap.put("pvhStatus", 1);
				}
				else { // ter chigeere naagdaagui bgaa
					resultMap.put("pvhStatus",0);
				}
			}
			if(newCount==results.size()) {//ter chigeeree shine bga
				
				resultMap.put("deliveryStatus",0);
				return resultMap;
			}
			if(inProgressCount==results.size()) {//ter chigeeree hiigdej baigaa bga
				resultMap.put("deliveryStatus", 1);
				return resultMap;
			}
			if(completedCount==results.size()) {//te chigeeree  duussan
				resultMap.put("deliveryStatus",2);
				int fullCount = results.parallelStream().filter(doneMap->doneMap.containsKey("fullStatus") &&
							doneMap.get("fullStatus")==2
						)
						.collect(Collectors.toList()).size();
				if(completedCount==fullCount)
					resultMap.put("fullStatus", 2);
				return resultMap;
			}	
			//shuud hiugdej baigaa
			if(inProgressCount>0 || completedCount>0) {//ymar negen bdlaar hiigdej baigaa 
				resultMap.put("deliveryStatus",1);
			}
			return resultMap;
		}
		catch(Exception e) {
			resultMap = new HashMap<String,Integer>();
			e.printStackTrace();
			resultMap.put("deliveryStatus", -1);
			
			return resultMap;
		}
	}
	
	public Map<String,Integer> getDeliveryProductStatus(long delProductId) {
		Map<String,Integer> mapResult = null;
		try {
			
			mapResult = new HashMap<String,Integer>();
			String doneAndCountQuery = " select done_count as doneCount , product_count as "
					+ " productCount from del_deliveryproduct_rel where id = ? ";
			Map map = jdbcTemplate.queryForMap(doneAndCountQuery, new Object[] {delProductId});
			Integer doneCount = Integer.valueOf(map.get("doneCount").toString());
			Integer productCount = Integer.valueOf(map.get("productCount").toString());
			if(doneCount==0) {
				mapResult.put("listResult", 0);
				mapResult.put("pvhResult", 0);
			}
			if(doneCount>0) {
				if(doneCount==productCount) {
					String listWorkQuery = " select work_id as workId from bay_delproduct_rel_work where rel_id = ? ";
					List<Map<String,Object>> listWorks = jdbcTemplate.queryForList(listWorkQuery,new Object[] {delProductId});
					for (Map dbMap : listWorks) {
						long workId = Long.valueOf(dbMap.get("workId").toString());
						int workResult = this.getListWorkStatus(workId);
						
						if(workResult<2) {
							mapResult.put("workResult",workResult);
							break;
						}
					}
					// herev ajil ok bol
					if(!mapResult.containsKey("workResult")) {
						mapResult.put("workResult",2);
					}
					
					String listDetailQuery = " select id as detailId from bay_delproduct_rel_detail where rel_id = ? ";
					List<Map<String,Object>> listDetails = jdbcTemplate.queryForList(listDetailQuery,new Object[] {delProductId});
					
					List<Integer> pvhResults = new ArrayList<Integer>();
					
					for (Map dbMap : listDetails) {
						long detailId = Long.valueOf(dbMap.get("detailId").toString());
						int pvhResult = this.getDeliveryListPvhStatus(detailId);
						pvhResults.add(pvhResult);
					}
					int donePvhCount = pvhResults.stream().filter(r->r==2).collect(Collectors.toList()).size();
					int inProgress = pvhResults.stream().filter(r->r==2).collect(Collectors.toList()).size();
					
					if(donePvhCount==listDetails.size()) {// ene listiin buh pvh naagdaj dussan
						mapResult.put("pvhResult", 2);
					}
					else {
						if(inProgress>0) {
							mapResult.put("pvhResult", 1);
						}
						else {
							mapResult.put("pvhResult", 0);
						}
					}
					if(!mapResult.containsKey("pvhResult")) {
						mapResult.put("pvhResult", 0);
					}
					
					if(mapResult.get("workResult")==2) {
						mapResult.put("listResult", 2);
					}
					else{
						mapResult.put("listResult", 1);
					}
					if(mapResult.get("workResult")==2 && mapResult.get("pvhResult")==2) {
						mapResult.put("fullStatus", 2);
					}
					return mapResult;
				}
				
				mapResult.put("pvhResult", 0);
				mapResult.put("listResult", 1);
				
				return mapResult;
			}
			
			mapResult.put("pvhResult", 0);
			mapResult.put("listResult", 0);
			return mapResult;
		}
		catch(Exception e) {
			mapResult = new HashMap<String,Integer>();
			logger.error("zahialsan listiin statusiig olhod aldaa garlaa "+e.getMessage());
			e.printStackTrace();
			System.err.println("LIST status oloh uyed aldaa garlaa");
			mapResult.put("listResult",-1);
			return mapResult;
		}
		
	}
	public int getListWorkStatus(long workId) {
		try {
			String doneAndCountQuery = " select work_count as workCount , done_work_count as "
					+ " doneWorkCount from bay_delproduct_rel_work where work_id = ? ";
			
			Map map = jdbcTemplate.queryForMap(doneAndCountQuery, new Object[] {workId});
			
			Integer doneWorkCount = Integer.valueOf(map.get("doneWorkCount").toString());
			Integer workCount = Integer.valueOf(map.get("workCount").toString());
			if(doneWorkCount==0) {
				return 0;
			}
			if(doneWorkCount>0) {
				if(doneWorkCount==workCount) {
					return 2;
				}
				return 1;
			}
			System.err.println("WORK status oloh uyed aldaa garlaa");
			return -1;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("zahialgiin listiin hiigdej ajluudiin status oloh uyed aldaa garlaa");
			return -1;
		}
	}
	
	public int getDeliveryListPvhStatus(long detailId) {
		try {
			String doneAndCountQuery = " select done_count as doneCount , product_count as "
					+ " productCount from bay_delproduct_rel_detail where id = ? ";
			Map map = jdbcTemplate.queryForMap(doneAndCountQuery, new Object[] {detailId});
			
			Integer doneCount = Integer.valueOf(map.get("doneCount").toString());
			Integer productCount = Integer.valueOf(map.get("productCount").toString());
			
			//System.out.println("pvhDoneCount "+doneCount);
			//System.out.println("pvhProductCount "+productCount);
			
			if(doneCount==0) {
				return 0;
			}
			if(doneCount>0) {
				if(doneCount==productCount) {
					return 2;
				}
				return 1;
			}
			System.err.println("PVH status oloh uyed aldaa garlaa");
			return -1;
		}
		catch(Exception e) {
			logger.error("zahialsan listiin pvhgiin statusiin oloh uyed aldaa garlaa "+e.getMessage());
			e.printStackTrace();
			return -1;
		}
	}
	//solution 2
	public boolean mapTeamUsersAsConfirmUsers(long delProductId ,List<Map<String,Object>> users,long newTeamMemberId) {
		try {
			users.parallelStream().forEach(map->{
				long otherMemberRelId = Long.valueOf(map.get("otherMembersRelId").toString());
				String checkerQuery = " select count(confirm_id) from bay_list_user_rel_confirm "
						+ "	where user_id = ? and list_user_rel_id = ?";
				Object [] params = {newTeamMemberId,otherMemberRelId};
				
				
				
				long countResult = coreService.getCountingQueryResult(checkerQuery, params);
				if(countResult==0) {
					ListUserRelConfirm newConfirmer= new ListUserRelConfirm();
					newConfirmer.setUserId(String.valueOf(newTeamMemberId));
					newConfirmer.setListUserRelId(String.valueOf(otherMemberRelId));
					coreService.saveObject(newConfirmer);
				}
			});
			return true;
			

		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	public boolean setJudgesToUnConfirmed(long listUserRelId , long loginedUserId) {
		try {
			String judgesQuery = " 	select user_id as userId from bay_list_user_rel_confirm \r\n" + 
					"			where list_user_rel_id = ? and user_id != ? and is_confirmed=1 ";
			
			List<Map<String,Object>> judges = jdbcTemplate.queryForList(judgesQuery , new Object[] {listUserRelId,loginedUserId});
			String updateQuery = " update bay_list_user_rel_confirm set is_confirmed=0 where user_id =? ";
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
	  * tuhain zusegdsen zuseltiig batalsan bagiin  busad gishuuded hamt zusseneer 
	  * toogiin oruulah
	  * @param doneCount zussen too
	 
	  * @delProductId tuhain zahialgiin zusegdsen listiin id  
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud false butsaana aldaag hevlene 
	  * @Return true
	  * 
	  * */ 
	boolean confirmedUsersResult = true;
	public boolean addDoneCountToConfirmedUsers(int doneCount ,long userId,long delProductId) {
		try {
			
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String memberQuery = " select \r\n" + 
								"rel_id as listUserId \r\n" + 
								"from bay_list_user_rel \r\n" + 
								"	where\r\n" + 
								"	del_product_id = ? and is_active=1 \r\n" +
									"	and user_id!=? ";
						
						List<Map<String,Object>> members = 
								jdbcTemplate.queryForList(memberQuery,new Object[] {delProductId,userId});
						members.parallelStream().forEach(member ->{
							long listUserRelId = Long.valueOf(member.get("listUserId").toString());
							String currentConfirmedDoneCountQuery = " select confirmed_done_count from bay_list_user_rel where rel_id = ? ";
							
							int currentConfirmedDoneCount = jdbcTemplate.queryForObject(currentConfirmedDoneCountQuery,
									new Object[] {listUserRelId} ,Integer.class);
							int updateConfirmedDoneCount = currentConfirmedDoneCount+doneCount;
							
							String updateQuery = " update bay_list_user_rel set confirmed_done_count="
									+ " ? where rel_id = ?";
							jdbcTemplate.update(updateQuery,new Object[] {updateConfirmedDoneCount,listUserRelId});
							
							if(createdListUserRels!=null) {
								Map<String,String> newSlices = new HashMap<String,String>();
								newSlices.put("itemId", String.valueOf(listUserRelId));
								newSlices.put("currentDoingCount", String.valueOf(doneCount));
								
								createdListUserRels.add(newSlices);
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
	boolean waitingResult=false;		
	public boolean setOrderToWaitingMode(long deliveryId,int isWait,String waitingReason) {
		try {
			long loginedUserId = coreService.getLoginedUser().getId();
			boolean validate = isWait==1 ?
					waitingReason==null || waitingReason.isEmpty() ? false : true 
					: true;
			
			if(validate) {
				transactionTemplate.execute(new TransactionCallbackWithoutResult() {
					@Override
					protected void doInTransactionWithoutResult(TransactionStatus status) {
						try {
							jdbcTemplate.update("delete from bay_del_waiting where delivery_id=?",new Object[] {deliveryId});
							
							String insertLoanOutQuery = "insert into "
									+ "	bay_del_waiting"
									+ "(waiting_reason,"
									+ "delivery_id,"
									+ "user_id,"
									+ "is_wait)"
									
									+ " values ( "
										+ ":waitingReason,"
										+ ":deliveryId,"
										+ ":userId,"
										+ ":isWait )";
							SqlParameterSource sqlParams = new MapSqlParameterSource()
							.addValue("waitingReason",waitingReason)
							.addValue("deliveryId",deliveryId)
							.addValue("userId",loginedUserId)
							.addValue("isWait",isWait);
							namedJdbcTemplate.update(insertLoanOutQuery,sqlParams);
							jdbcTemplate.update("update del_delivery set is_waiting=? where id=?",new Object[] {isWait,deliveryId});
							waitingResult=true;
						}
						catch(Exception e) {
							e.printStackTrace();
							status.setRollbackOnly();
						}
					}
				});
			}
			return waitingResult;
		}
		catch(Exception e) {
			e.printStackTrace();
			return waitingResult;
		}
	}
	
	public boolean isActiveSlicer (long listUserRelId) {
		try {
			//tuhain hereglegch maanni idevhtei zusegch uu gdegiig bas shalgah heregtei shde 
			String isActiveQuery =" select is_active from bay_list_user_rel where rel_id = ? ";
			int isActive= jdbcTemplate.queryForObject(isActiveQuery,new Object[] {listUserRelId},Integer.class);
			return isActive==1 ? true :false;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	public List getCurrentUserSlicedListCount(String beginDate , String endDate) {
		String sql = " select \r\n"
				+ "	pc.cat_name as catName ,\r\n"
				+ "	sum(l.confirmed_done_count) as doneCount  \r\n"
				+ "	\r\n"
				+ "from bay_list_user_rel l\r\n"
				+ "	left join del_deliveryproduct_rel dp on l.del_product_id=dp.id\r\n"
				+ "	left join del_delivery_product p on p.id = dp.product_id\r\n"
				+ "	left join bay_product_category pc on p.cat_id = pc.id \r\n"
				+ "	left join banqtechcore_user u on l.user_id=u.id\r\n"
				+ "		where u.id = ? and date(l.modi_date) >= ? and date(l.modi_date) <= ?\r\n"
				+ "		\r\n"
				+ "			group by pc.id order by pc.cat_name ";
		
		return jdbcTemplate
				.queryForList(sql,new Object[] {coreService.getLoginedUser().getId(),beginDate,endDate});
	}
	
}
