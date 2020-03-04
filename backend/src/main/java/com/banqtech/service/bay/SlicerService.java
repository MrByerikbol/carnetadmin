package com.banqtech.service.bay;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;
import com.banqtech.config.core.BanqtechClassLoader;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.DeliveryWaiting;
import com.banqtech.model.bay.ListUserRel;
import com.banqtech.model.bay.ListUserRelConfirm;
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
	public boolean confirmDoneAndChargeOff(long confirmId) {
		try {
			System.out.println("za da ingeed ulger ehelsen shvv");
			
			transactionTemplate.execute(new TransactionCallbackWithoutResult() {
				@Override
				protected void doInTransactionWithoutResult(TransactionStatus status) {
					try {
						String confirmQuery = " update bay_list_user_rel_confirm set is_confirmed =  1  where confirm_id";
						jdbcTemplate.update(confirmQuery, new Object[] {confirmId});
						// ene zuselt buren batalgaajih eseh , mon tuhain list uuriinhen status oloh 
						String listUserRelIdQuery = " select \r\n" + 
								"rel_id\r\n" + 
								"from bay_list_user_rel \r\n" + 
								"	where rel_id in (select list_user_rel_id from bay_list_user_rel_confirm where confirm_id = ? )  ";
						
						long listUserRelId = jdbcTemplate.queryForObject(listUserRelIdQuery, new Object[] {confirmId},Long.class);
						if(listUserRelId>0) {
							String doneListConfirmQuery =  " update bay_del_user_rel set is_confirmed = 1 where rel_id=? ";
							jdbcTemplate.update(doneListConfirmQuery,new Object[] {listUserRelId});
							boolean checkConfirm = existUnconfirmed(listUserRelId);
							
							if(!checkConfirm) {
								// ene tohioldold zussen list aguulahaas hasalt hiigdene
								// mon tuhain listiig bugd zusegdej duussan esehiig shalgaj tuhain
								// del_product_rel iin status iin uurchlunu
								
								String delProductIdAndDoneCountQuery = " select \r\n" + 
										"pr.product_count as productCount , \r\n" + 
										"pr.done_count as doneCount , \r\n" +
										"pr.warehouse_id as wareHouseId , \r\n" +
										"pr.product_id as productId , \r\n" +
										"pr.product_count as productCount , \r\n" +
										"pr.product_price as productPrice , \r\n" +
										"pr.id as relId , \r\n" +
										"r.done_count as doingCount \r\n" + 
										"\r\n" + 
										"from bay_list_user_rel r \r\n" + 
										"left join del_deliveryproduct_rel pr on r.del_product_id=pr.id\r\n" + 
										"	where r.rel_id = ?  " ;
								
								Map<String,Object> map = jdbcTemplate.queryForObject(delProductIdAndDoneCountQuery,
											new Object[]{listUserRelId},Map.class);
								long relId = Long.valueOf(map.get("relId").toString());
								int productCount = Integer.valueOf(map.get("productCount").toString());
								int doneCount = Integer.valueOf(map.get("doneCount").toString());
								int doingCount = Integer.valueOf(map.get("doingCount").toString());
								int updatedDoneCount=doneCount+doingCount;
								if(updatedDoneCount>0) {
									int isDone = productCount==updatedDoneCount ? 2 :
										productCount<updatedDoneCount ? 1 : -1;
									if(isDone==-1) {
										status.setRollbackOnly();
										confirmResult=false;
									}
									else {
										String mainUpdateQuery = " update del_product_rel set done_count = ?,is_done=? where id = ? ";
										jdbcTemplate.update(mainUpdateQuery,new Object[] {doingCount,isDone,relId});
										String wareHouseId = map.get("wareHouseId").toString();
										String productId = map.get("productId").toString();
										
										double productPrice = Double.valueOf(map.get("productPrice").toString());
										
										//end aguulahaas hasalt hiine
										WareHouseProductOutRel outRel=
												wareHouseService.saveAndGetWareHouseOutHistory(wareHouseId, productId, doingCount, productPrice);
										System.out.println("wareHouseChargeOfResult "+wareHouseService.chargeOffWareHouse(outRel));
										
										 
										
										//client ruu medeelel ochih heseg service call
									}
								}
								else{
									System.err.println("aldaa uusch zaaval rollback hiih shaardlagatai");
									status.setRollbackOnly();
									confirmResult=false;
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
	public boolean saveDoneCount(long listUserRelId,
				int doneCount) {
		try {
			// tuhain listiin zuseltiig batlaagui bol ene uildeliig hiih bolomjgui
			
			if(!existUnconfirmed(listUserRelId)) {
				String delProductIdQuery = " select del_product_id from bay_list_user_rel where rel_id = ? ";
				long delProductId = Long.valueOf(
						coreService.getCurrentFieldQuery(delProductIdQuery, new Object[] {listUserRelId}));
				if(delProductId>0) {
					// zussen toon odoo zusegdeegui uldsen baigaa toonoos hezeech ih baij bolohgui 
					String productCountQuery = " select product_count from del_deliveryproduct_rel  where id= ? ";
					int currentProductCount = Integer.valueOf(
							coreService.getCurrentFieldQuery(productCountQuery, new Object[] {delProductId}));
					String doneCountQuery = " select done_count from del_deliveryproduct_rel where id = ? ";
					
					int currentDoneCount = Integer.valueOf(coreService.getCurrentFieldQuery(doneCountQuery,
								new Object[] {delProductId}));
					int updatedDoneCount = currentDoneCount+doneCount;
					
					if(currentProductCount<=updatedDoneCount) {
						String relDoneCountQuery = " select done_count from bay_list_user_rel where rel_id ";
						int relDoneCount = Integer.valueOf(
								coreService.getCurrentFieldQuery(relDoneCountQuery,new Object[] {listUserRelId}));
						int relUpdatedDoneCount = relDoneCount+doneCount;
						
						if(currentProductCount>= relUpdatedDoneCount) {
							String finalUpdateQuery = " update bay_list_user_rel set done_count = ? where rel_id = ? ";
							coreService.updateRecord(finalUpdateQuery,new Object[] {relUpdatedDoneCount,listUserRelId});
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
			String checkQuery = " select \r\n" + 
					"	count(confirm_id)\r\n" + 
					"	from bay_list_user_rel_confirm where  is_confirmed=0 and list_user_rel_id ? ";
			long countResult = coreService.getCountingQueryResult(checkQuery, new Object[] {listUserRelId});
			
			boolean result = countResult==0 ? false : true;
			return result;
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
	public boolean takeListToUser(long userId,long delProductId) {
		try {
			String checkCountQuery = " select count(rel_id) from bay_list_user_rel where "
					+ " user_id = ? ,  del_product_id = ?";
			long count = coreService.getCountingQueryResult(checkCountQuery, new Object[] {userId,delProductId});
			
			
			if(count==0) {
				transactionTemplate.execute(new TransactionCallbackWithoutResult() {
					@Override
					protected void doInTransactionWithoutResult(TransactionStatus status) {
						try {
							//bagiin busad gishuudiin medeelel avch bna
							String confirmQuery = " select  "
														+ " user_id as userId   "
														+ " from bay_list_user_rel where del_product_id = ? ";  
							//uuriiguu tuhain ajliig hiiheer burtgej bna
							ListUserRel newListUserRel = new ListUserRel();
							newListUserRel.setUserId(String.valueOf(userId));
							newListUserRel.setDelProductId(String.valueOf(delProductId));
							em.persist(newListUserRel);
							
							List confirmUsers = jdbcTemplate.queryForList(confirmQuery,
										new Object[] {delProductId});
							
							if(confirmUsers.size()>0) {
								for (int k = 0;k<confirmUsers.size();k++) {
									Map<String,Object> user = (Map)confirmUsers.get(k);
									String userId = user.get("userId").toString();
									if(userId!=null && !userId.isEmpty()) {
										//ireeduid ene hereglegch list zuseh bol edgeer zusegchid batlah yostoi
										String checkerQuery = " select count(cofirm_id) from bay_list_user_rel_confirm "
												+ "	where user_id = ? and list_user_id = ?";
										Object [] params = {userId,newListUserRel.getRelId()};
										long countResult = coreService.getCountingQueryResult(checkerQuery, params);
										if(countResult==0) {
											ListUserRelConfirm newConfirmer= new ListUserRelConfirm();
											newConfirmer.setUserId(userId);
											newConfirmer.setListUserRelId(String.valueOf(newListUserRel.getRelId()));
											
											em.persist(newConfirmer);
											
										}
									}
								}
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
			if(count>0) {
				String deleteQuery = " delete from bay_list_user_rel where " + 
										" user_id = ? ,  del_product_id = ?";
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
	 * zushed belen bolson listuudiin jagsaaltiig ajilchidiin 
	 * tsonhond avah { shine ajil bh yum bol daraalalaar zovhon negiig avna 
	 * ajiliin status n dStatus gsen filtereer avna }
	 * @author Byerikbol Timur 
	 * date  :  2019-03-04 Baybesik
	 * @param ctx  bootstrap vue jsiin grid component json object  
	 * @return OrderListDTO  
	 * 
	 * ymar negen aldaa garval shuud null    
	 */
	public OrderListDTO getOrderList(String ctx) {
		try {
			JSONObject ctxObj = new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			int delStatus = ctxObj.getInt("delStatus");
			 
			
			//System.out.println(beginPage + " " +perPage);
			String selectQuery = 
					"   select \r\n" + 
					"	d.id as deliveryId , \r\n" + 
					"	d.is_loan as isLoan ,\r\n" + 
					"	d.user_id as userId ,\r\n" + 
					"   d.total_cost as totalProductPrice , \r\n" + 
					"   d.order_number as orderNumber , \r\n" + 
					"   date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" + 
					"	d.total_cash as totalCash ,\r\n" + 
					"	(select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 	
					"	CONCAT_WS('-',u.lastname,u.lastname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id where del_status = "+delStatus+" ";
			 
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
							" where date(d.created_date) ='"+beginDate+"'" :
							" where date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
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
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = delStatus==0 ? query+" limit 1" :query+" limit ? , ?"; 	
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = null;
			if(delStatus>0) {
				params = new Object[]{beginPage,perPage};
			}
		
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        final String  delListQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQuery");
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(delListQuery,new Object[] {
								deliveryDTO.getDeliveryId()
					}, deliveryProductClassPath);
				
		
				//zahialgiin list g setelj baigaa heseg
				deliveryDTO.setDeliveryProducts(deliveryProducts);
			};
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			logger.error("ajilchidiin tsonhond listiin jagsaalt avah uyed aldaa garlaa "+e.getMessage());
			return null;
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
