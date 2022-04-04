package com.banqtech.service.bay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.banqtech.config.core.BanqtechClassLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.bay.PvhKusokDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.DelProductDetailUserRel;
import com.banqtech.model.bay.DelProductDetailUserRelConfirm;
import com.banqtech.model.core.User;
import com.banqtech.model.core.WareHouseProductOutRel;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;
@Service
public class PvhService {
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
	private static Logger logger = LogManager.getLogger(PvhService.class);
	@Autowired
	SlicerService slicerService;
	@Autowired
	ListAdditionalWorkService workService;
	@Autowired 
	PvhKusokService pvhKusokService;
	@Autowired 
	AnyWorkService anyWorkService;
	@Autowired 
	SalaryCalculationService salaryCalculationService;
	/**
	 * busad humuusiin pvh naasan ajliig batlah 
	 * tuhain ajliig naah humuus bugd batalsanaar pvhgiin naah metrees hasagdana  
	 * @author Byerikbol Timur 
	 * date  :  2019-03-20 Baybesik
	 * @param pvhConfirmId tuhain  batalgaajuulah objectiin id 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean confirmResult = true;
	List<Map<String,String>> createdPvhUserRels =null;
	public boolean confirmDonePvh(long pvhConfirmId) {
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						
						String confirmQuery = " update bay_pvh_user_rel_confirm set "
								+ "  is_confirmed =  1  where pvh_confirm_id = ?";
						//bagiinha gishuunii naasan pvh batalah
						jdbcTemplate.update(confirmQuery, new Object[] {pvhConfirmId});
						
						 
						String pvhUserRelIdQuery = " select \r\n" + 
								" pvh_user_rel_id as pvhUserRelId ,\r\n" +
								" detail_id as detailId ,\r\n" +
								" user_id as userId \r\n" + 
								
								"from bay_pvh_user_rel \r\n" +
								
								"	where pvh_user_rel_id "
								
								+ " in (select pvh_user_rel_id from bay_pvh_user_rel_confirm where pvh_confirm_id = ? )  ";
						
						Map relMap = jdbcTemplate.queryForMap(pvhUserRelIdQuery, new Object[] {pvhConfirmId});
						 
						long pvhUserRelId = Long.valueOf(relMap.get("pvhUserRelId").toString());
						//batlagdaj baigaa hunii ID 
						long userId = Long.valueOf(relMap.get("userId").toString());
						//hiigdsen pvh giin ID
						long detailId = Long.valueOf(relMap.get("detailId").toString());
						
						//batlagdaj baigaa naagch maani idevhitei esehiin shaglaj bna  
						String isActiveQuery =" select is_active from bay_pvh_user_rel where pvh_user_rel_id = ? ";
						int isActive= jdbcTemplate.queryForObject(isActiveQuery,new Object[] {pvhUserRelId},Integer.class);
						
						if(pvhUserRelId>0 && isActive==1) {
							boolean checkConfirm = existUnconfirmed(pvhUserRelId);
							
							// ene naalt buren batlagdah eseh , mon tuhain pvh giin status iin oloh
							//uuriinhen status oloh
							if(!checkConfirm) {
								// ene tohioldold tuhain naalt uuruu batlagdnaa 
								//for the salary calculation
								String currentDoneCountQuery = " select done_pvh_count from bay_pvh_user_rel where pvh_user_rel_id = ? ";
								int currentDoingCount = jdbcTemplate.queryForObject(currentDoneCountQuery,new Object[] {pvhUserRelId},
										Integer.class);

								//for the salary calculation
								Map<String,String> newGlues =new HashMap<String,String>();
								newGlues.put("itemId", String.valueOf(pvhUserRelId));
								newGlues.put("currentDoingCount", String.valueOf(currentDoingCount));
								createdPvhUserRels=new ArrayList<>();
								createdPvhUserRels.add(newGlues);
								//end of the salary calculation
								if(!chargeOffWareHouseAndChangeStatus(pvhUserRelId,currentDoingCount,userId)) {
									status.setRollbackOnly();
									confirmResult = false;
									return ;
								}
								//begining of the sliced workConfirmation
								List<Map<String,String>> resultMapList 
									=anyWorkService.createAnyWorkSalaryCalculationStuff(createdPvhUserRels, "pvh");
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
	
	// ene tohioldold naasan pvh aguulahaas hasalt hiigdene
	// mon tuhain listiig bugd naagdaj duussan esehiig shalgaj tuhain
	// bay_delproduct_rel_detail iin status iin uurchlunu 
	public boolean chargeOffWareHouseAndChangeStatus(long pvhUserRelId,int currentDoingCount,long userId) {
		try {
			String lastConfirmQuery = " update bay_pvh_user_rel set "
					+ "confirmed_done_pvh_count=(confirmed_done_pvh_count+done_pvh_count) ,  is_confirmed =  1"
					+ "  where pvh_user_rel_id = ?";
			jdbcTemplate.update(lastConfirmQuery, new Object[] {pvhUserRelId});
			
			String glueInfoQuery = 
					" select done_pvh_count as donePvhCount,detail_id as detailId "+
					" from bay_pvh_user_rel where pvh_user_rel_id = ? ";
			Map<String,Object> glueInfo = jdbcTemplate.queryForMap(glueInfoQuery,new Object[] {pvhUserRelId});
			int currentDoingPvhCount = Integer.valueOf(glueInfo.get("donePvhCount").toString());
			long detailId = Long.valueOf(glueInfo.get("detailId").toString());
			
			String lastDoneCountQuery = "update bay_pvh_user_rel set "
					+ "done_pvh_count=0,is_confirmed =  1  where pvh_user_rel_id = ?";
			jdbcTemplate.update(lastDoneCountQuery, new Object[] {pvhUserRelId});
			
			String isKusokQuery = " select is_kusok from bay_delproduct_rel_detail where id= ? ";
			int isKusok = jdbcTemplate.queryForObject(isKusokQuery, new Object[] {detailId},Integer.class);
			
			String delProductDetailQuery = null ;
			if(isKusok==0) {
				delProductDetailQuery="select \r\n" + 
							" r.delivery_id as deliveryId, \r\n" +
							" pvh.product_count as productCount, \r\n" +
							" pvh.warehouse_id as wareHouseId, \r\n" +
							" pvh.product_price as productPrice, \r\n" +
							" pvh.product_id as productId, \r\n" +
							" pvh.done_count as doneCount \r\n" +
							
							" from \r\n" + 
							" del_deliveryproduct_rel r \r\n" + 
							" left JOIN\r\n" + 
							" bay_delproduct_rel_detail pvh on r.id=pvh.rel_id\r\n" +
							
							" left join bay_pvh_user_rel pur on pvh.id = pur.detail_id\r\n" + 
							" where pur.pvh_user_rel_id = ?"; 
			}
			else {
				delProductDetailQuery="select \r\n" + 
						" pvh.product_count as productCount, \r\n" +
						" pvh.warehouse_id as wareHouseId, \r\n" +
						" pvh.product_price as productPrice, \r\n" +
						" pvh.product_id as productId, \r\n" +
						" pvh.done_count as doneCount \r\n" +
						" from \r\n" + 
						" bay_delproduct_rel_detail pvh \r\n" +
						" left join bay_pvh_user_rel pur on pvh.id = pur.detail_id\r\n" + 
						" where pur.pvh_user_rel_id = ?"; 
			}
			
			//System.out.println(delProductIdAndDoneCountQuery+ " " +listUserRelId);
			Map<String,Object> map = jdbcTemplate.queryForMap(delProductDetailQuery,
						new Object[]{pvhUserRelId});
			
			
			int productCount = Integer.valueOf(map.get("productCount").toString());
			int doneCount = Integer.valueOf(map.get("doneCount").toString());
			String productId = map.get("productId").toString();
			String wareHouseId = map.get("wareHouseId").toString();
			Double productPrice = Double.valueOf(map.get("productPrice").toString());
			
			long deliveryId = isKusok==0 ? Long.valueOf(map.get("deliveryId").toString()) : 0;
			
			//int doingCount = Integer.valueOf(map.get("doingCount").toString());
			
			int updatedDoneCount=doneCount+currentDoingPvhCount;
			
			if(updatedDoneCount>0) {
				int pvhStatus = productCount==updatedDoneCount ? 2 :
					productCount>=updatedDoneCount ? 1 : -1;
					
				if(pvhStatus==-1) {
					return false;
				}
				else {
					String mainUpdateQuery = " update bay_delproduct_rel_detail set done_count = ?,is_done=? where id = ? ";
					jdbcTemplate.update(mainUpdateQuery,new Object[] {updatedDoneCount,pvhStatus,detailId});
					if(isKusok==0) {
						Map<String,Integer> statusMap = slicerService.getDeliveryStatus(deliveryId);
						//zusegch nariin huvid 
						int listStatus = statusMap.get("deliveryStatus");
						
						if(listStatus==-1) {
							System.err.println("aldaa uusch zaaval rollback hiih shaardlagatai");
							return false;
						}
						else {
							String deliveryUpdateQuery = " update del_delivery set del_status = ? where id = ? ";
							// end undsen zahialgiin status uurchilj bna 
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
					else {
						String kusokIdQuery = " select pvh_kusok_id from bay_delproduct_rel_detail where id = ? ";
						long kusokId =jdbcTemplate.queryForObject(kusokIdQuery,new Object[] {detailId},Long.class);
						int kusokStatus = pvhKusokService.getPvhKusokStatus(kusokId);
						if(kusokStatus==-1) {
							System.err.println("kusok pvh giin status oloh uyed aldaa garlaa");
							return false;
						}
						else {//change the kusok status 
							String kusokStatusQuery = "update bay_pvh_kusok set kusok_status = ? where kusok_id = ?";
							jdbcTemplate.update(kusokStatusQuery,new Object[] {kusokStatus,kusokId});
							//busad bagiin naag nart mon 
							//adil naasnaar bichelt hiigdene
							boolean memberResult = addDoneCountToConfirmedUsers(currentDoingPvhCount,userId,detailId);
							if(memberResult) {
								//client ruu medeelel ochih heseg service call
							}
						}
						
						
					}
					WareHouseProductOutRel outRel=
							wareHouseService.saveAndGetWareHouseOutHistory(wareHouseId, productId, currentDoingCount, productPrice);
					System.out.println("wareHouseChargeOfResult "+wareHouseService.chargeOffWareHouse(outRel));
					if(isKusok==0) {
						boolean isChangedPvhResult = changeOrderPvhStatus(deliveryId);
						if(!isChangedPvhResult) {
							System.err.println("pvhStatus uurchluh uyed aldaa garlaa");
							return false;
						}
						
						//busad bagiin naagch nart mon 
						//adil naasnaar bichelt hiigdene
						boolean memberResult = addDoneCountToConfirmedUsers(currentDoingPvhCount,userId,detailId);
						if(memberResult) {
							//client ruu medeelel ochih heseg service call
						}
						if(!memberResult) {
							return false;
							
						}
					}
				}
			}
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * Zusegchid zussen toogoo tuhain listend oruulah 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-16 Baybesik
	 * @param userId tuhain zusegchiin id 
	 * @param long pvhUserRelId tuhain zusegch ajil hoyoriin holbotltiin objectiin id
	 * @param int doneCount zussen too hemjee 
	 * @return true  herev aldaa uusvel false 
	 * 
	 * @throws any type of exception    
	 */
	boolean saveAndDoneResult=true;
	public boolean saveDonePvhCount(long detailId,
				int donePvhCount,long loginedUserId) {
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String relDoneAndPvhUserIdQuery = 
								" select "
								+ " confirmed_done_pvh_count, "
								+ " pvh_user_rel_id as pvhUserRelId"
								+ " from bay_pvh_user_rel  "
									+ " where detail_id = ? and user_id = ?";
						
						Map<String,Object> relMap = jdbcTemplate.queryForMap(relDoneAndPvhUserIdQuery,new Object[] {detailId,loginedUserId});
						long pvhUserRelId = Long.valueOf(relMap.get("pvhUserRelId").toString());
						
						//ene pvh umnu busad naagch nar naasan bsaniig batalaagui bgaa bol ene uildeliig hiih
						// bolomjgui
						if(!existUnconfirmed(pvhUserRelId)) {
							
							if(detailId>0) {
								
								
								String productCountQuery = " select product_count from bay_delproduct_rel_detail  where id= ? ";
								int currentProductCount = jdbcTemplate.queryForObject(productCountQuery, new Object[] {detailId},Integer.class);
								
								String doneProductQuery = " select done_count from bay_delproduct_rel_detail where id = ? ";
								int currentDoneCount = jdbcTemplate.queryForObject(doneProductQuery, new Object[] {detailId},Integer.class);
								int updatedDoneCount = currentDoneCount+donePvhCount;
								// hiih yostoi ajliin too hiigdsen ajliin too bolon odoo
								//hiih toonii niilberees hezeech ers ih baij bolohgui
								
								if(currentProductCount>=updatedDoneCount) {
									
									int relConfirmedDonePvhCount = Integer.valueOf(relMap.get("confirmed_done_pvh_count").toString());
									int relUpdatedDonePvhCount = relConfirmedDonePvhCount+donePvhCount;
									
									if(currentProductCount>= relUpdatedDonePvhCount) {
										String finalUpdateQuery = " update bay_pvh_user_rel"
												+ " set done_pvh_count = ? ,is_confirmed=0 where pvh_user_rel_id=?";
										//herev ene ajliig hiih , batlah uur hun bhgui
										//bol shuud confirmed bolood 
										//shuud hiigdsen too ene hun dr bichegdej bas status n shalgahdah asuudal yarigdana
										//nevtersen hereglegchiin hiisen batlah shuugchidiig toolj bna 
										String lastCheckQuery = " select "
												+ "	count(rr.pvh_user_rel_id) "
												+ " from bay_pvh_user_rel_confirm c"
												+ " left join bay_pvh_user_rel r on c.pvh_user_rel_id=r.pvh_user_rel_id "
												+ " left join bay_pvh_user_rel rr on c.user_id=rr.user_id "
												
												+ "  where r.pvh_user_rel_id = ? "
												+ " and rr.is_active=1 "
												+ " and rr.user_id != ? "
												+ " and r.detail_id = rr.detail_id ";
										
										long checkCount = jdbcTemplate.queryForObject(lastCheckQuery, new Object[] {pvhUserRelId,loginedUserId}, Long.class);
										if(checkCount==0) { // shuugch baihgui esvel bsanch bugd idevhigui bval 
											//tuahin zusegchiin hiisen ajliin toog hadaglah
											String updateQuery = " update bay_pvh_user_rel set confirmed_done_pvh_count="
													
													+ " ? , done_pvh_count = 0 , is_confirmed=1 where pvh_user_rel_id=? ";
											coreService.updateRecord(updateQuery, new Object[] {relUpdatedDonePvhCount,pvhUserRelId});
											//for the salary calculation
											Map<String,String> newGlues =new HashMap<String,String>();
											newGlues.put("itemId", String.valueOf(pvhUserRelId));
											newGlues.put("currentDoingCount", String.valueOf(donePvhCount));
											List<Map<String,String>> createdPvhUserRels=new ArrayList<>();
											createdPvhUserRels.add(newGlues);
											//end of the salary calculation
											
											//begining of the glued workConfirmation
											List<Map<String,String>> resultMapList 
												=anyWorkService.createAnyWorkSalaryCalculationStuff(createdPvhUserRels, "pvh");
											//end of the sliced workConfirmation
											boolean finalResult = anyWorkService.saveConfirmPeriods(resultMapList);
											if(!finalResult) {
												status.setRollbackOnly();
												saveAndDoneResult=false;
												return ;
											}
											//end of the glued workConfirmation
											
											//tuhain zusegchiin zussen toog tuhain ajild hadgalah
											String productDelvieryUpdateQuery = " update bay_delproduct_rel_detail set done_count = ?  where id=? ";
											coreService.updateRecord(productDelvieryUpdateQuery,
													new Object[] {updatedDoneCount,detailId});
											
											String isKusokQuery = " select is_kusok from bay_delproduct_rel_detail where id = ? ";
											int isKusok =jdbcTemplate.queryForObject(isKusokQuery,new Object[] {detailId},Integer.class);
											
											//tuhain hiigdej baigaa ajliin status uurchluh
											//tuhain zahialgiin zuseltiin status uurchluh
											//tuhain zahialgiin status uurchluh
											String delProductDetailQuery = null;
											if(isKusok==0) {
												delProductDetailQuery="select \r\n" + 
														" r.delivery_id as deliveryId, \r\n" +
														" d.product_count as productCount, \r\n" +
														" d.warehouse_id as wareHouseId, \r\n" +
														" d.product_id as productId, \r\n" +
														" d.product_price as productPrice, \r\n" +
														" d.done_count as doneCount \r\n" +
														" from \r\n" + 
														" del_deliveryproduct_rel r \r\n" + 
														" left JOIN\r\n" + 
														" bay_delproduct_rel_detail d on r.id=d.rel_id\r\n" + 
														" left join bay_pvh_user_rel pur on d.id = pur.detail_id\r\n" + 
														" where d.id = ?"; 
											}
											else {
												delProductDetailQuery="select \r\n" + 
														
														" d.product_count as productCount, \r\n" +
														" d.warehouse_id as wareHouseId, \r\n" +
														" d.product_id as productId, \r\n" +
														" d.product_price as productPrice, \r\n" +
														" d.done_count as doneCount \r\n" +
														" from \r\n" + 
														 
														" bay_delproduct_rel_detail d \r\n" + 
														" left join bay_pvh_user_rel pur on d.id = pur.detail_id\r\n" + 
														" where d.id = ?"; 
											}
											//System.out.println(delProductIdAndDoneCountQuery+ " " +listUserRelId);
											Map<String,Object> map = jdbcTemplate.queryForMap(delProductDetailQuery,
														new Object[]{detailId});
											
											int productCount = Integer.valueOf(map.get("productCount").toString());
											long deliveryId = isKusok==0 ? Long.valueOf(map.get("deliveryId").toString()) : 0; 
											String wareHouseId=map.get("wareHouseId").toString();
											String productId=map.get("productId").toString();
											Double productPrice=Double.valueOf(map.get("productPrice").toString());
											WareHouseProductOutRel outRel=
													wareHouseService.saveAndGetWareHouseOutHistory(wareHouseId, productId, donePvhCount, productPrice);
											System.out.println("wareHouseChargeOfResult "+wareHouseService.chargeOffWareHouse(outRel));
											
											if(updatedDoneCount>0) {
												int pvhStatus = productCount== updatedDoneCount? 2 :
													productCount>=updatedDoneCount ? 1 : -1;
													
												if(pvhStatus==-1) {
													//System.out.println("endl ireed bna lda ");
													status.setRollbackOnly();
													saveAndDoneResult=false;
												}
												else {
													String mainUpdateQuery = " update bay_delproduct_rel_detail set done_count = ?,is_done=? where id = ? ";
													jdbcTemplate.update(mainUpdateQuery,new Object[] {updatedDoneCount,pvhStatus,detailId});
													
													if(isKusok==0) {
														Map<String,Integer> statusMap = slicerService.getDeliveryStatus(deliveryId);
														//zusegch nariin huvid 
														int listStatus = statusMap.get("deliveryStatus");
														if(listStatus==-1) {
															System.err.println("aldaa uusch zaaval rollback hiih shaardlagatai");
															status.setRollbackOnly();
															saveAndDoneResult=false;
														}
														else {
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
														
														
														boolean isChangedPvhResult = changeOrderPvhStatus(deliveryId);
														if(!isChangedPvhResult) {
															System.err.println("pvhStatus uurchluh uyed aldaa garlaa");
															status.setRollbackOnly();
															saveAndDoneResult=false;
														}
													}
													else {
														String kusokIdQuery = " select pvh_kusok_id from bay_delproduct_rel_detail where id = ? ";
														long kusokId =jdbcTemplate.queryForObject(kusokIdQuery,new Object[] {detailId},Long.class);
														int kusokStatus = pvhKusokService.getPvhKusokStatus(kusokId);
														if(kusokStatus==-1) {
															System.err.println("kusok pvh giin status oloh uyed aldaa garlaa");
															status.setRollbackOnly();
															saveAndDoneResult=false;
														}
														else {//change the kusok status 
															String kusokStatusQuery = "update bay_pvh_kusok set kusok_status = ? where kusok_id = ?";
															jdbcTemplate.update(kusokStatusQuery,new Object[] {kusokStatus,kusokId});
														}
													}
												}
											}
										}
										else {
											jdbcTemplate.update(finalUpdateQuery,new Object[] {relUpdatedDonePvhCount,pvhUserRelId});
											//ene zusegchiig batlah humuusiin umnu ene zusegchiin hiisen ajliig batalsan bsang batalaagui bolgoj zasah heregtei
											setJudgesToUnConfirmed(pvhUserRelId, loginedUserId);
										}
										
									}
								}
							}
						}
					}
					catch(Exception e) {
						e.printStackTrace();
						System.err.println("aldaa suusch rollBack hiij bna ");
						status.setRollbackOnly();
						saveAndDoneResult=false;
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
	public boolean existUnconfirmed(long pvhUserRelId) {
		try {
			String doingCountQuery = "select done_pvh_count from bay_pvh_user_rel where pvh_user_rel_id =?  ";
			int doingCount = jdbcTemplate.queryForObject(doingCountQuery,
					new Object[] {pvhUserRelId},Integer.class);
			
			if(doingCount>0) {
				
				String checkQuery = " select \r\n" + 
						"	count(rr.pvh_user_rel_id)\r\n" +
						
						"	from bay_pvh_user_rel_confirm c  \r\n" + 
						"	left join bay_pvh_user_rel r on c.pvh_user_rel_id=r.pvh_user_rel_id\r\n" + 
						"	left join banqtechcore_user u on c.user_id=u.id\r\n" + 
						"	left join bay_pvh_user_rel rr on u.id = rr.user_id\r\n" + 
						"	where \r\n" + 
						"		rr.is_active=1\r\n" + 
						"		and rr.detail_id=r.detail_id \r\n" +
						"		and c.is_confirmed=0 \r\n" + 
						"		and r.pvh_user_rel_id = ?";
				long countResult = coreService.getCountingQueryResult(checkQuery, new Object[] {pvhUserRelId});
				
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
	public boolean  takePvhToUser(long userId,long detailId) {
		try {
			//ene ajliig avah bolomjtoi eseh 
			if(!slicerService.isPossibleToGetWorkOrInActive(detailId, 3)) {
				return false;
			}
			//umnu ene hun ene pvh g avsan esehiig shalgaj bna 
			String checkCountQuery = " select count(pvh_user_rel_id) from bay_pvh_user_rel where "
					+ " user_id = ? and detail_id = ?";
			long count = coreService.getCountingQueryResult(checkCountQuery, new Object[] {userId,detailId});
			
			
			if(count==0) { // herev avaagui bol ene ajliig uurtuu avna 
				transactionTemplate.execute(new TransactionCallbackWithoutResult() {
					@Override
					protected void doInTransactionWithoutResult(TransactionStatus status) {
						try {
							//bagiin busad gishuudiin medeelel avch bna
							String confirmQuery = " select  "
														+ " user_id as userId,   "
														+ " pvh_user_rel_id as pvhUserRelId   "
														+ " from bay_pvh_user_rel where detail_id = ? "
														
														+ " and user_id != ? and is_active = 1";
							
							//uuriiguu tuhain ajliig hiiheer burtgej bna
							DelProductDetailUserRel newDelProductDetailUserRel = new DelProductDetailUserRel();
							
							newDelProductDetailUserRel.setUserId(String.valueOf(userId));
							newDelProductDetailUserRel.setDetailId(String.valueOf(detailId));
							newDelProductDetailUserRel.setIsActive(1);
							em.persist(newDelProductDetailUserRel);
							
							List confirmUsers = jdbcTemplate.queryForList(confirmQuery,
										new Object[] {detailId,userId});
							
							
							if(confirmUsers.size()>0) {
								for (int k = 0;k<confirmUsers.size();k++) {
									Map<String,Object> user = (Map)confirmUsers.get(k);
									//bagiin busad gishuud n shineer ene ajliig avch bgaa hunii shuugchid buyu batlah humuus bolno
									String cUserId = user.get("userId").toString();
									
									if(cUserId!=null && !cUserId.isEmpty()) {
										
										//ireeduid ene hereglegch list zuseh bol edgeer zusegchid batlah yostoi
										String checkerQuery = " select count(pvh_confirm_id) from bay_pvh_user_rel_confirm "
												+ "	where user_id = ? and pvh_user_rel_id = ?";
										
										Object [] params = {cUserId,newDelProductDetailUserRel.getDetailId()};
										int countResult = jdbcTemplate.queryForObject(checkerQuery, params,Integer.class);
										
										if(countResult==0) {
											DelProductDetailUserRelConfirm newConfirmer= new DelProductDetailUserRelConfirm();
											newConfirmer.setUserId(cUserId);
											newConfirmer.setPvhUserRelId(String.valueOf(newDelProductDetailUserRel.getPvhUserRelId()));
											em.persist(newConfirmer);
										}
									}
								}
								
								mapTeamUsersAsConfirmUsers(detailId,confirmUsers,userId);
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
						+ " pvh_user_rel_id as pvhUserRelId ,"
						
						+ " is_active as isActive ,"
						+ " confirmed_done_pvh_count as confirmedDonePvhCount from bay_pvh_user_rel where user_id=? and detail_id = ? ";
				
				Map map = jdbcTemplate.queryForMap(checkerQuery, new Object[] {userId,detailId});
				
				int confirmedDonePvhCount = Integer.valueOf(map.get("confirmedDonePvhCount").toString());
				//int isConfirmed = Integer.valueOf(map.get("isConfirmed").toString());
				long pvhUserRelId = Long.valueOf(map.get("pvhUserRelId").toString());
				
				//System.out.println("ene heseg dr l ajilahgu bna isConfirmed : "+isConfirmed+" confirmedDoneCount : "+confirmedDoneCount+" " );
				// herev ene zusegch umnu zuselt hiisen ba tern busad zusegchideer batalgaajij
				// aguulahaas hasalt hiisen bol zuer idevhigui bolno
				if(confirmedDonePvhCount > 0) {
					int isActive = Integer.valueOf(map.get("isActive").toString());
					int settingActive = isActive==1 ? 0 : 1;
					String updateQuery = " update bay_pvh_user_rel set is_active = ? where pvh_user_rel_id = ? ";
					coreService.updateRecord(updateQuery, new Object[] {settingActive,pvhUserRelId});
					return result;
				}
				
				//long userId,long delProductId
				// ene ajliig hiih busad ajilchidiig shuuh buyu confirm hiih bolomjuud n hasagdah heregtei 
				String conditionalDeleteQuery = " delete from bay_pvh_user_rel_confirm where pvh_user_rel_id in \r\n" + 
						" ( select pvh_user_rel_id from bay_pvh_user_rel where detail_id = "+detailId+" ) and user_id = ?";
				
				
				coreService.deleteRecord(conditionalDeleteQuery, new Object[] {userId});
				
				String deleteQuery = " delete from bay_pvh_user_rel where " + 
										" pvh_user_rel_id = ?";
				coreService.updateRecord(deleteQuery,new Object[] {pvhUserRelId});
			}
			
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	//ene shineer ajil avch baigaa hereglegch umnu ni ene bagt bgaa busad zusegch 
	//nariin shuugch shuugch boloh function 
	public boolean mapTeamUsersAsConfirmUsers(long delProductDetailId, List<Map<String,Object>> users , long newTeamMemberId ) {
		
		try {
			users.parallelStream().forEach(map->{
				long otherPvhUserRelId = Long.valueOf(map.get("pvhUserRelId").toString());
				String checkerQuery = " select count(pvh_confirm_id) from bay_pvh_user_rel_confirm "
						+ "	where user_id = ? and pvh_user_rel_id = ?";
				Object [] params = {newTeamMemberId,otherPvhUserRelId};
				long countResult = coreService.getCountingQueryResult(checkerQuery, params);
				// ene shineer ajil avch baigaa hereglegch umnu ni ene bagt bgaa busad zusegch 
				//nariin shuugch baigaagui baih heregtei
				
				if(countResult==0) {
					DelProductDetailUserRelConfirm newPvhConfirmer= new DelProductDetailUserRelConfirm();
					newPvhConfirmer.setUserId(String.valueOf(newTeamMemberId));
					newPvhConfirmer.setPvhUserRelId(String.valueOf(otherPvhUserRelId));
					coreService.saveObject(newPvhConfirmer);
				}
			});
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean setJudgesToUnConfirmed(long pvhUserRelId , long loginedUserId) {
		try {
			String judgesQuery = " 	select user_id as userId from bay_pvh_user_rel_confirm \r\n" + 
					"			where pvh_user_rel_id = ? and user_id != ? and is_confirmed=1 ";
			
			
			List<Map<String,Object>> judges = jdbcTemplate.queryForList(judgesQuery , new Object[] {pvhUserRelId,loginedUserId});
			
			String updateQuery = " update bay_pvh_user_rel_confirm set is_confirmed=0 where user_id =? ";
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
	  * date 2020 - 03 - 20
	  * tuhain hiigdsen naaltiig batalsan bagiin  busad gishuuded hamt hiiseneer 
	  * toogiin oruulah
	  * @param doneCount naasan too
	  * @param tuhain zahialgiin naasan ajliin id  
	  * @param userId tuhain batlagdaj baigaa naagchiin id 
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud false butsaana aldaag hevlene 
	  * @Return true
	  * 
	  * */ 
	
	boolean confirmedUsersResult=true;
	public boolean addDoneCountToConfirmedUsers(int doneCount ,long userId,long detailId) {
		try {
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String memberQuery = " select \r\n" + 
								"pvh_user_rel_id as pvhUserRelId \r\n" +
								
								"from bay_pvh_user_rel \r\n" + 
								"	where\r\n" + 
								"	detail_id = ? and is_active=1\r\n" + 
								"	and user_id!=? ";
						
						List<Map<String,Object>> members = 
								jdbcTemplate.queryForList(memberQuery,new Object[] {detailId,userId});
						
						
						members.parallelStream().forEach(member ->{
							long pvhUserRelId = Long.valueOf(member.get("pvhUserRelId").toString());
							
							String currentConfirmedDonePvhCountQuery = " select confirmed_done_pvh_count "
									+ "	from bay_pvh_user_rel where pvh_user_rel_id = ? ";
							
							int currentConfirmedDonepPvhCount = jdbcTemplate.queryForObject(currentConfirmedDonePvhCountQuery,
									new Object[] {pvhUserRelId} ,Integer.class);
							
							int updatedConfirmedDonePvhCount = currentConfirmedDonepPvhCount+doneCount;
							
							String updateQuery = " update bay_pvh_user_rel set confirmed_done_pvh_count="
									+ " ? where pvh_user_rel_id = ?";
							
							
							jdbcTemplate.update(updateQuery,new Object[] {updatedConfirmedDonePvhCount,pvhUserRelId});
							if(createdPvhUserRels!=null) {
								Map<String,String> newGlues = new HashMap<String,String>();
								newGlues.put("itemId", String.valueOf(pvhUserRelId));
								newGlues.put("currentDoingCount", String.valueOf(doneCount));
								createdPvhUserRels.add(newGlues);
							}
						});
					}
					catch (Exception e) {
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
	 * naahad belen bolson listuudiin jagsaaltiig ajilchidiin 
	 * tsonhond avah { shine ajil bh yum bol daraalalaar zovhon negiig avna 
	 * ajiliin status n listStatus gsen filtereer avna }
	 * @author Byerikbol Timur 
	 * date  :  2019-03-20 /zutgeseer bid end irlee/ Baybesik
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
								" left join bay_work_user_rel wur on wk.work_id = wur.work_id " +
								
								" left join bay_delproduct_rel_detail ld on pr.id = ld.rel_id " +
								" left join bay_pvh_user_rel pur on ld.id = pur.detail_id " 
								 
								+ "where list_status in (1,2)  and ld.is_done in "+statusString+" ";
			
			
			if(delStatus==0) {
				query = query + " and del_status<2 ";
			}
			
			String waitinQuery = " and d.is_waiting=0";
			if(delStatus==-1) {
				waitinQuery = " and d.is_waiting=1";
			}
			query = query+waitinQuery;
			
			String userFilter = null;
			if(delStatus==1 || delStatus==2) {
				
				userFilter=" and  pur.user_id = " +loginedUser.getId()+ " ";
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
	        final String  delListQueryForPVH = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQueryForPVH");
	        
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	        
	    
	        
	        
	        
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(delListQueryForPVH,new Object[] {
								deliveryDTO.getDeliveryId()
					}, deliveryProductClassPath);
				
				//listiig zuseheer avsan zusegchidiig settelj bna 
				deliveryProducts.parallelStream().forEach(list->{
					List<ListUserDTO> listUsers = (List<ListUserDTO>)coreService.findAll(delListUserQuery, 
							new Object[] {list.getRelId()}, listUserDTOPath);
					list.setListUsers(listUsers);
					
				});
				//listuudiin nemelt ajiliin setleh 
				deliveryProducts = workService.setDelproductWorks(deliveryProducts,0,loginedUser.getId(),new String[] {beginDate,endDate});
				
				//listduudiin pvh g setleh
				deliveryProducts=setDelproductDetails(deliveryProducts, delStatus,loginedUser.getId(),null);
				//zusegdeh listiin setelsen
				
				deliveryDTO.setDeliveryProducts(deliveryProducts);

			};
		
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			
			GridDataDTO gridData=null;
			int lastChecker=orderList.parallelStream().filter(o->o.getDeliveryProducts().size()>0).collect(Collectors.toList()).size();
			
			if(lastChecker>0) {
				gridData= new GridDataDTO(orderList, recordCount);
			}
			else{
				gridData= new GridDataDTO(new ArrayList(),0);
			}
			
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("ajilchidiin tsonhond listiin jagsaalt avah uyed aldaa garlaa "+e.getMessage());
			return null;
		}
		
	}	
	
	/**
	  * @author Byerikbol
	  * date 2020 - 03 - 21 Baybesik
	  * zusegdeh listuudiin pvhnuudiig a settleh 
	  * @param List<DelProductDTO> zusegdeh ajluud 
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaana  
	  * @Return List<DelProductDTO> 
	  * 
	  * */ 
	String listDetailDTOPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
    final String pvhWorkersQuery =BackendMainQuery.pvhWorkersQuery;
	final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	final String myPvhJudgesQuery = BackendMainQuery.myPvhJudgesQuery;
	final String myPvhConfirmationsQuery=BackendMainQuery.myPvhConfirmationsQuery;
	String unconfirmedDoneCountCheckQuery = " select count(pvh_user_rel_id) from bay_pvh_user_rel where " + 
			" is_confirmed=0 and user_id = ? and done_pvh_count>0 and detail_id= ?";
	
	String unconfirmedDoneCountQuery = " select done_pvh_count from bay_pvh_user_rel where " + 
			" is_confirmed=0 and user_id = ? and done_pvh_count>0 and detail_id= ?";
	
	public List<DeliveryProductDTO>
		setDelproductDetails
			(List<DeliveryProductDTO> takenDelProducts,int delStatus,long userId,String[] dateRange){
		try {
			final String beginDate = dateRange==null ? null : dateRange[0];
			final String endDate = dateRange==null ? null : dateRange[1];
			
			String pvhQuery = " select \r\n" + 
					"	d.id as detailId , \r\n" +
					"	pc.color_name as colorName , \r\n" +
					"	pm.measure_name as measureName , \r\n" +
					"	d.rel_id as relId , \r\n" + 
					"	d.product_count as productCount ,\r\n" + 
					"	d.done_count as doneCount ,\r\n" + 
					"	d.is_done pvhStatus\r\n" + 
					
					"from bay_delproduct_rel_detail d"
					+ " left join del_delivery_product p on d.product_id=p.id "
					+ " left join bay_product_color pc on p.color_id=pc.id "
					+ " left join bay_product_measure pm on p.measure_id=pm.id "
					+ " left join bay_pvh_user_rel pur on d.id=pur.detail_id ";
			
			String whereQuery = dateRange ==null ? "\r\n where d.rel_id = ? " : "\r\n "
					+  "where date(pur.modi_date)>=? and date(pur.modi_date)<=? and d.rel_id = ? ";
			pvhQuery = pvhQuery + whereQuery;
			
			final String filter = " and pur.user_id = "+userId+" ";
			final String lastQuery = pvhQuery;
			takenDelProducts.parallelStream().forEach(product->{
				Object[] params= dateRange ==null ? new Object[] {product.getRelId()} : new Object[] {beginDate,endDate,product.getRelId()};
				//found pvh from db
				@SuppressWarnings("unchecked")
				List<DelProductRelDetailDTO> listDetails = (List<DelProductRelDetailDTO>)coreService.findAll(
							delStatus==1 || delStatus==2 ?
							lastQuery+filter+ " group by d.id " : lastQuery + " group by d.id ",
							params, listDetailDTOPath);
				
				final Map<String,Object> map= new HashMap<String,Object>();
				map.put("userId", userId);
				if(dateRange!=null) {
					map.put("dateRange", new Object[] {beginDate,endDate});
				}
				listDetails.forEach(l->pvhConsumer.accept(l, map));
				//setting found pvhs  to product 
				product.setRelDetails(listDetails);
				
			});
			
			return takenDelProducts;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public List<PvhKusokDTO>
	setKusokDetails
		(List<PvhKusokDTO> takenDelProducts,long userId,String[] dateRange){
		try {
			final String beginDate = dateRange==null ? null : dateRange[0];
			final String endDate = dateRange==null ? null : dateRange[1];
			
			String pvhQuery = " select \r\n" + 
					"	d.id as detailId , \r\n" +
					"	pc.color_name as colorName , \r\n" +
					"	pm.measure_name as measureName , \r\n" +
					"	d.pvh_kusok_id as pvhKusokId , \r\n" + 
					"	d.product_count as productCount ,\r\n" + 
					"	d.done_count as doneCount ,\r\n" + 
					"	d.is_done pvhStatus\r\n" + 
					
					" from bay_delproduct_rel_detail d"
					+ " left join del_delivery_product p on d.product_id=p.id "
					
					+ " left join bay_product_color pc on p.color_id=pc.id "
					+ " left join bay_product_measure pm on p.measure_id=pm.id "
					+ " left join bay_pvh_user_rel pur on d.id=pur.detail_id ";
			
			String whereQuery = dateRange ==null ? "\r\n where d.pvh_kusok_id = ? " : "\r\n "
				
					+  "where date(pur.modi_date)>=? and date(pur.modi_date)<=? and d.pvh_kusok_id = ? ";
			pvhQuery = pvhQuery + whereQuery;
			
			final String filter = " and pur.user_id = "+userId+" ";
			final String lastQuery = pvhQuery;
			takenDelProducts.parallelStream().forEach(kusok->{
				
				Object[] params= dateRange ==null ? new Object[] {kusok.getKusokId()} : new Object[] {beginDate,endDate,kusok.getKusokId()};
				//found pvh from db
				@SuppressWarnings("unchecked")
				List<DelProductRelDetailDTO> listDetails = (List<DelProductRelDetailDTO>)coreService.findAll(
							lastQuery+filter+ " group by d.id ",
							params, listDetailDTOPath);
				final Map<String,Object> map= new HashMap<String,Object>();
				map.put("userId", userId);
				if(dateRange!=null) {
					map.put("dateRange", new Object[] {beginDate,endDate});
				}
				listDetails.forEach(l->pvhConsumer.accept(l, map));
				//setting found pvhs  to product 
				kusok.setRelDetails(listDetails);
				
			});
			
			return takenDelProducts;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	@SuppressWarnings("unchecked")
	BiConsumer<DelProductRelDetailDTO,Map<String,Object>> pvhConsumer = (pvh,params)->{
		long userId = Long.valueOf(params.get("userId").toString());
		
		Object[] dateRange = params.get("dateRange")==null ? null :  (Object[])params.get("dateRange");
		//System.out.println("maybe "+ dateRange[0]);
		final String[] dateArray=
			dateRange!=null ? new String[] {dateRange[0].toString(),dateRange[1].toString()} : null;
		
		
		//ene ajliig hiih humuusiig oloh
		List<ListUserDTO> pvhWorkers = (List<ListUserDTO>)coreService.findAll(pvhWorkersQuery,
				new Object[] {pvh.getDetailId()},listUserDTOPath);
		
		// ene ajilchid herev naalt hiisen bol naasan bdlaiig n confirm hiisen humuusiig hiih heregtei
		pvhWorkers.parallelStream().forEach(w->salaryCalculationService.pvhCalculationConsumer.accept(w, dateArray));
		
		//ene ajliig hiih olson humuusiig hiiheer setleh
		pvh.setListUsers(pvhWorkers);
		
		int checkCount=jdbcTemplate.queryForObject(unconfirmedDoneCountCheckQuery,new Object[] {
				userId,pvh.getDetailId()
		},Integer.class);
		
		if(checkCount>0) {
			int myUnconfirmedCount = jdbcTemplate.queryForObject(unconfirmedDoneCountQuery,
					new Object[] {userId,pvh.getDetailId()},
					Integer.class);
					
			pvh.setMyUnconfirmedCount(myUnconfirmedCount);
			//ene ajliih hiih nevtersen hereglegchiig shuugchidiig db gees olj bna 
			List<ListUserDTO> judges = (List<ListUserDTO>)coreService.findAll(myPvhJudgesQuery,
					new Object[] {pvh.getDetailId(),pvh.getDetailId(),userId},listUserDTOPath);
			//System.out.println("myPvhJudgesQuery "+myPvhJudgesQuery);
			//ene ajliin shuugchidiig setelj bgaa heseg
			pvh.setMyJudges(judges);
		}
		//ene ajliig hiisen batlagdaagui baigaa humuusiig ene nevtersen hereglegch batlah heregtei 
		// ter humuusiig db gees shuuj avch bna 
		List<ListUserDTO> confirmations = (List<ListUserDTO>)coreService.findAll(myPvhConfirmationsQuery,
				new Object[] {userId,pvh.getDetailId(),pvh.getDetailId(),userId},listUserDTOPath);
		//System.out.println("myPvhConfirmationsQuery "+myPvhConfirmationsQuery);
		//ene hunii shuuh humuusiig setelj bgaa heseg
		pvh.setMyConfirmations(confirmations);
	};
	// change order pvh status 
	public boolean changeOrderPvhStatus(long deliveryId) {
		try {
			int pvhStatus = 0;
			Map<String,Integer> statusMap=slicerService.getDeliveryStatus(deliveryId);
			System.out.println(new Gson().toJson(statusMap));
			if(statusMap.containsKey("pvhStatus")) {
				pvhStatus=statusMap.get("pvhStatus");
			}
			if(pvhStatus>0) {
				String listStatusUpdateQuery = " update del_delivery set pvh_status= ? where id = ?  ";
				jdbcTemplate.update(listStatusUpdateQuery,new Object[] {pvhStatus,deliveryId});
				
			}
			return true;
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
}
