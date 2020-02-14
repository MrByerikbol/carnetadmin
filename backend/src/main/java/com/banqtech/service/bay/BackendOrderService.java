package com.banqtech.service.bay;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.dto.bay.ListWorkDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.bay.DelProductWork;
import com.banqtech.model.core.DeliveryProductRel;
import com.banqtech.model.core.SDelivery;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;

@Service 
@Transactional
public class BackendOrderService {
	private static Logger logger = LogManager.getLogger(BanqtechCoreService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	LoanService loanService;
	@Autowired
	WareHouseService wareHouseService;
	public boolean saveOrUpdateOrder(DeliveryDTO deliveryDTO) {
		try {
			List<DeliveryProductDTO> lists = deliveryDTO.getDeliveryProducts();
			if(lists.size()>0) {
				//the main stuff now will begin Baybesik 2019-12-19 {created by Byerikbol.T}
				SDelivery dbDelivery = getDelivery(deliveryDTO);
				if(dbDelivery!=null) {
					if(dbDelivery.getId()==0) {
						coreService.saveObject(dbDelivery);
						LocalDate localDate = LocalDate.now();
						long deliveryId = dbDelivery.getId();
						String orderNumber = String.valueOf(localDate.getYear()).concat(new DecimalFormat("000000").format(deliveryId));
						String setOrderNumberQuery = " update del_delivery set order_number = ? where id = ? ";
						coreService.updateRecord(setOrderNumberQuery, new Object[] {orderNumber,deliveryId});
						
					}
					else {// ene heseg dr araaail uur hereglegddeg shvv 
						coreService.updateObject(dbDelivery);
					}
					
					for (DeliveryProductDTO currentList : lists) {
						long deliveryId = dbDelivery.getId();
						
						DeliveryProductRel dbCurrentRel = getRel(currentList);
						if(dbCurrentRel!=null) {
							if(dbCurrentRel.getId()==0) {
								dbCurrentRel.setDeliveryId(String.valueOf(deliveryId));
								coreService.saveObject(dbCurrentRel);
							}
							else {
								coreService.updateObject(dbCurrentRel);
							}
							//endees tuhain baraaag ahuulahaas hasalt hiine 
							//wareHouseService.chargeOffWareHouse(chargeOffProductFromWareHouseWhenOrder(wareHouseId,productId,productCount,productPrice));
							
						}
						
						//begining of the saving list works
						List<ListWorkDTO> relWorks = currentList.getListWorks();
						relWorks.parallelStream().forEach(listWorkDTO->{
							try {
								DelProductWork listWork = this.getRelWork(listWorkDTO);
								if(listWork.getWorkId()==0) {
									listWork.setRelId(String.valueOf(dbCurrentRel.getId()));
									coreService.saveObject(listWork);
								}
								else {
									listWork.setRelId(String.valueOf(dbCurrentRel.getId()));
									coreService.updateObject(listWork);
								}
							}
							catch(Exception e) {
								e.printStackTrace();
								logger.error("list zuseltiin zuseltiin ajliin dto g db model d hurvuuleh uyed aldaa garlaa "+e.getMessage());
							}
						});
						//end of the saving list works
						
						List<DelProductRelDetailDTO> relDetails = currentList.getRelDetails();
						//herev naalt hiih bol gsen ug
						for(DelProductRelDetailDTO currentRel :relDetails ) {
							
							DelProductDetail dbRelDetail = getRelDetail(currentRel);
							if(dbRelDetail!=null) {
								if(dbRelDetail.getId()==0) {
									dbRelDetail.setRelId(String.valueOf(dbCurrentRel.getId()));
									coreService.saveObject(dbRelDetail);
								}
								else {
									coreService.updateObject(dbRelDetail);
								}
								//endees tuhain pvh ahuulahaas hasalt hiine 
								//wareHouseService.chargeOffWareHouse(chargeOffProductFromWareHouseWhenOrder(wareHouseId,productId,productCount,productPrice));
							}
						}
					}
					return true;
				}
			}
			return false;
		}
		catch(Exception e) {
			logger.error("list zahialgiig uusgeh esvel zasah uyed aldaa garlaa");
			return false;
		}
	}
	
	private SDelivery getDelivery(DeliveryDTO deliveryDTO) throws Exception {
		SDelivery delivery = null;
		long deliveryId = deliveryDTO.getDeliveryId();
		long userId = deliveryDTO.getUserId();
		
		double loan = deliveryDTO.getLoan();
		int isLoan = deliveryDTO.getIsLoan();
		double totalPrice = totalCashAndPriceCalculated(deliveryDTO).getTotalProductPrice();
		double totalCash =0;// totalCashAndPriceCalculated(deliveryDTO).getTotalCash();
		
		if(deliveryId==0) {
			delivery = new SDelivery();			
		}
		else {
			String hql = "from SDelivery where id = ?0";
			delivery=(SDelivery)coreService.getCurrentById(hql, deliveryId);
		}
		delivery.setUserId(String.valueOf(userId));
		delivery.setTotalPrice(totalPrice);
		delivery.setIsLoan(isLoan);
		delivery.setTotalCash(totalCash);
		delivery.setLoan(loan);
		
		return delivery;
	}
	private DeliveryProductRel getRel (DeliveryProductDTO currentList) throws Exception{
		DeliveryProductRel rel = null;	
		long relId = currentList.getRelId();
		long productId = currentList.getDeliveryProductId();
		long deliveryId =currentList.getDeliveryId();
		double productPrice = currentList.getProductPrice();
		int productCount = currentList.getProductCount();
		double totalPrice =productPrice*productCount;
		String wareHouseId = String.valueOf(currentList.getWareHouseId());
		if(totalPrice==0) {
			return null;
		}
		if(relId==0) {
			rel = new DeliveryProductRel();
		}
		else {
			String hql ="from DeliveryProductRel where id=?0";
			rel = (DeliveryProductRel)coreService.getCurrentById(hql, relId);
		}
		if(productId>0) {
			rel.setDeliveryProductId(String.valueOf(productId));
			rel.setProductPrice(productPrice);
			rel.setProductCount(productCount);
			rel.setTotalPrice(totalPrice);
			rel.setDeliveryId(String.valueOf(deliveryId));
			int hasDetail = currentList.getRelDetails().size()>0 ? 1 : 0;
			rel.setHasDetail(hasDetail);
			rel.setWareHouseId(wareHouseId);
			return rel;
		}
		return null;
	}
	private DelProductWork getRelWork(ListWorkDTO listWorkDTO){
		try {
			DelProductWork delProductWork=null;
			
			long workId = listWorkDTO.getWorkId();
			String listWorkPriceId = listWorkDTO.getListWorkPriceId()==0 ? null : String.valueOf(listWorkDTO.getListWorkPriceId());
			String relId = listWorkDTO.getRelId()==0 ? null : String.valueOf(listWorkDTO.getRelId());
			int workCount = listWorkDTO.getWorkCount();
			double totalWorkPrice = listWorkDTO.getTotalWorkPrice();
			double workPrice = totalWorkPrice==0 ? 0 : totalWorkPrice / workCount;
			
			if(workId==0) {
				delProductWork=new DelProductWork();
			}
			else {
				String hql="from DelProductWork where workId = ?0";
				delProductWork = (DelProductWork)coreService.getCurrentById(hql,workId);
			}
			delProductWork.setWorkId(workId);
			delProductWork.setListWorkPriceId(listWorkPriceId);
			delProductWork.setRelId(relId);
			delProductWork.setWorkCount(workCount);
			delProductWork.setWorkPrice(workPrice);
			delProductWork.setTotalWorkPrice(workCount*workPrice);
			//System.out.println(new Gson().toJson(delProductWork));
			return delProductWork;
		}
		catch(Exception e) {
			logger.error("zuseltiin ajliig uusgeh uyed aldaa garlaa "+e.getMessage());
			return null;
		}
		
	}
	private DelProductDetail getRelDetail (DelProductRelDetailDTO relDetailDTO){
		try {
			DelProductDetail relDetail=null;
			long relDetailId = relDetailDTO.getDetailId();
			long productId = relDetailDTO.getProductId();
			
			double productPrice = relDetailDTO.getProductPrice();
			int productCount = relDetailDTO.getProductCount();
			long relId = relDetailDTO.getRelId();
			double totalPrice =productPrice*productCount;
			int isDirect = relDetailDTO.getIsDirect();
			long workPriceId = relDetailDTO.getWorkPriceId();
			
			String wareHouseId = String.valueOf(relDetailDTO.getWareHouseId());
			double workPrice = 0;
			
			String workPriceQuery = " select work_price from bay_work_price where id = ? ";
			String dbWorkPrice = coreService.getCurrentFieldQuery(workPriceQuery, new Object[] {workPriceId});
			if(dbWorkPrice!=null)
				workPrice=Double.valueOf(dbWorkPrice) * productCount;
			if(totalPrice==0) {
				return null;
			}
			if(relDetailId==0) {
				relDetail=new DelProductDetail();
			}
			else {
				String hql="from DelProductDetail where id = ?0";
				relDetail = (DelProductDetail)coreService.getCurrentById(hql,relDetailId);
			}
			if(productId>0) {
				relDetail.setProductId(String.valueOf(productId));
				relDetail.setProductId(String.valueOf(productId));
				relDetail.setProductPrice(productPrice);
				relDetail.setProductCount(productCount);
				
				relDetail.setRelId(String.valueOf(relId));
				relDetail.setIsDirect(isDirect);
				relDetail.setWareHouseId(wareHouseId);
				if(workPriceId>0)
					relDetail.setWorkPriceId(String.valueOf(workPriceId));
				relDetail.setWorkPrice(workPrice);
				relDetail.setTotalPrice(totalPrice);
				
				return relDetail;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("listtiin pvh uusgeh uyed aldaa garlaa "+e.getMessage());
			return null;
		}
		
		return null;
	}
	public DeliveryDTO totalCashAndPriceCalculated(DeliveryDTO deliveryDTO) {
		double totalPrice = 0;
		double totalCash = 0;
		
		//tuhain zahialgiin niilber tootsoolsoh heseg
		for (DeliveryProductDTO productDTO : deliveryDTO.getDeliveryProducts()) {
			totalPrice=totalPrice+productDTO.getProductCount()*productDTO.getProductPrice();
			//pvh giin niilber dun ajliin hulstuiguu oloh 
			for(DelProductRelDetailDTO relDetail:productDTO.getRelDetails()) {
				totalPrice=totalPrice+(relDetail.getProductCount()*relDetail.getProductPrice());
				totalPrice=totalPrice+(relDetail.getWorkPrice()*relDetail.getProductCount());
			}
			
			//list zuseltiin ajluudiig oloh
			for(ListWorkDTO workDTO:productDTO.getListWorks()) {
				//System.out.println("ene bol list zuseltiin ajiliin huls "+workDTO.getTotalWorkPrice());
				totalPrice+=workDTO.getTotalWorkPrice();
			}
		}
		
		deliveryDTO.setTotalProductPrice(totalPrice);
		//dizzy mdi 
		totalCash = totalPrice-deliveryDTO.getLoan();
		deliveryDTO.setTotalCash(totalCash);
		return deliveryDTO;
	}
	//deleting pvh from db
	public void deletePvh (JSONArray delIndexes) {
		try {
			if(delIndexes.length()>0) {
				String delQuery = "delete from bay_delproduct_rel_detail where id = ?";
				for (Object obj : delIndexes) {
					JSONObject jObj = (JSONObject)obj;
					coreService.updateRecord(delQuery,new Object[] {jObj.getLong("detailId")});
				}
			}
		}
		catch(Exception e) {
			logger.error("pvh ustgah uyed aldaa garlaa "+e.getMessage());
		}
	}
	//deleting listwork from db
	public void deleteListWork (JSONArray delIndexes) {
		try {
			if(delIndexes.length()>0) {
				String delQuery = "delete from bay_delproduct_rel_work where work_id = ?";
				for (Object obj : delIndexes) {
					JSONObject jObj = (JSONObject)obj;
					coreService.updateRecord(delQuery,new Object[] {jObj.getLong("detailId")});
				}
			}
		}
		catch(Exception e) {
			logger.error("zuseltiin ajil ustgah uyed aldaa garlaa "+e.getMessage());
		}
	}
	//deleting list from db
	public void deleteList(JSONArray delIndexes) {
		try {
			if(delIndexes.length()>0) {
				String delQuery = "delete from del_deliveryproduct_rel where id = ?";
				for (Object obj : delIndexes) {
					JSONObject jObj = (JSONObject)obj;
					coreService.updateRecord(delQuery,new Object[] {jObj.getLong("detailId")});
				}
			}
		}
		catch(Exception e) {
			logger.error("list ustgah uyed aldaa garlaa "+e.getMessage());
		}
	}
}
