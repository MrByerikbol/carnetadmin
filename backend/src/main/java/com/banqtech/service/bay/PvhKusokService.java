package com.banqtech.service.bay;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.banqtech.config.core.BanqtechClassLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.dto.bay.OrderUserDTO;
import com.banqtech.dto.bay.PvhKusokDTO;
import com.banqtech.dto.bay.PvhKusokListDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.bay.PvhKusok;
import com.banqtech.model.core.WareHouseProductOutRel;
import com.banqtech.service.core.BanqtechCoreService;

@Service 
@Transactional
public class PvhKusokService {
	private static Logger logger = LogManager.getLogger(PvhKusokService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	BackendOrderService orderService;
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionTemplate transactionTemplate;
	@Autowired
	WareHouseService wareHouseService;
	/**
	 * tuhain pvh kusokiig db-d hadgalah esvel db-d baigaa iin olood zasah
	 * @author Byerikbol Timur 
	 * date  :  2019-02-26 Baybesik
	 * @param PvhKusokDTO 
	 * @return herev tuhain kusokiig zahialsan client olodhgui baival shuud false butsna PvhKusokDTO giin userId gaarn olj bn  
	 * ugui true
	 * ymar negen aldaa garval shuud false    
	 */
	public boolean saveOrUpdateKusokPvh(PvhKusokDTO pvhKusokDTO) {
		try {
			String countQuery = " select count(*) from banqtechcore_user where id=? ";
			long checkerCount = coreService.getCountingQueryResult(countQuery, new Object[] {pvhKusokDTO.getUserId()});
			PvhKusok newPvhKusok = null;
			if(pvhKusokDTO.getUserId()>0 && checkerCount==1) {
				
				long kusokId = pvhKusokDTO.getKusokId();
				if(kusokId>0) {
					String hql = "from PvhKusok where id = ?0";
					newPvhKusok=(PvhKusok)coreService.getCurrentById(hql,kusokId);
				}
				else {
					newPvhKusok=new PvhKusok();
				}
			}
			else {
				return false;
			}
			
			newPvhKusok.setUserId(String.valueOf(pvhKusokDTO.getUserId()));
			newPvhKusok.setTakenCostByCard(pvhKusokDTO.getTakenCostByCard());
			newPvhKusok.setTakenCostByCash(pvhKusokDTO.getTakenCostByCash());
			newPvhKusok.setTotalKusokPrice(this.getTotalPriceOfPvh(pvhKusokDTO.getRelDetails()));
			if(newPvhKusok.getKusokId()==0) {
				coreService.saveObject(newPvhKusok);
				
			}
			else {
				coreService.updateObject(newPvhKusok);
			}
			LocalDate localDate = LocalDate.now();
			String orderNumber = String.valueOf(localDate.getYear()).concat(new DecimalFormat("000000").format(newPvhKusok.getKusokId()));
			String setOrderNumberQuery = " update bay_pvh_kusok set order_number = ? where kusok_id = ? ";
			coreService.updateRecord(setOrderNumberQuery, new Object[] {orderNumber,newPvhKusok.getKusokId()});
			
			System.out.println("this is very important "+ newPvhKusok.getKusokId());
			for(DelProductRelDetailDTO pvh : pvhKusokDTO.getRelDetails()) {
				DelProductDetail newKusok = orderService.getRelDetail(pvh);
				newKusok.setPvhKusokId(String.valueOf(newPvhKusok.getKusokId()));
				newKusok.setIsKusok(1);
				
				boolean isKusokSaved=newKusok.getId()>0 ? coreService.saveObject(newKusok) : coreService.updateObject(newKusok);
				System.out.println("isKusokSaved :"+isKusokSaved);
			}
			return true;
			
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("pvh kusok hadgalah , esvel zasah uyed aldaa uuslee "+e.getMessage());
			return false;
		}
	}
	/**
	 * tuhain pvh kusokiig niit uniin dung oloh
	 * @author Byerikbol Timur 
	 * date  :  2019-02-26 Baybesik
	 * @param List<DelProductRelDetailDTO> clientaas damjij orj irsen kusok pvhnuud  
	 * @return pvhnuudiin niilberiig olood butsaana  
	 * 
	 * ymar negen aldaa garval shuud false    
	 */
	public double getTotalPriceOfPvh(List<DelProductRelDetailDTO> pvhs) {
		try {
			
			Double sum = pvhs
					.stream()
					.map(pvh->pvh.getTotalPrice())
					.reduce(Double.valueOf(0), Double::sum);
			
			return sum;
		}
		catch(Exception e) {
			
			logger.error("pvhnuudiin urtugiin "
					+ " niilberiig oloh uyed aldaa garlaa "+ e.getMessage());
			return 0;
		}
	}
	/**
	 * db d kusokiin jagsaaltiig uzeh
	 * @author Byerikbol Timur 
	 * date  :  2019-02-27 Baybesik
	 * @param vuejs grid ctx json object  
	 * @return PvhKusokListDTO  
	 * @version 1.0
	 * ymar negen aldaa garval shuud null    
	 */
	public PvhKusokListDTO getPvhKusokListDTO(String ctx) {
		try {
			String pvhKusokDTOPath = "com.banqtech.dto.bay.PvhKusokDTO";
			String relDetailClassPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
			
			 //System.out.println("ctx "+ctx);
			JSONObject ctxObj = new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			String filter=ctxObj.getString("filter");
			int dStatus = ctxObj.getInt("dStatus");
			String dStatusStr = dStatus==-1 ? "(0,1,2)" : "("+dStatus+")";
			
			String selectQuery = " select  \r\n" + 
					"		k.kusok_id as kusokId,\r\n" + 
					"		k.user_id as userId,\r\n" +
					"		k.kusok_status as kusokStatus ,\r\n" +
					
					"		k.order_number as orderNumber,\r\n" + 
					"		k.total_kusok_price as totalKusokPrice ,\r\n" + 
					"		date_format(k.created_date,'%Y-%m-%d %H:%i') as createdDate  ";
			 
			String query = " from bay_pvh_kusok k left join banqtechcore_user u on k.user_id = u.id "
					+ "	where "
					+ " k.user_id is not null and "
					+ "kusok_status in "+dStatusStr+"";
			
			String filterQuery = null;
			if(!filter.trim().isEmpty()) {
				 filterQuery = " and  "
				 		+ " UPPER(k.order_number) like UPPER('%"+filter+"%') "
				 		
				 		+ " or UPPER(u.firstname) like UPPER('%"+filter+"%') " 
				 		+ " or UPPER(u.lastname) like UPPER('%"+filter+"%') "
				 		+ " or UPPER(u.phonenumber) like UPPER('%"+filter+"%') ";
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
								"and date(k.created_date) ='"+beginDate+"'" :
								"and date(k.created_date) >='"+beginDate+"' and  date(k.created_date) <= '"+endDate+"'";
				}
				else {
					dateRange = endDate.isEmpty() ?
							" and date(k.created_date) ='"+beginDate+"'" :
							" and date(k.created_date) >='"+beginDate+"' and  date(k.created_date) <= '"+endDate+"'";
				}
				dateQuery = dateRange;
			}
			if(dateQuery!=null) {
				query = query + dateQuery;
			}
			
			String groupQuery = null;
			String orderQuery = null;
			groupQuery = " group by k.kusok_id  ";
			orderQuery = " order by k.order_number ";
			if(groupQuery!=null) {
				query = query + groupQuery;
			}
			
			//String sumOfTotalPriceQuery = " select sum(k.total_price)  " +query;
			//String stringResult = coreService.getCurrentFieldQuery(sumOfTotalPriceQuery, null);
			//double sumOfTotalPrice = stringResult == null || stringResult.isEmpty() 
						//? Double.valueOf(0) : Double.valueOf(stringResult);
						
			if(orderQuery!=null) {
				query +=orderQuery;
			}
			String recordQuery =selectQuery+ query+"  limit ? , ?";
			Object [] params = {beginPage,perPage};
			List<PvhKusokDTO> pvhList =
					(List<PvhKusokDTO>)coreService.findAll(recordQuery, params, pvhKusokDTOPath);
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        String pvhQueryOfKusok = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"kusokPvhListQuery");
	        //System.out.println(pvhQueryOfKusok);
			
	        String userDtoPath = "com.banqtech.dto.bay.OrderUserDTO";
	        String userQuery = "select id as userId ,"
	        		+ "	 firstname as firstName , "
	        		+ "	 lastname as lastName ,phonenumber as phoneNumber from banqtechcore_user where id = ?  ";
	        
	        
			Consumer<PvhKusokDTO> consumer = pvhKusok->{
				List<DelProductRelDetailDTO> kusokPvhs = (List<DelProductRelDetailDTO>)
							coreService.findAll(pvhQueryOfKusok, new Object[] {pvhKusok.getKusokId()}, relDetailClassPath);
				//setting kusok details
				pvhKusok.setRelDetails(kusokPvhs);
				
				
				int totalMetr =kusokPvhs.stream().map(pvh->pvh.getProductCount()).reduce(0, Integer::sum);
				pvhKusok.setTotalMetr(totalMetr);
				//setting kusok user
				OrderUserDTO userDTO = (OrderUserDTO)coreService.getSingleObjectById(userQuery,
						new Object[] {pvhKusok.getUserId()}, userDtoPath);
				pvhKusok.setOrderUser(userDTO);
			};
			
			pvhList.parallelStream().forEach(consumer);
			String countQuery = "select count(kusokId) from ("+selectQuery+query+") t";
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			GridDataDTO gridData = new GridDataDTO(pvhList, recordCount);
			
			
			PvhKusokListDTO listDTO = new PvhKusokListDTO(gridData,0);

			return listDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error(" kusokiin jagasaalt avah uyed aldaa garlaa "+ e.getMessage());
			return null;
		}
	}
	/**
	 * tuhain kusokiig shuud hiij duussan bolgoh
	 * @author Byerikbol Timur 
	 * date  :  2019-03-1 Baybesik
	 * @param pvhKusokId tuhain kusokiin id  
	 * @return boolean true 
	 * 
	 * ymar negen aldaa garval shuud false;    
	 */
	public boolean completePvhKusok(long pvhKusokId) {
		try {
			String updateQuery =  " update bay_delproduct_rel_detail"
									+ " set done_count = product_count,is_done = 2  where pvh_kusok_id = ? ";
			coreService.updateRecord(updateQuery, new Object[] {pvhKusokId});
			String pvhUpdateQuery = " update bay_pvh_kusok set kusok_status=2 where kusok_id = ? ";
			coreService.updateRecord(pvhUpdateQuery, new Object[] {pvhKusokId});
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	/**
	 * tuahin kusokiin naagdaad uldsen metriig oloh 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-1 Baybesik
	 * @param detailId tuhain kusokiin id  
	 * @return uldsen pvhgiin metriig ybuulna
	 * 
	 * ymar negen aldaa garval shuud 0 butsaana     
	 */
	public int getPrematurePvh(long detailId) {
		try {
			
			String premQuery = " select product_count as  prematurePvh from bay_delproduct_rel_detail where id=? ";
			String result = coreService.getCurrentFieldQuery(premQuery, new Object[] {detailId});
			int premPvh = result !=null && !result.isEmpty() ? Integer.valueOf(result) : 0;
			return premPvh;			
		}
		catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	/**
	 * tuahin kusokd hargalzah pvh naagdsan metriin oruulaad herev bugd naagdaj duussan bol 
	 * status iin oorchloh  
	 * @author Byerikbol Timur 
	 * date  :  2019-03-2 Baybesik
	 * @param detailId tuhain pvh giin id  
	 * @param doneCount tuhain pvh giin naagdaj duussan metr
	 * @return herev ymar negen aldaa garahgui bol true esvel false butsaana 
	 */
	
	boolean completeResult = true;
	public boolean setPvhKusokDoneCount(long detailId,int doneCount ) {
		
		transactionTemplate.execute(new TransactionCallbackWithoutResult() {
			@Override
			protected void doInTransactionWithoutResult(TransactionStatus status) {
				try {
					int currentDoneCount = jdbcTemplate.queryForObject("select done_count from "
							+ " bay_delproduct_rel_detail where id=? ",new Object[] {detailId},Integer.class);
					int updatedDoneCount = currentDoneCount+doneCount;
					
					int currentProductCount = jdbcTemplate.queryForObject("select product_count from "
							+ " bay_delproduct_rel_detail where id=? ",new Object[] {detailId},Integer.class);
					//System.out.println("ene bol tevcheer "+updatedDoneCount);
					if(currentProductCount>=updatedDoneCount) {
						//System.out.println("zaaval ireh heregtei de ");
						String updateQuery=" update bay_delproduct_rel_detail set done_count = ? where id = ?";
						jdbcTemplate.update(updateQuery,new Object[] {updatedDoneCount,detailId});
						
						String resultQuery = " select (product_count - done_count) as resultCount from \r\n" + 
								" bay_delproduct_rel_detail where id = ? ";
																																			
						int resultCount = jdbcTemplate.queryForObject(resultQuery, new Object[] {detailId},Integer.class);
						System.err.println("mash chuhal case shvv de "+resultCount);
						String statusQuery=null;																																	
						if(resultCount==0) {
							// dussan status
							statusQuery = " update bay_delproduct_rel_detail set is_done=2 where id= ?";
						}
						if(resultCount>0) {
							// hiigdej baigaa status
							statusQuery = " update bay_delproduct_rel_detail set is_done=1 where id= ?";
						}
						jdbcTemplate.update(statusQuery,new Object[] {detailId});
						
						// odoo undsen pvh giin status uurchilo
						String getKusokIdQuery = " select pvh_kusok_id from bay_delproduct_rel_detail where id = ? ";
						
						long kusokId = jdbcTemplate.queryForObject(getKusokIdQuery,new Object[] {detailId},Long.class);
						
						long kusokStatus = getPvhKusokStatusGetter(kusokId);
						int statusResult = -1 ;
						if(kusokStatus==0) {// tuhain kusok dusssan
							statusResult=2;
						}
						else {// tuhain kusok hiigdej baigaa
							statusResult=1;
						}
						if(statusResult!=-1) {
							String kusokUpdateQuery = " update bay_pvh_kusok set kusok_status=?  where kusok_id = ? ";
							
							jdbcTemplate.update(kusokUpdateQuery,new Object[] {statusResult,kusokId});
							
						}
						String query = " select "
										+ "	warehouse_id as wareHouseId ,product_id as productId, "
										+ " product_count as productCount ,product_price as productPrice"
										+ " from bay_delproduct_rel_detail where id = ?  ";
						//new BeanPropertyRowMapper(mapperClass)
						
						DelProductDetail detail= (DelProductDetail)jdbcTemplate.queryForObject(query,new Object[] {detailId} ,
								new BeanPropertyRowMapper(com.banqtech.model.bay.DelProductDetail.class));
						
						String wareHouseId = detail.getWareHouseId();
						String productId=detail.getProductId();
						int productCount = detail.getProductCount();
						double productPrice = detail.getProductPrice();
						
						WareHouseProductOutRel out= wareHouseService.saveAndGetWareHouseOutHistory(wareHouseId, productId, productCount, productPrice);
						System.out.println("isChargeOff "+wareHouseService.chargeOffWareHouse(out));
					}	
				}
				catch(Exception e) {
					e.printStackTrace();
					status.setRollbackOnly();
					System.err.println("an error occured when gluing the pvh "+e.getMessage());
					completeResult=false;
				}
				
			}
		});
		return completeResult;
	}
	
	/**
	 * tuahin kusokiin statusiig oloh  
	 * @author Byerikbol Timur 
	 * date  :  2019-03-2 Baybesik
	 * @param kusokId tuhain kusokiin id  
	 * @return tuhain kusokiin pvhnuudiig hiigdej baigaa esehiin shalgah 
	 * herev hiigdej baigaa esvel hiigdeegui pvh baih yum bol tuhain kusok duussn 
	 * gsen status avah ba hiigdej baigaa esvel shine gsen status avah yum
	 * 
	 *      
	 */
	public long getPvhKusokStatusGetter(long kusokId ) {
		String countQuery = " select \r\n" + 
				"	count(kusok_id) from \r\n" + 
				"	bay_pvh_kusok k left join bay_delproduct_rel_detail d on k.kusok_id=d.pvh_kusok_id\r\n" + 
				" where kusok_id=? and d.is_done < 2 ";
		long countResult = coreService.getCountingQueryResult(countQuery, new Object[] {kusokId});
		return countResult;
	}
	
	//kusok status oloh
	public int getPvhKusokStatus(long kusokId ) {
		try {
			String kusokQuery = " select product_count , done_count from bay_delproduct_rel_detail where pvh_kusok_id = ? ";
			List<Map<String,Object>> kusoks = jdbcTemplate.queryForList(kusokQuery,new Object[] {kusokId});
			boolean inProgress = false;
			boolean isDone = true ;
			for (Map map : kusoks) {
				int productCount = Integer.valueOf(map.get("product_count").toString());
				int doneCount = Integer.valueOf(map.get("done_count").toString());
				if(doneCount>0) { // hiigdej baigaa n oilgomjtoi
					inProgress=true;
					
				}
				if(doneCount>0 && doneCount != productCount) {
					isDone = false;
				}
				if(doneCount==0) {
					isDone=false;
				}
			}
			if(!inProgress && !isDone) { // zuerl bugd shine
				return 0;
			}
			if(inProgress && !isDone) {
				return 1;
			}
			if(inProgress || isDone) {
				return 2;
			}
			if(isDone) {
				return 2;
			}
			return -1;
		}
		catch(Exception e) {
			e.printStackTrace();
			return -1;
		}
		
	}
	
	

}
