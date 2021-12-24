package com.banqtech.controller.core;

import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.core.GridDataDTO;
import com.banqtech.dto.core.ReportDTO;
import com.banqtech.service.core.BanqtechCoreService;

@RestController()
@RequestMapping("/admin/delivery/report")
public class DeliveryReportController {
	@Autowired	
	BanqtechCoreService banqtechCoreService;
	
	//hurgeltiin tailan
	@RequestMapping(value="/deliverymain",method=RequestMethod.POST)
	public Object getDeliveryList(@RequestBody String jsonStr) throws Exception {
		 System.out.println(jsonStr);
		 JSONObject obj=new JSONObject(jsonStr);
		 int perPage = obj.getInt("perPage");
		 int currentPage = obj.getInt("currentPage");
		 int beginPage = (currentPage-1)*perPage;
		 String query = " select\r\n" +
		 
				"	d.id as 'deliveryId',\r\n" +
		 		"	count(d.id) as 'all',\r\n" + 
		 		"	(select count(*) from del_delivery where id = d.id and del_status = 1) as 'success',\r\n" + 
		 		"	(select count(*) from del_delivery where id = d.id and del_status = 2) as 'declined'	\r\n" + 
		 		"			from del_delivery d where d.del_status in (1,2) " ;
		 String beginDate = obj.getString("beginDate");
		 String endDate = obj.getString("endDate");
		 String dateFilter = null;
		 if(!beginDate.trim().isEmpty()) {
			 if(endDate.trim().isEmpty()) {
				 dateFilter = " and date(d.confirmed_date)  = '"+beginDate+"' ";
			 }
			 else {	 
				 dateFilter = " and date(d.confirmed_date)  >= '"+beginDate+"' and date(d.confirmed_date) <= '"+endDate+"'";
			 }
		 }
		 if(dateFilter!=null)
			 query = query + dateFilter;
		 
		 String groupQuery = null;
		 //groupQuery=" group by d.id order by d.id desc ";
		 if(groupQuery != null)
			 query = query+groupQuery;
		 
		 //begining of the search engine
		 String searchItems = obj.getString("filter");
		 if(!searchItems.trim().isEmpty()) {
			 query = "select  * from ( "+query+" ) t "
			 				+"  where  upper(t.all) like upper('"+searchItems+"%') \r\n" + 
			 				" or upper(t.success) like upper('"+searchItems+"%')  \r\n" + 
			 				" or upper(t.declined) like upper('"+searchItems+"%')  \r\n" + 
			 				
			 				"	order by t.all desc ";
		 }
		 //end
		String countQuery = "select count(*) from ("+query+") t";
		//System.out.println(countQuery);
		long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
		String recordQuery = query+"  limit ? , ?"; 
		List resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
		return new GridDataDTO(resultList,recordCount);
	}
	
	//baraanii tailan
	@RequestMapping(value="/productreport",method=RequestMethod.POST)
	public Object getProductReportList(@RequestBody String jsonStr) throws Exception {
		 System.out.println(jsonStr);
		 JSONObject obj=new JSONObject(jsonStr);
		 int perPage = obj.getInt("perPage");
		 int currentPage = obj.getInt("currentPage");
		 int beginPage = (currentPage-1)*perPage;
		 
		 String query = "select\r\n" + 
		 
				"	p.id as productId ,\r\n" +
		 		"	p.product_name as productName,\r\n" + 
		 		"	rel.product_price as productPrice,\r\n" + 
		 		"	sum(rel.product_count) as totalCount, \r\n" + 
		 		"	(sum(rel.product_count) * rel.product_price)  as totalPrice \r\n" +
		 		"from \r\n" + 
		 		"	del_deliveryproduct_rel rel \r\n" + 
		 		"	left join del_delivery d on d.id=rel.delivery_id\r\n" + 
		 		"	left join del_delivery_product p on p.id = rel.product_id\r\n" + 
		 		"			where d.del_status=1  " ;
		 
		 String beginDate = obj.getString("beginDate");
		 String endDate = obj.getString("endDate");
		 String dateFilter = null;
		 if(!beginDate.trim().isEmpty()) {
			 if(endDate.trim().isEmpty()) {
				 dateFilter = " and date(d.confirmed_date)  = '"+beginDate+"' ";
			 }
			 else {	 
				 dateFilter = " and date(d.confirmed_date)  >= '"+beginDate+"' and date(d.confirmed_date) <= '"+endDate+"'";
			 }
		 }
		 if(dateFilter!=null)
			 query = query + dateFilter;
		 
		 String groupQuery = null;
		 groupQuery=" group by p.id order by p.product_name";
		 if(groupQuery != null)
			 query = query+groupQuery;
		 
		 //begining of the search engine
		 String searchItems = obj.getString("filter");
		 if(!searchItems.trim().isEmpty()) {
			 
			 query = "select  * from ( "+query+" ) t "
					 
			 				+"  where  upper(t.productName) like upper('"+searchItems+"%') \r\n" + 
			 				" group by t.productId order by t.productName ";
		 }
		 //end
		String countQuery = "select count(*) from ("+query+") t";
		//System.out.println(countQuery);
		long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
		String recordQuery = query+"  limit ? , ?"; 
		List resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
		
		
		String totalPriceQuery = "select\r\n" + 
				"	sum(rel.total_price) as totalPrice\r\n" + 
				" from \r\n" + 
				"	del_deliveryproduct_rel rel \r\n" + 
				"	left join del_delivery d on d.id=rel.delivery_id\r\n" + 
				"		where d.del_status=1 and "
				+ "	date(d.confirmed_date)  >= '"+beginDate+"' and date(d.confirmed_date) <= '"+endDate+"'";
		double totalPrice = Double.parseDouble(banqtechCoreService.getCurrentFieldQuery(totalPriceQuery, null));
		
		ReportDTO dto = new ReportDTO();
		dto.setRecordCount(recordCount);
		dto.setItems(resultList);
		dto.setTotalCost(totalPrice);
		
		return dto;
	 }
	
	//hurgegch bolon operatoriin tailan
	@RequestMapping(value="/userreport",method=RequestMethod.POST)
	public Object getUserReportList(@RequestBody String jsonStr) throws Exception {
		 System.out.println(jsonStr);
		 JSONObject obj=new JSONObject(jsonStr);
		 int perPage = obj.getInt("perPage");
		 int currentPage = obj.getInt("currentPage");
		 int beginPage = (currentPage-1)*perPage;
		 
		 
		 String beginDate = obj.getString("beginDate");
		 String endDate = obj.getString("endDate");
		 String userType=obj.getString("userType");
		 String query = "  select\r\n" + 
		 		"		u.id as userId ,\r\n" + 
		 		"		u.firstname as firstName ,\r\n" + 
		 		"		u.phonenumber as phoneNumber ,\r\n" + 
		 		"		(select count(*) from del_delivery where "+userType+"=u.id and del_status=2 \r\n" + 
		 		"			and date(confirmed_date)  >= '"+beginDate+"' \r\n" + 
		 		"			and  date(confirmed_date)  <=  '"+endDate+"' ) as 'declined',\r\n" + 
		 		"		(select count(*) from del_delivery where "+userType+"=u.id and del_status in (1,2)\r\n" + 
		 		"			and date(confirmed_date)  >= '"+beginDate+"' \r\n" + 
		 		"			and  date(confirmed_date)  <=  '"+endDate+"'\r\n" + 
		 		"		) as 'all',\r\n" + 
		 		"		(select count(*) from del_delivery where "+userType+"=u.id and del_status=1\r\n" + 
		 		"			and date(confirmed_date)  >= '"+beginDate+"' \r\n" + 
		 		"			and  date(confirmed_date)  <=  '"+endDate+"'\r\n" + 
		 		"		) as 'success'\r\n" + 
		 		"		from del_deliveryproduct_rel rel \r\n" + 
		 		"			left join del_delivery d on d.id = rel.delivery_id\r\n" + 
		 		"			left join del_delivery_product p on p.id = rel.product_id\r\n" + 
		 		"			left join banqtechcore_user u on u.id = d."+userType+" \r\n" + 
		 		"			where d.del_status in (1,2) and date(d.confirmed_date)  >= '"+beginDate+"'"
		 						+ " and u.firstname is not null and date(d.confirmed_date)  <=  '"+endDate+"'  \r\n" ;
		 		
		String groupQuery = null;
		groupQuery=" group by u.id order by u.firstName";
		if(groupQuery != null)
			 query = query+groupQuery;
		 
		 
		String countQuery = "select count(*) from ("+query+") t";
		//System.out.println(countQuery);
		long recordCount = banqtechCoreService.getCountingQueryResult(countQuery, null);
		String recordQuery = query+"  limit ? , ?"; 
		List resultList= banqtechCoreService.getNativeList(recordQuery, new Object[] {beginPage,perPage});
		
		String totalQuery=" select count(*) from del_delivery d where del_status = ?"
				+ "  and "+userType+" in ( select \r\n" + 
						"\r\n" + 
						"	u.id\r\n" + 
						"	from banqtechcore_user u\r\n" + 
						"	left join banqtechcore_userrolerel rel on rel.user_id = u.id \r\n" + 
						"	left join banqtechcore_role r on rel.role_id = r.id \r\n" + 
						"	where r.name in ('OPERATOR','DELIVERY') GROUP BY u.id  )   and date(d.confirmed_date)"
				+ ">= '"+beginDate+"' and date(d.confirmed_date)  <=  '"+endDate+"'";
		
		long declinedCount = banqtechCoreService.getCountingQueryResult(totalQuery, new Object[] {2});
		long sucCount = banqtechCoreService.getCountingQueryResult(totalQuery, new Object[] {1});
		
		ReportDTO dto=new ReportDTO();
		dto.setItems(resultList);
		dto.setDeclinedCount(declinedCount);
		dto.setSucCount(sucCount);
		dto.setRecordCount(recordCount);
		return dto;
	 }
	
	
	
	
}
