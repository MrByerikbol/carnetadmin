package com.banqtech.service.bay;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.banqtech.config.core.BanqtechClassLoader;
import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.core.User;
import com.banqtech.service.core.BanqtechCoreService;

@Service
public class SalaryCalculationService {
	private static Logger logger = LogManager.getLogger(SalaryCalculationService.class);
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	public JdbcTemplate jdbcTemplate;
	@Autowired
	ListAdditionalWorkService workService;
	
	/**
	 * zusegchidiin tsaling bodoh , hiisen ajluudiinhan jagsaaltiig avah 
	 * @author Byerikbol Timur 
	 * date  :  2019-03-25 Baybesik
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
			long userId = ctxObj.getLong("userId");
			String beginDate = ctxObj.getString("beginDate");
			String endDate = ctxObj.getString("endDate");
			
			
			String statusString="(1,2)";
			
			
			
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
					"	(select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 	
					"	CONCAT_WS('-',u.lastname,u.lastname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id " +
								" left join del_deliveryproduct_rel pr on d.id = pr.delivery_id\r\n" + 
								
								" left join bay_list_user_rel ur on pr.id = ur.del_product_id "+
								" left join bay_delproduct_rel_work wk on pr.id = wk.rel_id " +
								" left join bay_work_user_rel wur on wk.work_id = wur.work_id "
								 
								+ "where list_status in "+statusString+" "
										+ "and date(ur.created_date) >= '"+beginDate+"' and date(ur.created_date)<='"+endDate+"'";
			String userFilter = null;	
			userFilter=" and (case \r\n" + 
					"		when \r\n" + 
					"		 (select count(rel_id) from bay_list_user_rel where user_id="+userId+") > 0 \r\n" + 
					"			then\r\n" + 
					"				\r\n" + 
					"				ur.user_id = "+userId+"\r\n" + 
					"			\r\n" + 
					"			else \r\n" + 
					"				wur.user_id = "+userId+"\r\n" + 
					"	end) ";
			
			if(userFilter!=null) {
				query = query+userFilter;
			}
			
			
			String groupQuery = " group by d.id ";
			String orderQuery = "  order by d.order_number ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
		
			long recordCount = coreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = query+" limit ? , ?"; 
		
			//System.out.println(recordQuery);
			
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        final String  delListQuery = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQuery");
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	     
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
				deliveryProducts = workService.setDelproductWorks(deliveryProducts,2,userId);
				List<DeliveryProductDTO> filteredProducts = new ArrayList<DeliveryProductDTO>();
				deliveryProducts.stream().forEach(p->{
					
					p.getListUsers().stream().forEach(u->{
						if(u.getUserId()==userId) {
							filteredProducts.add(p);
						}
					});
					//herev ene listiig avaagui zuer listend hiigdsen ajliig avsan baij bolno
				
					p.getListWorks().stream().forEach(work->{
						work.getListUsers().stream().forEach(workUser->{
							if(workUser.getUserId()==userId) {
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
			};
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			logger.error("zusegchidii hiisen ajliig avah uyed aldaa garlaa  "+e.getMessage());
			return null;
		}
		
	}
	// zusegch naagch nariin avah api
	public List getGluersAndSlicers() {
		String query = " select \r\n" + 
				"	u.firstname as firstName , \r\n" + 
				"	u.phonenumber as phoneNumber ,\r\n" + 
				"	u.id as userId, \r\n" + 
				"	r.name as position\r\n" + 
				"from banqtechcore_user u \r\n" + 
				"	left join banqtechcore_userrolerel ur on u.id = ur.user_id\r\n" + 
				"	left join banqtechcore_role r on ur.role_id = r.id\r\n" + 
				"where r.name in ('GLUER','SLICER') \r\n" + 
				"	group by u.id order by u.firstname  ";
		return coreService.getNativeList(query, null);
	}
	
	
}
