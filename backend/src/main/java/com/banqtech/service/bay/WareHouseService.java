package com.banqtech.service.bay;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.dto.bay.FoundProductDTO;
import com.banqtech.dto.bay.WareHouseTransactionDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.core.User;
import com.banqtech.model.core.WareHouseProductOutRel;
import com.banqtech.model.core.WareHouseProductRel;
import com.banqtech.model.core.WareHouseProductStaticRel;
import com.banqtech.service.core.BanqtechCoreService;

@Service
@Transactional
public class WareHouseService {
	private static Logger logger = LogManager.getLogger(WareHouseService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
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
						"com.banqtech.model.core.WareHouseProductStaticRel");
				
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
				//System.out.println("ene bol main case "+wareHouseId + "  productId "+productId );
				staticRel = (WareHouseProductStaticRel)coreService.getSingleObjetByMultiField(updateQuery, new Object[] 
						{wareHouseId,productId},
						"com.banqtech.model.core.WareHouseProductStaticRel");
				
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
	/**
	 * aguulahiin etsessin uldegdeliig avah api
	 * @author Byerikbol Timur 
	 * date  :  2019-12-24 Baybesik
	 * @param ctx bootstrap vue tableiin undsen argumentuud json bdlaar irne 
	 * @return aguulahiin etsesiin uldegdeliig baraa baraagaar n ybuulna
	 */
	@Transactional
	public WareHouseTransactionDTO getWareHouseProductStaticList(String ctx) {
		try {
			 //System.out.println("ctx "+ctx);
			 JSONObject ctxObj = new JSONObject(ctx);
			 int perPage = ctxObj.getInt("perPage");
			 int currentPage = ctxObj.getInt("currentPage");
			 int beginPage = (currentPage-1)*perPage;
			 String filter=ctxObj.getString("filter");
			 long wareHouseId = ctxObj.getLong("wareHouseId");
			 int balanceBeginInt = 0;
			 int balanceEndInt = 0;
			 String balanceRangeFilter = null;
			 try {
				 balanceBeginInt = ctxObj.getInt("balanceBegin");
				 balanceEndInt = ctxObj.getInt("balanceEnd");
				 if(balanceBeginInt<balanceEndInt) {
					 balanceRangeFilter=" and rel.product_count>="+balanceBeginInt+" and rel.product_count<="+balanceEndInt+"";
				 }
				 if(balanceBeginInt==0 && balanceEndInt==0)
					 balanceRangeFilter=null;
			 }
			 catch(Exception e) {
				 System.err.println("balance range dr asuudal garsan");
			 }
			 if(wareHouseId==0) {
				 
				 logger.error("aldaa uuslee aguulahiin baraag harahiin tuld zaaval aguulah songoson baih heregtei !!!");
				 
				 return null;
			 }
			 //System.out.println(beginPage + " " +perPage);
			 String selectQuery = " select \r\n" + 
					"	rel.id as id , \r\n" + 
			 		"	cl.color_name as productName , \r\n" + 
			 		"	rel.product_count as productCount , \r\n" + 
			 		"	rel.product_id as productId , \r\n" + 
			 		"	c.cat_name as catName , \r\n" +
			 		"	ms.measure_name as measureName , \r\n" +
			 		"   'future' , \r\n" +
			 		"	date(rel.last_charge_date) as lastChargeDate\r\n ";
			 
			 String query = "from bay_warehouse_product_static_rel rel \r\n" + 
				 			"	left join del_delivery_product p "
				 			+ " on rel.product_id = p.id " 
				 			+ " left join bay_product_category c on c.id = p.cat_id "
				 			+ " left join bay_product_color cl on cl.id = p.color_id "
				 			+ " left join bay_product_measure ms on ms.id = p.measure_id "
				 			+ " where warehouse_id="+wareHouseId+"\r\n";
			 
			 
			 
			 String filterQuery = null;
			 if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
				 		+ " UPPER(cl.color_name) like UPPER('%"+filter+"%') or UPPER(c.cat_name) like UPPER('%"+filter+"%') ";
			 }
			 
			
			if(filterQuery!=null) {
				query=query+filterQuery;
			}
			if(balanceRangeFilter!=null) {
				query=query+balanceRangeFilter;
			}
			// ene hesegt sum bodogdoh heregtei
			String sumQuery  = "select sum(rel.product_count) "+query + " and rel.product_count > 0 "; 
			double sumOfProductCount = coreService.queryForSum(sumQuery, null);
			String sumOfPriceQuery = "select sum(sum_of_price) "+query + " and rel.product_count > 0 ";
			double sumOfPrice = coreService.queryForSum(sumOfPriceQuery, null);
			//end of sum
			
			String groupQuery = null;
			String orderQuery = null;
			groupQuery = " group by rel.id  ";
			orderQuery = " order by cl.color_name ";
			if(groupQuery!=null) {
				query = query + groupQuery;
			}
			if(orderQuery!=null) {
				query +=orderQuery;
			}
			
			String recordQuery =selectQuery+ query+"  limit ? , ?";
			//System.out.println("main warehouse query  = = = > "+recordQuery);
			List resultList= coreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
			
			resultList = this.calculateProductFutureCount(resultList,wareHouseId ,"list");
			resultList = this.calculateProductFutureCount(resultList,wareHouseId ,"pvh");
			
			
			
			String countQuery = "select count(*) from ("+selectQuery+query+") t";
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			WareHouseTransactionDTO rDto = new WareHouseTransactionDTO(null, sumOfPrice, 0, (long)sumOfProductCount);
			rDto.setDataList(new GridDataDTO(resultList,recordCount));
			
			
			
			return rDto;
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 System.err.println("aguulahiin etsesiin uldegdeliig butsaah uyed aldaa garaa "+ e.getMessage());
			 return null;
		 }
	}
	public List getProductFutureCount () {
		try {
			String curBalOfProductQuery= " select product_count from "
					+ " bay_warehouse_product_static_rel ";
			String wareHouseQuery = " select id from del_warehouse ";
			List<Map<String,Object>> wareHouses = jdbcTemplate.queryForList(wareHouseQuery);
			List<Map<String,Object>> products = new ArrayList<Map<String,Object>>();
			
			for (Map<String,Object> w:wareHouses) {
				long wareHouseId = Long.valueOf(w.get("id").toString());
				String productQuery = " select product_id as productId ,"
						+ "	product_count as productCount ,"
						+ " warehouse_id as wareHouseId from bay_warehouse_product_static_rel where warehouse_id=? ";
				List<Map<String,Object>> ps = jdbcTemplate.queryForList(productQuery,new Object[] {wareHouseId});
				ps = this.calculateProductFutureCount(ps,wareHouseId ,"list");
				ps = this.calculateProductFutureCount(ps,wareHouseId ,"pvh");
				products = Stream.of(products, ps)
                        .flatMap(Collection::stream)
                        .collect(Collectors.toList());
			}
			return products;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	/**
	 * tuhain baraanii aguulahiin uldegdel avah api
	 * @author Byerikbol Timur 
	 * date  :  2019-12-24 Baybesik
	 * @param wareHouseId aguulahiin id 
	 * @param productId baraanii id 
	
	 * @return herev aldaa uusvel 0 ugui bol baraanii uldegdeliig butsaana 
	 */
	@Transactional
	public long getParticularWarehouseParticularProduct(long wareHouseId ,
			long productId) {
		try {
			 if(wareHouseId > 0 && productId>0) {
				 logger.info("aguulahiin etsesiin uldegdel avah api "+wareHouseId + " productId : " +productId);
				 String productLasBalanceQuery = "select product_count"
				 		+ " from bay_warehouse_product_static_rel where warehouse_id=? and product_id=?";
				 
				 String lastBalanceOfProduct = coreService.getCurrentFieldQuery(productLasBalanceQuery,
						 new Object[] {wareHouseId,productId});
				 if(lastBalanceOfProduct==null || lastBalanceOfProduct.trim().isEmpty()) {
					 return 0;
				 }
				 return Long.valueOf(lastBalanceOfProduct);
				 
			 }
			 else {
				 logger.error("baraa esvel aguulah baihgui bna");
				 return 0;
			 }
		}
		 catch(Exception e) {
			 logger.error("tuhain baraanii etseiin uldegdiig avah uyed alaa garlaa "+e.getMessage());
			 return 0;
		 }
	}
	
	
	/**
	 * uguduliin sangaas baraag baraag doorhi parameteruudeer oloh
	 * @author Byerikbol Timur 
	 * date  :  2019-01-27 Baybesik
	 * @param catId baraanii turuliin id 
	 * @param colorId baraanii ungunii id 
	 * @param measureId baraanii hemjeenii id 
	 * @param isDirect naaltiin turul herev 0 bol shuud bus , 1 bol shuud PVH dr hereglegdene
	 * @return herev baraa oldvol tuhain baraanii DTO ybuulna ugui bol null butsaana  
	 */
	@Transactional
	public FoundProductDTO findProduct(long catId ,
			long colorId , long measureId ) {
		try {
			FoundProductDTO foundProduct= null;
			String mappedClass = "com.banqtech.dto.bay.FoundProductDTO";
			String findQuery = "select id as id , product_price as productPrice , "
						+ " product_out_price as productOutPrice from del_delivery_product where "
						+ " cat_id=? and color_id = ? and measure_id = ?";
				//System.out.println(findQuery);
				foundProduct= (FoundProductDTO)coreService.getSingleObjectById(findQuery, new Object[] {
						catId,colorId,measureId
				},mappedClass);
			
			return foundProduct;
		}
		 catch(Exception e) {
			 logger.error("baraag uguduliin sangaas nuhtsultuiguur oloh uyed aldaa garlaa "+e.getMessage());
			 return null;
		 }
	}	
	
	/**
	 * aguulahiin baraaanii zarlagiin tuuh burtgeh
	 * @author Byerikbol Timur 
	 * date  :  2019-01-27 Baybesik
	 * @param wareHouseId aguulahiin id 
	 * @param productId baraanii id 
	 * @param productCount zarlagdah baraanii hemjee 
	 * @param zarlagdah baraanii dun
	 * @return WareHouseProductOutRel  
	 */
	public WareHouseProductOutRel saveAndGetWareHouseOutHistory(String wareHouseId,
			String productId,int productCount,double productPrice) {
		System.out.println("wareHouseId "+wareHouseId);
		WareHouseProductOutRel wareHouseOutRel = new WareHouseProductOutRel();
		wareHouseOutRel.setWareHouseId(wareHouseId);
		wareHouseOutRel.setProductId(productId);
		wareHouseOutRel.setProductCount(productCount);
		wareHouseOutRel.setChargeOffDate(new Date());
		wareHouseOutRel.setDefination("ordering");
		wareHouseOutRel.setProductPrice(productPrice);
		
		coreService.saveObject(wareHouseOutRel);
		return wareHouseOutRel;
	}
	
	/**
	 * aguulahiin baraanuud zahialaga hiigdej duussanii daraah uldegdeliig bodoh function
	 * @author Byerikbol Timur 
	 * date  :  2019-02-15 Baybesik
	 * @param wareHouseProducts tuhain aguulahiin baraanuud 
	 * @param wareHouseId aguulahiin id tuhain zahialgiig ali aguulahaas hasalt hiih yostoig tootsoolono 
	 * @param futureType esvel list gdegiig yalgah plug  
	 * @since baybesik app version 1.0
	 * @return aguulahiin baraanuudad ireeduid uldeh bagana nemeed butsaana   
	 */
	public List calculateProductFutureCount(List<Map<String,Object>> wareHouseProducts,long wareHouseId,String futureType) {
		try {
			String orderProductQuery = null;
			if("list".equals(futureType)) {
				orderProductQuery=" select\n" + 
						"	r.product_id as productId ,\n" + 
						"	r.product_count as productCount, \n" +
						"	(case when r.done_count is not null then r.done_count else 0  end) as doneCount \n" +

						" from del_deliveryproduct_rel r \n" + 
						"	where r.is_done in (0,1) and r.warehouse_id = ?" + 
						"		group by r.id " ;
			}
			if("pvh".equals(futureType)) {
				orderProductQuery=" select\n" + 
						"	dt.product_id as productId ,\n" + 
						"	dt.product_count as productCount ,\n" +
						"	(case when dt.done_count is not null then dt.done_count else 0  end) as doneCount \n" +
						
						" from bay_delproduct_rel_detail dt \n" +
						"	where dt.is_done in (0,1) and dt.warehouse_id = ?\n" + 
						"		group by dt.id" ;
			}
			
			List<Map<String,Object>> orderProducts = coreService.getNativeList(orderProductQuery, 
					new Object[] {wareHouseId});
			//System.out.println(new Gson().toJson(orderProducts));
			if(orderProducts.size()>0) {
				wareHouseProducts.parallelStream().forEach(wProduct->{
					long wProductCount = Long.valueOf(wProduct.get("productCount").toString());
					long wProductId = Long.valueOf(wProduct.get("productId").toString());
					
					for (Map<String,Object> orderList : orderProducts) {
						long oProductCount = Long.valueOf(orderList.get("productCount").toString());
						long oProductId = Long.valueOf(orderList.get("productId").toString());
						long oDoneCount= orderList.get("doneCount")!=null ? Long.valueOf(orderList.get("doneCount").toString()) :0;
						
						oProductCount= oProductCount>=oDoneCount ? oProductCount-oDoneCount : 0;
						
						//System.out.println("iishee hangalttai orson");
						if(oProductId==wProductId) {
							//System.out.println("set Umnu tentsev " + " oProductId: "+oProductId+" wProductId: "+wProductId+"  " );
							wProductCount = wProductCount-oProductCount;
							wProduct.put("future",wProductCount);
							//System.out.println("set hiisenii daraa " + new Gson().toJson(wProduct));
							//orderList.put("noWareHouse", true);
						}
					}
					
					
					
				});
			}
			
			return wareHouseProducts;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("aguulahiin baraanii zahialgiin daraa (ireeduid uldeh) hesegiig bodohod aldaa uuslee "+e.getMessage());
			return null;
		}
	}
	
	
	
	
	
	
	
	
}
