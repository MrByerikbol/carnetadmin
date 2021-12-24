package com.banqtech.service.bay;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.model.core.User;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.core.BanqtechCoreService;

@Service
public class ClientService {
	@Autowired
	BanqtechCoreService coreService;
	private static Logger logger = LogManager.getLogger(ClientService.class);
	@Autowired
	ListAdditionalWorkService workService;
	@Autowired
	PvhService pvhService;
	@Autowired
	LoanOrderService loanOrderService;
	JdbcTemplate jdbcTemplate;
	
	/**
	 * uuriinhuu zahialguudiig client uuruu harah  
	 
	 * @author Byerikbol Timur 
	 * date  :  2019-06-22 /zutgeseer bid end irlee/ Baybesik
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
			String statusString=
					 "("+delStatus+")" ;
			
			
			System.out.println(beginPage + " " +perPage);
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
								" left join del_delivery_product cp on cp.id = pr.product_id " +
								" left join bay_product_category cat on cat.id = cp.cat_id " +
								" left join bay_product_color cl on cl.id = cp.color_id " +
								
								" left join bay_delproduct_rel_detail ld on pr.id = ld.rel_id " +
								" left join bay_pvh_user_rel pur on ld.id = pur.detail_id " 
								 
								+ "where u.id = "+loginedUser.getId()+"  and d.del_status in "+statusString+" ";
			
			String filter=ctxObj.getString("filter");
			String filterQuery = null;
			if(!filter.trim().isEmpty()) {
				 filterQuery = " and "
					 				+ " ( UPPER(d.order_number) like UPPER('%"+filter+"%') or "
					 				+ " UPPER(cl.color_name) like UPPER('%"+filter+"%') or "
					 				+ " UPPER(cat.cat_name) like UPPER('%"+filter+"%') )";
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
			String orderQuery = "  order by d.id desc ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
		
			long recordCount = coreService.getCountingQueryResult(countQuery, null) ;
			
			String recordQuery = query + " limit ? , ?"; 
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params  = new Object[]{beginPage,perPage};
			
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)coreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			BanqtechClassLoader loader = new BanqtechClassLoader();
	        final String  delListQueryForClient = loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
	    				"delListQueryForClient");
	        
	        final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	        final String delListUserQuery =loader.getCommonKendoGridQuery("com.banqtech.query.bay.BackendMainQuery",
    				"delListUserQuery");
	        
	    
	        
	        
	        
			Consumer<DeliveryDTO> consumer = deliveryDTO -> {
				List<DeliveryProductDTO> deliveryProducts
					=(List<DeliveryProductDTO>)coreService.findAll(delListQueryForClient,new Object[] {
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
				deliveryProducts=setClientDelproductDetails(deliveryProducts);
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
			orderListDTO.setClientLoanInformation(loanOrderService.getParticularUserLoanSum(loginedUser.getId(),"no-date","no-date"));
			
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
	  * date 2020 - 06 - 22 Baybesik
	  * clientiin listuudiin pvhnuudiig a settleh 
	  * @param List<DelProductDTO> zusegdeh ajluud 
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaana  
	  * @Return List<DelProductDTO> 
	  * 
	  * */ 
	String listDetailDTOPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
    final String pvhWorkersQuery =BackendMainQuery.pvhWorkersQuery;
	final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	
	public List<DeliveryProductDTO>
		setClientDelproductDetails
			(List<DeliveryProductDTO> takenDelProducts){
		try {
			
			
			String pvhQuery = " select \r\n" + 
					"	d.id as detailId , \r\n" +
					"	pc.color_name as colorName , \r\n" +
					"	pm.measure_name as measureName , \r\n" +
					"	d.rel_id as relId , \r\n" + 
					"	d.product_count as productCount ,\r\n" + 
					"	d.done_count as doneCount ,\r\n" + 
					"	d.total_price as totalPrice ,\r\n" + 
					"	d.work_price as workPrice ,\r\n" + 
					"	wp.work_name as workName ,\r\n" + 
					"	d.is_done pvhStatus\r\n" + 
					
					"from bay_delproduct_rel_detail d"
					+ " left join del_delivery_product p on d.product_id=p.id "
					+ " left join bay_product_color pc on p.color_id=pc.id "
					+ " left join bay_product_measure pm on p.measure_id=pm.id "
					+ " left join bay_pvh_user_rel pur on d.id=pur.detail_id "
					+ " left join bay_work_price wp on wp.id=d.work_price_id ";
			
			String whereQuery =" where d.rel_id = ? " ;
			pvhQuery = pvhQuery + whereQuery;
			
			
			final String lastQuery = pvhQuery;
			takenDelProducts.parallelStream().forEach(product->{
				Object[] params= new Object[] {product.getRelId()};
				//found pvh from db
				@SuppressWarnings("unchecked")
				List<DelProductRelDetailDTO> listDetails = 
							(List<DelProductRelDetailDTO>)coreService.findAll(
									lastQuery + " group by d.id ",
									params, listDetailDTOPath);
				
				final Map<String,Object> map= new HashMap<String,Object>();
				listDetails.forEach(pvhConsumer);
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
	
	@SuppressWarnings("unchecked")
	Consumer<DelProductRelDetailDTO> pvhConsumer = pvh->{
		//ene ajliig hiih humuusiig oloh
		List<ListUserDTO> pvhWorkers = (List<ListUserDTO>)coreService.findAll(pvhWorkersQuery,
				new Object[] {pvh.getDetailId()},listUserDTOPath);
		//ene ajliig hiih olson humuusiig hiiheer setleh
		pvh.setListUsers(pvhWorkers);

	};
	
}
