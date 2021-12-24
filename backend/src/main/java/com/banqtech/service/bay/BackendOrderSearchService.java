package com.banqtech.service.bay;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.banqtech.controller.bay.BackendOrderController;
import com.banqtech.dto.bay.ListUserDTO;
import com.banqtech.dto.bay.OrderListDTO;
import com.banqtech.dto.core.DelProductRelDetailDTO;
import com.banqtech.dto.core.DeliveryDTO;
import com.banqtech.dto.core.DeliveryProductDTO;
import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.query.bay.BackendMainQuery;
import com.banqtech.service.core.BanqtechCoreService;
@Service
@SuppressWarnings("unchecked") 
public class BackendOrderSearchService {
	@Autowired
	BanqtechCoreService banqtechCoreService;
	@Autowired
	JdbcTemplate jdbcTemplate;
	public List<Map<String,Object>> getStatisticList(String ctx){
		try {
			String query=null;
			String specialPvhQuery = null;
			String kusokPvhQuery = null;
			long pvhCatId=0;
			long catId = new JSONObject(ctx).getJSONObject("searchParams").getLong("catId");
			String catNameQuery = "select cat_name from bay_product_category where id = ?";
			String catName = catId==0 ? null : jdbcTemplate.queryForObject(catNameQuery,
					new Object[] {catId},
					String.class);
			
			if(catName!=null && catName.trim().toLowerCase().equals("pvh".toLowerCase())) {
				query = 
						"select "
						+ " t.catName as catName ,\r\n"
						+ " sum(t.productCount) as productCount,\r\n"
						+ " sum(t.workPrice) as workPrice,\r\n"
						+ " sum(t.productPrice) as totalOrderPrice from ( " + getQueryBody(ctx,true,true,0) 
						+ " group by dl.id " +") t where t.catId="+catId+" group by t.catId";
				pvhCatId=catId;
				kusokPvhQuery=getKusokStatisticQuery(ctx);
			}
			else {
				if(catName==null) {
					query = 
							"select "
							+ " t.catName as catName ,\r\n"
							+ " sum(t.productCount) as productCount,\r\n"
							+ " sum(t.workPrice) as workPrice,\r\n"
							+ " sum(t.productPrice) as totalOrderPrice from ( " + getQueryBody(ctx,true,false,0) 
							+ " group by r.id " +") t group by t.catId";
					
					//pvh bas nemelteer ybah yostoi
					String pvhIdQuery = " select id from bay_product_category where upper(cat_name) = upper('pvh')";
					pvhCatId = jdbcTemplate.queryForObject(pvhIdQuery,Long.class);
					
					specialPvhQuery = 
							"select "
							+ " t.catName as catName ,\r\n"
							+ " sum(t.productCount) as productCount,\r\n"
							+ " sum(t.workPrice) as workPrice,\r\n"
							+ " sum(t.productPrice) as totalOrderPrice from ( " + getQueryBody(ctx,true,true,pvhCatId) 
							+ " group by dl.id " +") t where t.catId="+pvhCatId+" group by t.catId";
					
					kusokPvhQuery=getKusokStatisticQuery(ctx);
					//System.out.println("kusokPvhQuery iig entei tustui zohion baiguulah heregtei "+kusokPvhQuery);
				}
				else {
					query = 
							"select "
							+ " t.catName as catName ,\r\n"
							+ " sum(t.productCount) as productCount,\r\n"
							+ " sum(t.workPrice) as workPrice,\r\n"
							+ " sum(t.productPrice) as totalOrderPrice from ( " + getQueryBody(ctx,true,false,0) 
							+ " group by r.id " +") t where t.catId="+catId+" group by t.catId";
				}	
			}
			
			List<Map<String,Object>> statisticInfo=jdbcTemplate.queryForList(query);
			if(specialPvhQuery!=null) {
				List<Map<String,Object>> specialInfo=jdbcTemplate.queryForList(specialPvhQuery);
				specialInfo.parallelStream().forEach(m->statisticInfo.add(m));
			}
			if(kusokPvhQuery!=null && pvhCatId>0) {
				System.out.println("kusok query gen hiilee ");
				List<Map<String,Object>> specialInfo=jdbcTemplate.queryForList(kusokPvhQuery,new Object[] {pvhCatId});
				specialInfo.parallelStream().forEach(
					m->{
						Map<String,Object> r=new HashMap<String,Object>();
						r.put("catName", "kusokPVH");
						r.put("productCount", m.get("productCount"));
						r.put("totalOrderPrice", m.get("totalOrderPrice"));
						r.put("workPrice", m.get("workPrice"));
					
						statisticInfo.add(r);
					}
				);
			}
			return statisticInfo;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public OrderListDTO getSearchResult (String ctx) {
		try {
			JSONObject ctxObj=new JSONObject(ctx);
			int perPage = ctxObj.getInt("perPage");
			int currentPage = ctxObj.getInt("currentPage");
			int beginPage = (currentPage-1)*perPage;
			String query = getQueryBody(ctx,false,false,0);
			
			String countQuery = "select count(*) from ("+query+") t";
			long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
			
			String recordQuery = query+" limit ? , ?"; 	
			String rowMapperClassPath = "com.banqtech.dto.core.DeliveryDTO";
			Object [] params = {beginPage,perPage};
			List<DeliveryDTO> orderList =
					(List<DeliveryDTO>)banqtechCoreService.findAll(recordQuery, params, rowMapperClassPath);	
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
	public String getKusokStatisticQuery (String ctx) {
		String pvhIdQuery = " select id from bay_product_category where upper(cat_name) = upper('pvh')";
		long pvhCatId = jdbcTemplate.queryForObject(pvhIdQuery,Long.class);
		String statisticQuery = "select "
				+ " t.catName as catName ,\r\n"
				+ " sum(t.productCount) as productCount,\r\n"
				+ " sum(t.workPrice) as workPrice,\r\n"
				+ " sum(t.productPrice) as totalOrderPrice from ( " + getKusokQueryBody(ctx)  
				+ " group by dl.id " +") t where t.catId="+pvhCatId+" group by t.catId";
		return statisticQuery;
	}
	public String getKusokQueryBody (String ctx) {
		try {
			System.out.println("==the kusok query body generator started==");
			JSONObject ctxObj = new JSONObject(ctx);
			String filter = ctxObj.getString("filter");
			String beginDate =ctxObj.getString("beginDate");
			String endDate =ctxObj.getString("endDate");
			JSONObject searchParams = ctxObj.getJSONObject("searchParams");
			//System.out.println(beginPage + " " +perPage);
			String selectQuery = 
					BackendMainQuery.advancedSearchStatisticKusokPvhSelectQuery;
			String query = 
					BackendMainQuery.advancedSearchStatisticKusokPvhQuery;
			//advanced seach params
			int delStatus = searchParams.getInt("delStatus");//-1 bugd , 0 shine  1 hiigdej baigaa , 2 dussan
			String statusQuery = null;
			if(delStatus==-1) {
				statusQuery="(0,1,2)";
			}
			else {
				statusQuery="("+delStatus+")";
			}
			long catId = searchParams.getLong("catId");
			long colorId =searchParams.getLong("colorId");
			
			int loanType = searchParams.getInt("loanType");//0 bugd , 1 zeelgui , 2 zeeltei
			String loanQuery =null;
			if(loanType==1) {
				loanQuery=" and (d.total_kusok_price-(d.taken_cost_by_card+d.taken_cost_by_cash))=0 ";
			}
			if(loanType==2) {
				loanQuery=" and (d.total_kusok_price-(d.taken_cost_by_card+d.taken_cost_by_cash))>0 ";
			}
			String paymentQuery = null;
			int paymentType = searchParams.getInt("paymentType");//0 bugd , 1 belneer , 2 kartaar
			if(paymentType==1) {
				paymentQuery = " and d.taken_cost_by_cash>0 ";
			}
			if(paymentType==2) {
				paymentQuery = " and d.taken_cost_by_card>0 ";
			}
			query = query.replaceAll("bekuSepp", statusQuery);
			if(loanQuery!=null) {
				query = query+loanQuery;
			}
			if(paymentQuery!=null) {
				query = query+paymentQuery;
			}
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
								" and date(d.created_date) ='"+beginDate+"'" :
								" and date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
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
				catQuery =  " dc.id="+catId+" ";
			}
			if(catQuery!=null) {
				query = query + " and "+catQuery;
			}
			String colorQuery = null;
			if(colorId>0) {
				colorQuery = " dcl.id="+colorId+" ";
			}
			if(colorQuery!=null) {
				query = query + " and " +colorQuery;
			}
		
			query = selectQuery+ query ;
			return query;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	String getQueryBody(String ctx,boolean isStatistic,boolean isStatisticPvh,long pCatId) {
		try {
			System.out.println("==the query body generator started==");
			JSONObject ctxObj = new JSONObject(ctx);
			String filter = ctxObj.getString("filter");
			String beginDate =ctxObj.getString("beginDate");
			String endDate =ctxObj.getString("endDate");
			JSONObject searchParams = ctxObj.getJSONObject("searchParams");
			
			//System.out.println(beginPage + " " +perPage);
			String selectQuery = 
					isStatistic ?
								isStatisticPvh ? BackendMainQuery.advancedSearchStatisticPvhSelectQuery
								:
								BackendMainQuery.advancedSearchStatisticSelectQuery
								: BackendMainQuery.advancedSearchSelectQuery;
			String query = 
					isStatistic ? BackendMainQuery.advancedSearchStatisticQuery 
								:BackendMainQuery.advancedSearchQuery;
			//advanced seach params
			int delStatus = searchParams.getInt("delStatus");//-1 bugd , 0 shine  1 hiigdej baigaa , 2 dussan
			String statusQuery = null;
			if(delStatus==-1) {
				statusQuery="(0,1,2)";
			}
			else {
				statusQuery="("+delStatus+")";
			}
			long catId = pCatId>0 ? pCatId :searchParams.getLong("catId");
			long colorId =searchParams.getLong("colorId");
			
			int loanType = searchParams.getInt("loanType");//0 bugd , 1 zeelgui , 2 zeeltei
			String loanQuery =null;
			if(loanType==1) {
				loanQuery=" and (d.total_cost-(d.taken_cost_by_card+d.taken_cost_by_cash))=0 ";
			}
			if(loanType==2) {
				loanQuery=" and (d.total_cost-(d.taken_cost_by_card+d.taken_cost_by_cash))>0 ";
			}
			String paymentQuery = null;
			int paymentType = searchParams.getInt("paymentType");//0 bugd , 1 belneer , 2 kartaar
			if(paymentType==1) {
				paymentQuery = " and d.taken_cost_by_cash>0 ";
			}
			if(paymentType==2) {
				paymentQuery = " and d.taken_cost_by_card>0 ";
			}
			query = query.replaceAll("bekuSepp", statusQuery);
			if(loanQuery!=null) {
				query = query+loanQuery;
			}
			if(paymentQuery!=null) {
				query = query+paymentQuery;
			}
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
								" and date(d.created_date) ='"+beginDate+"'" :
								" and date(d.created_date) >='"+beginDate+"' and  date(d.created_date) <= '"+endDate+"'";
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
				catQuery =  "( c.id="+catId+" or dc.id="+catId+" )";
			}
			if(catQuery!=null) {
				query = query + " and "+catQuery;
			}
			String colorQuery = null;
			if(colorId>0) {
				colorQuery = " (cl.id="+colorId+" or dcl.id="+colorId+") ";
			}
			if(colorQuery!=null) {
				query = query + " and " +colorQuery;
			}
			
			String groupQuery = " group by d.id ";
			String orderQuery = "  order by d.id ";
			
			query = isStatistic ? selectQuery+ query : selectQuery+ query+ groupQuery + orderQuery;
			
			return query;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	final String listUserDTOPath = "com.banqtech.dto.bay.ListUserDTO";
	Consumer<DeliveryProductDTO> pvhConsumer= deliveryProduct -> {
		List<DelProductRelDetailDTO> relDetails =
				(List<DelProductRelDetailDTO>)banqtechCoreService.findAll(BackendOrderController.listPvhQuery,new Object[] {
					deliveryProduct.getRelId()
				}, BackendOrderController.relDetailClassPath);
		relDetails.forEach(pvh->{
			//ene ajliig hiih humuusiig oloh
			List<ListUserDTO> pvhWorkers = (List<ListUserDTO>)banqtechCoreService.findAll(BackendMainQuery.pvhWorkersQuery,
					new Object[] {pvh.getDetailId()},listUserDTOPath);
			pvh.setListUsers(pvhWorkers);
		});
		deliveryProduct.setRelDetails(relDetails);
	};  
	Consumer<DeliveryDTO> consumer = deliveryDTO -> {
		
		List<DeliveryProductDTO> deliveryProducts
			=(List<DeliveryProductDTO>)banqtechCoreService.findAll(BackendMainQuery.searchMainDelProductQuery,new Object[] {
						deliveryDTO.getDeliveryId()
			}, BackendOrderController.deliveryProductClassPath);
		//listiig zuseheer avsan zusegchidiig settelj bna 
		deliveryProducts.parallelStream().forEach(list->{
			List<ListUserDTO> listUsers = (List<ListUserDTO>)banqtechCoreService.findAll(BackendMainQuery.delListUserQuery, 
					new Object[] {list.getRelId()}, listUserDTOPath);
			list.setListUsers(listUsers);
		});
		//listiin pvh g setelj baigaa heseg
		deliveryProducts.parallelStream().forEach(pvhConsumer);
		//zahialgiin list g setelj baigaa heseg
		deliveryDTO.setDeliveryProducts(deliveryProducts);
	};
}
