package com.banqtech.bay.service;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.SpringBootVuejsApplication;
import com.banqtech.core.dto.GridDataDTO;
import com.banqtech.core.model.User;
import com.banqtech.core.model.WareHouseProductOutRel;
import com.banqtech.core.model.WareHouseProductRel;
import com.banqtech.core.model.WareHouseProductStaticRel;
import com.banqtech.core.service.BanqtechCoreService;

@Service
@Transactional
public class WareHouseService {
	private static Logger logger = LogManager.getLogger(WareHouseService.class);
	@Autowired
	BanqtechCoreService coreService;
	
	
	/**
	 * Aguulahiin etseiin uldegdeliig bodoj oloh herev ter baraa ene aguulhad bhgui bol shineer uusgene 
	 * herev baigaa bol toogiin zasna
	 * @param aguulahiin id wareHouseId
	 * @param baraanii id productId
	 * @param baraanii too productCount 
	 * @return herev ymar negen aldaa uusehgui bol true ugui bol false butsaana
	 */
	@Transactional
	public boolean createOrUpdateWareHouseStaticProduct(WareHouseProductRel rel) {
		try {
			String wareHouseId = rel.getWareHouseId(); 
			String productId = rel.getProductId();
			int productCount = rel.getProductCount();
			Date lastChargedDate = rel.getChargeDate();
			String countQuery = "select count(*) from bay_warehouse_product_static_rel where warehouse_id=? and product_id=?";
			long resultCount = coreService.getCountingQueryResult(countQuery, new Object[] {wareHouseId,productId});
			User user  = coreService.getLoginedUser();
			
			double sumOfPrice = rel.getProductPrice()*rel.getProductCount();
			
			WareHouseProductStaticRel staticRel=null;
			if(resultCount>1) {
				System.err.println("mash ayultai aldaa uuslee buh nuhtsuliig shalgah heregtei");
			}
			
			if(resultCount==1) {
				String updateQuery = "select\r\n" + 
						"	id as id,\r\n" + 
						"	sum_of_price as sumOfPrice,\r\n" + 
						"	product_count as productCount from bay_warehouse_product_static_rel where "
						+ " warehouse_id = ? and product_id = ?"; 
				staticRel = (WareHouseProductStaticRel)coreService.getSingleObjetByMultiField(updateQuery, new Object[] {wareHouseId,productId},
						"com.banqtech.core.model.WareHouseProductStaticRel");
				
				if(staticRel!=null) {
					String dbUpdateQuery = " update  bay_warehouse_product_static_rel set "
							+ " product_count = ? ,"
							+ " update_user_id = ? , "
							+ " last_charge_date = ? , "
							+ " pre_count= ? , "
							+ " sum_of_price= ? "
							
							+ " where id = ? ";
					int preCount = staticRel.getProductCount();
					int calculatedProductCount = staticRel.getProductCount()+productCount;
					double calculatedSumOfPrice = staticRel.getSumOfPrice()+sumOfPrice;
					
					Object [] updateParams = {calculatedProductCount,user.getId(),
							lastChargedDate,preCount,calculatedSumOfPrice,staticRel.getId()};
					
					coreService.updateRecord(dbUpdateQuery,updateParams);
				}
					
			}
			if(resultCount==0) {
				staticRel= new WareHouseProductStaticRel();
				staticRel.setWareHouseId(wareHouseId);
				staticRel.setProductId(productId);
				staticRel.setProductCount(productCount);
				staticRel.setPreCount(productCount);
				staticRel.setUserId(String.valueOf(user.getId()));
				staticRel.setLastChargeDate(lastChargedDate);
				staticRel.setSumOfPrice(sumOfPrice);
				if(staticRel!=null)
					coreService.saveObject(staticRel);
			}
			
			return true;
		}
		catch(Exception e) {
			System.err.println("aguulahiin etseiin uldegdel bodoh hesegt aldaa garlaa "+ e.getMessage());
			return false;
			
		}
	}
	
	/**
	 * Aguulahааs baraag zarlagdaj etsesiin uldegdeliig bodoh 
	 * herev ene baraa aguulhad baihgi bol shineer hasalt hiij hasaltaar burtgene herev baigaa bol baigaa toonoos n hasalt hiine
	 * @param zarlagiin model orj irne endees wareHouseId , productId , productCount , chargeOffDate uudiig avna
	 * @return herev ymar negen aldaa uusehgui bol true ugui bol false butsaana
	 */
	@Transactional
	public boolean chargeOffWareHouse(WareHouseProductOutRel rel) {
		try {
			String wareHouseId = rel.getWareHouseId(); 
			String productId = rel.getProductId();
			int productCount = rel.getProductCount();
			Date lastChargeOffDate = rel.getChargeOffDate();
			String countQuery = "select count(*) from bay_warehouse_product_static_rel where warehouse_id=? and product_id=?";
			long resultCount = coreService.getCountingQueryResult(countQuery, new Object[] {wareHouseId,productId});
			User user  = coreService.getLoginedUser();
			
			double sumOfPrice = rel.getProductPrice()*rel.getProductCount();
			
			WareHouseProductStaticRel staticRel=null;
			if(resultCount>1) {
				System.err.println("mash ayultai aldaa uuslee buh nuhtsuliig shalgah heregtei");
			}
			
			if(resultCount==1) {
				String updateQuery = "select\r\n" + 
						"	id as id,\r\n" + 
						"	sum_of_price as sumOfPrice,\r\n" + 
						"	product_count as productCount from bay_warehouse_product_static_rel where "
						+ " warehouse_id = ? and product_id = ?"; 
				staticRel = (WareHouseProductStaticRel)coreService.getSingleObjetByMultiField(updateQuery, new Object[] 
						{wareHouseId,productId},
						"com.banqtech.core.model.WareHouseProductStaticRel");
				
				if(staticRel!=null) {
					String dbUpdateQuery = " update  bay_warehouse_product_static_rel set "
							+ " product_count = ? ,"
							+ " update_user_id = ? , "
							+ " last_charge_date = ? , "
							+ " pre_count= ? , "
							+ " sum_of_price= ? "
							
							+ " where id = ? ";
					int preCount = staticRel.getProductCount();
					int calculatedProductCount = staticRel.getProductCount()-productCount;
					double calculatedSumOfPrice = staticRel.getSumOfPrice()-sumOfPrice;
					
					Object [] updateParams = {calculatedProductCount,user.getId(),
							lastChargeOffDate,preCount,calculatedSumOfPrice,staticRel.getId()};
					
					coreService.updateRecord(dbUpdateQuery,updateParams);
				}
					
			}
			if(resultCount==0) {
				staticRel= new WareHouseProductStaticRel();
				staticRel.setWareHouseId(wareHouseId);
				staticRel.setProductId(productId);
				staticRel.setProductCount(0-productCount);
				staticRel.setPreCount(0-productCount);
				staticRel.setUserId(String.valueOf(user.getId()));
				staticRel.setLastChargeDate(lastChargeOffDate);
				staticRel.setSumOfPrice(-1*sumOfPrice);
				if(staticRel!=null)
					coreService.saveObject(staticRel);
			}
			
			return true;
		}
		catch(Exception e) {
			System.err.println("aguulahiin etseiin uldegdel bodoh hesegt aldaa garlaa /hasalt hiisen/"+ e.getMessage());
			return false;
			
		}
	}
	
	@Transactional
	public GridDataDTO getWareHouseProductStaticList(String ctx) {
		try {
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 String filter=ctxObj.getString("filter");
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 if(wareHouseId==0) {
				 
				 logger.error("aldaa uuslee aguulahiin baraag harahiin tuld zaaval aguulah songoson baih heregtei !!!");
				 
				 return null;
			 }
			 //System.out.println(beginPage + " " +perPage);
			 String query = " select \r\n" + 
					"	rel.id as id , \r\n" + 
			 		"	p.product_name as productName , \r\n" + 
			 		"	rel.product_count as productCount , \r\n" + 
			 		
			 		"	date(rel.last_charge_date) as lastChargeDate\r\n" + 
			 		"	from bay_warehouse_product_static_rel rel \r\n" + 
			 		"		left join del_delivery_product p on rel.product_id = p.id where warehouse_id="+wareHouseId+"\r\n" + 
			 		"			" ; 
			 String filterQuery = null;
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
				 		+ " UPPER(p.product_name) like UPPER('"+filter+"%') ";
			 }
			 
			
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			String groupQuery = null;
			String orderQuery = null;
			groupQuery = " group by rel.id  ";
			orderQuery = " order by p.product_name ";
			if(groupQuery!=null) {
				query = query + groupQuery;
			}
			if(orderQuery!=null) {
				query +=orderQuery;
			}
			String recordQuery = query+"  limit ? , ?"; 		
			List resultList= coreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			String countQuery = "select count(*) from ("+query+") t";
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			return new GridDataDTO(resultList,recordCount);
		 }
		 catch(Exception e) {
			 System.err.println(e.getMessage());
			 return null;
		 }
	}
	
	
}
