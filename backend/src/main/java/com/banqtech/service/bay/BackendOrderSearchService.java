package com.banqtech.service.bay;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;

import com.banqtech.controller.bay.BackendOrderController;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.core.BanqtechCoreService;

public class BackendOrderSearchService {
	@Autowired
	BanqtechCoreService banqtechCoreService;
	public OrderListDTO getSearchResult (Map<String,String> searchParams) {
		try {
			System.out.println("==the detail search service started==");
			int perPage = Integer.valueOf(searchParams.get("perPage"));
			int currentPage = Integer.valueOf(searchParams.get("perPage"));
			int beginPage = (currentPage-1)*perPage;
			int delStatus = Integer.valueOf(searchParams.get("delStaus"));
			//undsen hailtiin ug 
			String filter = searchParams.get("keyWord");
			long catId = Long.valueOf(searchParams.get("catId"));
			long colorId =Long.valueOf(searchParams.get("colorId"));
			String beginDate =searchParams.get("beginDate");
			String endDate =searchParams.get("endDate");
			 
			 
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
					"	(select \r\n" + 
					"		count(*) from bay_delproduct_rel_detail rd \r\n" + 
					"			left join del_deliveryproduct_rel r on rd.rel_id=r.id   \r\n" + 
					"			where r.delivery_id=d.id) as pvhCount,\r\n" + 
					
					"	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo  ";
			 
			String query = " from del_delivery d \r\n" + 
								" left join banqtechcore_user u on d.user_id = u.id \r\n"+
								" left join del_deliveryproduct_rel r on d.id=r.delivery_id\r\n" + 
								" left join del_delivery_product p on p.id=r.product_id\r\n" + 
								" left join bay_product_color cl on p.color_id = cl.id\r\n" + 
								" left join bay_product_measure m on p.measure_id=m.id\r\n" + 
								" left join bay_product_category c on p.cat_id = c.id\r\n" + 
								" left join del_warehouse w on w.id = r.warehouse_id\r\n" +
					
								" \r\n where del_status = "+delStatus+" ";
			 
			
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
			
			
			String catQuery = null;
			if(catId>0) {
				catQuery =  " c.id="+catId+" ";
			}
			if(catQuery!=null) {
				query = query + " and "+catQuery;
			}
			String colorQuery = null;
			if(colorId>0) {
				colorQuery = "cl.id="+colorId+"";
			}
			if(colorQuery!=null) {
				query = query + " and " +colorQuery;
			}
			
			String groupQuery = " group by d.id ";
			String orderQuery = "  order by d.id ";
			
			query =selectQuery+ query+ groupQuery + orderQuery;
			String countQuery = "select count(*) from ("+query+") t";
			
			long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = query+" limit ? , ?"; 	
			//System.out.println(recordQuery);
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)banqtechCoreService.findAll(recordQuery, params, rowMapperClassPath);
			
			
			String deliveryProductClassPath = "com.banqtech.dto.core.DeliveryProductDTO";
			//System.out.println("orderListQuery "+orderListQuery);
			String relDetailClassPath = "com.banqtech.dto.core.DelProductRelDetailDTO";
			//System.out.println("listPvhQuery "+listPvhQuery);
			
			
			// ene heseg dr paraalllel stream ashiglah heregtei
			orderList.parallelStream().forEach(consumer);
			GridDataDTO gridData = new GridDataDTO(orderList, recordCount);
			OrderListDTO orderListDTO = new OrderListDTO(0, 0, 0, gridData);
			return orderListDTO;
		}
		catch(Exception e) {
			e.printStackTrace();
			return new OrderListDTO();
			
		}
	}
	
	
	Consumer<DeliveryProductDTO> pvhConsumer= deliveryProduct -> {
		List<DelProductRelDetailDTO> relDetails =
				(List<DelProductRelDetailDTO>)banqtechCoreService.findAll(BackendOrderController.listPvhQuery,new Object[] {
					deliveryProduct.getRelId()
				}, BackendOrderController.relDetailClassPath);
		deliveryProduct.setRelDetails(relDetails);
	};  
	
	Consumer<DeliveryDTO> consumer = deliveryDTO -> {
		List<DeliveryProductDTO> deliveryProducts
			=(List<DeliveryProductDTO>)banqtechCoreService.findAll(BackendMainQuery.searchMainDelProductQuery,new Object[] {
						deliveryDTO.getDeliveryId()
			}, BackendOrderController.deliveryProductClassPath);
		
		//listiin pvh g setelj baigaa heseg
		deliveryProducts.parallelStream().forEach(pvhConsumer);
		//zahialgiin list g setelj baigaa heseg
		deliveryDTO.setDeliveryProducts(deliveryProducts);
	};
}
