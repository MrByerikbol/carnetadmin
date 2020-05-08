package com.banqtech.service.bay;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.banqtech.config.core.BanqtechClassLoader;
import com.banqtech.dto.bay.OrderUserDTO;
import com.banqtech.dto.bay.PvhKusokDTO;
import com.banqtech.dto.bay.PvhKusokListDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.core.User;
import com.banqtech.service.core.BanqtechCoreService;
@Service
public class PvhKusokGluerService {
	private static Logger logger = LogManager.getLogger(PvhKusokGluerService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	BackendOrderService orderService;
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	TransactionTemplate transactionTemplate;
	@Autowired 
	PvhService pvhService;
	/**
	 * db d kusokiin jagsaaltiig naagch nart zoriulj avah api end point 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-23 Baybesik
	 * @param vuejs grid ctx json object  
	 * @return PvhKusokListDTO  
	 * @version 2.0
	 * ymar negen aldaa garval shuud null    
	 */
	@SuppressWarnings("unchecked")
	public PvhKusokListDTO getPvhKusokListDTO(String ctx) {
		try {
			User loginedUser = coreService.getLoginedUser();
			String pvhKusokDTOPath = "com.banqtech.dto.bay.PvhKusokDTO";
			String relDetailClassPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
			
			 //System.out.println("ctx "+ctx);
			JSONObject ctxObj = new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			String filter=ctxObj.getString("filter");
			int dStatus = ctxObj.getInt("dStatus");
			String statusString=null;
			if(dStatus!=-1) {
				 statusString= dStatus==0 || dStatus==1 ? 
							 "(0,1)" : "(2)";
			}
			
			else {
				statusString="(0,1)";
			}
			
			String selectQuery = " select  \r\n" + 
					"		k.kusok_id as kusokId,\r\n" + 
					"		k.user_id as userId ,\r\n" + 
					"		k.kusok_status as kusokStatus ,\r\n" +
					
					"		k.order_number as orderNumber,\r\n" + 
					"		k.total_kusok_price as totalKusokPrice ,\r\n" + 
					"		date_format(k.created_date,'%Y-%m-%d %H:%i') as createdDate  ";
			 
			String query = " from  bay_pvh_kusok k  \r\n" + 
					"		left join banqtechcore_user u on k.user_id = u.id  \r\n" + 
					"		left join bay_delproduct_rel_detail d on d.pvh_kusok_id = k.kusok_id  \r\n" + 
					"		left join bay_pvh_user_rel pur on pur.detail_id = d.id  \r\n" + 
					"		left join banqtechcore_user ru on ru.id = pur.user_id   \r\n"
					
					
						+ " where k.kusok_status in "+statusString+"";
			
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
			
			
			String gluerFilter = null;
			if(dStatus == 1 || dStatus==2) { // ene tohioldol zovhon uuriinuu ajluudiig harah heregtei boldog yum
				gluerFilter=" and ru.id = "+loginedUser.getId()+" ";
			}
			if(gluerFilter!=null)
				query = query+gluerFilter;
			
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
			String limitQuery = dStatus==0 ? " limit 1 " : "  limit ? , ?";
			String recordQuery =selectQuery+ query +limitQuery;
			
			//System.out.println(recordQuery);
			
			Object [] params = dStatus==0  ? null : new Object[]{beginPage,perPage};
			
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
				
				
				//naagch nartai holbootoi buh zuiluudiin settelj bgaa heseg shvv de 
				Map<String, Object> paramsMap = new HashMap<String,Object>();
				paramsMap.put("userId",loginedUser.getId());
				paramsMap.put("dateRange", null);
				kusokPvhs.parallelStream()
					.forEach(pvh->pvhService.pvhConsumer.accept(pvh, paramsMap));
				//shuuh n
				if(dStatus>0) {
					List<DelProductRelDetailDTO> filtered=new ArrayList<DelProductRelDetailDTO>();
					kusokPvhs.parallelStream()
					.forEach(p->{
						p.getListUsers().parallelStream().forEach(u->{
							if(u.getUserId()==loginedUser.getId()) {
								filtered.add(p);
							}
						});
					});
					//setting kusok details
					pvhKusok.setRelDetails(filtered);
					
				}
				else {
					//setting kusok details
					pvhKusok.setRelDetails(kusokPvhs);
				}
				
				int totalMetr =kusokPvhs.stream().map(pvh->pvh.getProductCount()).reduce(0, Integer::sum);
				pvhKusok.setTotalMetr(totalMetr);
				//setting kusok user
				OrderUserDTO userDTO = (OrderUserDTO)coreService.getSingleObjetByMultiField(userQuery,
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
	
}
