package com.banqtech.query.bay;

public class BackendMainQuery {
	//begining of the kusok pvh
	public static final String advancedSearchStatisticKusokPvhSelectQuery = 
			"select \r\n" + 
				"	dc.cat_name as catName,	\r\n" + 
				"	dc.id as catId,	\r\n" + 
				"	sum(dl.product_count) as productCount,\r\n" +
				"	(case when wp.work_price is not null "
				+ "		then sum(wp.work_price * dl.product_count) "
				+ "		else 0	"
				+ " end) as workPrice,\r\n" +
				"	sum(dl.total_price) as productPrice ";
		
	public static final String advancedSearchStatisticKusokPvhQuery=
			" from 	bay_pvh_kusok d \r\n" + 
			"			 left join banqtechcore_user u on d.user_id=u.id\r\n" +		
			"			 left join bay_delproduct_rel_detail dl on dl.pvh_kusok_id=d.kusok_id\r\n" + 
			"			 left join del_delivery_product dp on dp.id=dl.product_id\r\n" + 
			"			 left join bay_product_color dcl on dp.color_id = dcl.id\r\n" + 
			"			 left join bay_product_category dc on dp.cat_id \r\n" +
			"			 left join bay_work_price wp on wp.id = dl.work_price_id \r\n" +
			"				where \r\n" + 
			"					kusok_status in bekuSepp and dl.is_kusok=1 and dc.id=?  ";
	//end of the kusok pvh
	
	
	public static final String advancedSearchStatisticPvhSelectQuery= " select \r\n" + 
			"	 dc.cat_name as catName,	\r\n" + 
			"	 dc.id as catId,	\r\n" + 
			"	  (select \r\n" + 
			"		sum(rd.product_count) from bay_delproduct_rel_detail rd \r\n" + 
			"			left join del_deliveryproduct_rel sr on rd.rel_id=sr.id   \r\n" + 
			"			where sr.delivery_id=d.id and sr.id=r.id and rd.id=dl.id) as productCount,\r\n" + 
			"	  (select \r\n" + 
			"		sum(rd.total_price) from bay_delproduct_rel_detail rd \r\n" + 
			"			left join del_deliveryproduct_rel sr on rd.rel_id=sr.id   \r\n" + 
			"			where sr.delivery_id=d.id and sr.id=r.id and rd.id=dl.id) as productPrice ,\r\n"+
			
			"	 (select \r\n" + 
			"		(case when\r\n" + 
			"			wp.work_price is not null \r\n" + 
			"				then wp.work_price*rd.product_count\r\n" + 
			"				else 0\r\n" + 
			"		end) \r\n" + 
			"		from bay_delproduct_rel_detail rd \r\n" + 
			"		left join del_deliveryproduct_rel sr on rd.rel_id=sr.id\r\n" + 
			"		left join bay_work_price wp on wp.id=rd.work_price_id	\r\n" + 
			"		where sr.delivery_id=d.id and sr.id=r.id and rd.id=dl.id)\r\n" + 
			"			as workPrice ";
	
	
	public static final String advancedSearchStatisticSelectQuery= " select \r\n" + 
			"	 c.cat_name as catName,	\r\n"+
			"	 c.id as catId,	\r\n"+
			
			"	 (select sum(product_count) "
			+ "		from del_deliveryproduct_rel where id=r.id and delivery_id=d.id) as productCount,\r\n" +
			"	 (select sum(total_price) "
			+ "		from del_deliveryproduct_rel where id=r.id and delivery_id=d.id) as productPrice,\r\n"
			+" 	 0 as workPrice	";
	
	public static final String advancedSearchStatisticQuery = 
			"	 from del_delivery d \r\n" + 
			"	 left join banqtechcore_user u on d.user_id = u.id \r\n" + 
			"	 left join del_deliveryproduct_rel r on d.id=r.delivery_id\r\n" + 
			"	 left join del_delivery_product p on p.id=r.product_id\r\n" + 
			"	 left join bay_product_color cl on p.color_id = cl.id\r\n" + 
			"	 left join bay_product_measure m on p.measure_id=m.id\r\n" + 
			"	 left join bay_product_category c on p.cat_id = c.id\r\n" + 
			"	 left join del_warehouse w on w.id = r.warehouse_id\r\n" + 
			"	 left join bay_delproduct_rel_detail dl on r.id = dl.rel_id\r\n" + 
			"	 left join del_delivery_product dp on dp.id=dl.product_id\r\n" + 
			"	 left join bay_product_color dcl on dp.color_id = dcl.id\r\n" + 
			"	 left join bay_product_category dc on dp.cat_id \r\n" + 

			" \r\n where del_status in bekuSepp ";
	
	public static final String advancedSearchSelectQuery = "  select \r\n" + 
			"  d.id as deliveryId , \r\n" + 
			"  d.is_loan as isLoan ,\r\n" + 
			"  d.user_id as userId ,\r\n" + 
			"  d.total_cost as totalProductPrice , \r\n" + 
			"  d.order_number as orderNumber , \r\n" +
			"  d.taken_cost_by_card as takenCostByCard , \r\n" +
			"  d.taken_cost_by_cash as takenCostByCash , \r\n" +
			"  (d.total_cost-(d.taken_cost_by_card+d.taken_cost_by_cash)) as deliveryLoan , \r\n" +
			"  d.del_status as delStatus , \r\n" +
			"  date_format(d.created_date,'%Y-%m-%d %H:%i') as orderDate , \r\n" + 
			"  d.total_cash as totalCash ,\r\n" + 
			"  (select count(*) from del_deliveryproduct_rel where delivery_id=d.id) as listCount,\r\n" + 
			"  (select \r\n" + 
			"		count(*) from bay_delproduct_rel_detail rd \r\n" + 
			"			left join del_deliveryproduct_rel r on rd.rel_id=r.id   \r\n" + 
			"			where r.delivery_id=d.id) as pvhCount,\r\n" + 
			"	CONCAT_WS('-',ou.lastname,ou.firstname) as regUserInfo,  \r\n"+
			"	CONCAT_WS('-',u.lastname,u.firstname,u.phonenumber) as userInfo  ";
	public static final String advancedSearchQuery = " from del_delivery d \r\n" + 
			" left join banqtechcore_user u on d.user_id = u.id \r\n"+
			" left join del_deliveryproduct_rel r on d.id=r.delivery_id\r\n" + 
			" left join del_delivery_product p on p.id=r.product_id\r\n" + 
			" left join bay_product_color cl on p.color_id = cl.id\r\n" + 
			" left join bay_product_measure m on p.measure_id=m.id\r\n" + 
			" left join bay_product_category c on p.cat_id = c.id\r\n" + 
			" left join del_warehouse w on w.id = r.warehouse_id\r\n" +
			" left join banqtechcore_user ou on d.reg_user_id = ou.id "+
			//begining of the pvh
			" left join bay_delproduct_rel_detail dl on r.id = dl.rel_id\r\n" +
			" left join del_delivery_product dp on dp.id=dl.product_id\r\n" + 
			" left join bay_product_color dcl on dp.color_id = dcl.id\r\n" + 
			" left join bay_product_category dc on dp.cat_id = dc.id\r\n" + 

			" \r\n where del_status in bekuSepp ";

	public static final String searchMainDelProductQuery = 
				"  SELECT\r\n" + 
					"		r.product_id as deliveryProductId , \r\n" + 
					"		r.delivery_id as deliveryId , \r\n" + 
					"		r.product_price as productPrice , \r\n" + 
					"		r.product_count as productCount,\r\n" +
					"		r.done_count as doneCount,\r\n" +
					"		(r.product_count-r.done_count) as leftCount,\r\n" +
					
					"		r.total_price as totalPrice , \r\n" + 
					"		r.id as relId ,\r\n" + 
					"		r.is_done as isDone ,\r\n" + 
					"		m.measure_name as measureName,\r\n" + 
					"		cl.color_name as colorName,\r\n" + 
					"		c.cat_name as catName ,\r\n" + 
					"		w.warehouse_name as wareHouseName ,\r\n" +
					"		r.warehouse_id as wareHouseId\r\n" +
					
					"		from del_deliveryproduct_rel r\r\n" + 
					"		left join del_delivery_product p on p.id=r.product_id\r\n" + 
					"		left join bay_product_color cl on p.color_id = cl.id\r\n" + 
					"		left join bay_product_measure m on p.measure_id=m.id\r\n" + 
					"		left join bay_product_category c on p.cat_id = c.id\r\n" + 
					"		left join del_warehouse w on w.id = r.warehouse_id\r\n" +
					
					"			where r.delivery_id = ? group by r.id";
	
	
	
	public static final String slicerSalaryInfoQuery = "  select \r\n " + 
			"	calculation_id as calcId,\r\n" + 
			"	bonus_salary as bonusSalary,\r\n" + 
			"	bonus_description as bonusDescription,\r\n" + 
			"	tax_salary as taxSalary , \r\n" + 
			"	tax_description as taxDescription , \r\n" + 
			"	(case \r\n" + 
			"		when  list_salary_sum is not null \r\n" + 
			"		then list_salary_sum \r\n" + 
			"		else 0 \r\n" + 
			"	end) as listSalarySum  , \r\n" + 
			"	(case \r\n" + 
			"		when  work_salary_sum is not null \r\n" + 
			"		then work_salary_sum \r\n" + 
			"		else 0 \r\n" + 
			"	end) as workSalarySum  , \r\n" + 
			"	(case \r\n" + 
			"		when  pvh_salary_sum is not null \r\n" + 
			"		then pvh_salary_sum \r\n" + 
			"		else 0 \r\n" + 
			"	end) as pvhSalarySum  , \r\n" + 
			
			"	by_card as byCard, \r\n" +
			"	by_cash as byCash, \r\n" +
			
			"   date_format(created_date,'%Y-%m-%d %H:%i') as createdDate , \r\n" +
			"   date_format(modi_date,'%Y-%m-%d %H:%i') as modiDate , \r\n" +
			"   date_format(calc_begin_date,'%Y-%m-%d') as calcBeginDate , \r\n" +
			"   date_format(calc_end_date,'%Y-%m-%d') as calcEndDate , \r\n" +
			"	current_balance as currentBalance , \r\n" + 
			"	current_assigned_salary as currentAssignedSalary  \r\n" + 
			"	from bay_user_salary_calculation where calculation_id = ? ";
	public static final String pvhWorkersQuery = " select\r\n" +

			"	is_active as isActive, \r\n" +
			"	confirmed_done_pvh_count as confirmedDoneCount, \r\n" +
			"	u.id as userId, \r\n" +
			"	r.detail_id as detailId , \r\n" +
			"	r.pvh_user_rel_id as pvhUserRelId , \r\n" +
			
			
			"	CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo \r\n" + 
			"	from bay_pvh_user_rel r"+
			"	left join banqtechcore_user u on u.id = r.user_id  "
			+ " where r.detail_id = ? ";
	
	public static final String myPvhJudgesQuery = " select  \r\n" + 
			"	CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo  \r\n" + 
			"	from  \r\n" + 
			"			bay_pvh_user_rel_confirm c\r\n" + 
			"			left join bay_pvh_user_rel r on c.pvh_user_rel_id=r.pvh_user_rel_id \r\n" + 
			"			left join banqtechcore_user u on c.user_id=u.id\r\n" + 
			"			where  \r\n" + 
			"			  c.is_confirmed=0\r\n" + 
			"				and r.is_active=1\r\n" + 
			"				and r.detail_id=? \r\n" + 
			"				and u.id not in \r\n" + 
			"				(select user_id from bay_pvh_user_rel where detail_id= ? and is_active = 0)\r\n" + 
			"				and c.pvh_user_rel_id \r\n" + 
			"				in (select pvh_user_rel_id from bay_pvh_user_rel where user_id=? )	\r\n" + 
			"					group by u.id ";
	
	public static final String myPvhConfirmationsQuery = " select \r\n" + 
			"			CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo,\r\n" + 
			"			r.pvh_user_rel_id as pvhUserRelId ,\r\n" + 
			"			r.done_pvh_count as doneCount, \r\n" + 
			"			c.pvh_confirm_id as confirmId \r\n" + 
			"			from \r\n" + 
			"				bay_pvh_user_rel_confirm c \r\n" + 
			"				left join bay_pvh_user_rel r on c.pvh_user_rel_id=r.pvh_user_rel_id \r\n" + 
			"				left join banqtechcore_user u on r.user_id=u.id  \r\n" + 
			"				left join bay_pvh_user_rel cr on cr.user_id=c.user_id \r\n" + 
			"				where  \r\n" + 
			"					r.done_pvh_count>0 \r\n" + 
			"					and r.user_id !=? \r\n" + 
			"					and c.is_confirmed=0 \r\n" + 
			"					and r.is_active=1\r\n" + 
			"					and cr.is_active=1\r\n" + 
			"					and r.detail_id=?\r\n" + 
			"					and c.user_id in \r\n" + 
			"					(select user_id from bay_pvh_user_rel \r\n" + 
			"						where detail_id= ? and user_id=? and is_active = 1) group by u.id  ";
	
	public static final String workersQuery = " select\r\n" +
			"	is_active as isActive, \r\n" +
			"	confirmed_done_work_count as confirmedDoneCount, \r\n" +
			"	u.id as userId, \r\n" +
			"	r.work_id as workId, \r\n" +
			"	r.work_user_rel_id as workUserRelId, \r\n" +
			"	CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo \r\n" + 
			"	from bay_work_user_rel r"+
			"	left join banqtechcore_user u on u.id = r.user_id  "
			+ " where work_id = ? ";
	public static final String myWorkJudgesQuery = "  select  \r\n" + 
			"	CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo  \r\n" + 
			"	from  \r\n" + 
			"			bay_work_user_rel_confirm c\r\n" + 
			"			left join bay_work_user_rel r on c.work_user_rel_id=r.work_user_rel_id \r\n" + 
			"			left join banqtechcore_user u on c.user_id=u.id\r\n" + 
			"			where  \r\n" + 
			"				u.id not in\r\n" + 
			"				(select user_id from bay_work_user_rel where work_id= ? and is_active = 0)\r\n" + 
			"				and c.is_confirmed=0\r\n" + 
			"				and r.is_active = 1\r\n" + 
			"				and r.work_id=?\r\n" + 
			"				and c.work_user_rel_id \r\n" + 
			"				in (select work_user_rel_id from bay_work_user_rel where user_id=? )\r\n" + 
			"				group by u.id   ";
	public static final String myWorkConfirmationsQuery = " select \r\n" + 
			"			CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo,\r\n" + 
			"			r.work_user_rel_id as workUserRelId ,\r\n" + 
			"			r.done_work_count as doneCount, \r\n" + 
			"			c.work_confirm_id as confirmId \r\n" + 
			"			from \r\n" + 
			"				bay_work_user_rel_confirm c \r\n" + 
			"				left join bay_work_user_rel r on c.work_user_rel_id=r.work_user_rel_id \r\n" + 
			"				left join banqtechcore_user u on r.user_id=u.id\r\n" + 
			"				left join bay_work_user_rel rr on rr.user_id=c.user_id\r\n" + 
			"				where  \r\n" + 
			"					r.done_work_count>0\r\n" + 
			"					and  r.user_id !=?\r\n" + 
			"					and c.is_confirmed=0 \r\n" + 
			"					and r.is_active=1\r\n" + 
			"					and rr.is_active=1\r\n" + 
			"					and r.work_id=?\r\n" + 
			"					and c.user_id in \r\n" + 
			"					(select user_id from bay_work_user_rel \r\n" + 
			"						where work_id= ? and user_id=? and is_active = 1) group by u.id	  ";
	
	public static final String delListQuery = "  SELECT\r\n" + 
			"		r.product_id as deliveryProductId , \r\n" + 
			"		r.delivery_id as deliveryId , \r\n" + 
			"		r.product_price as productPrice , \r\n" + 
			"		r.product_count as productCount,\r\n" + 
			"		r.total_price as totalPrice , \r\n" +
			"		r.done_count as doneCount , \r\n" +
			"		r.id as relId ,\r\n" + 
			"		r.is_done as isDone ,\r\n" + 
			"		m.measure_name as measureName,\r\n" + 
			"		cl.color_name as colorName,\r\n" + 
			"		c.cat_name as catName ,\r\n" + 
			"		w.warehouse_name as wareHouseName ,\r\n" +
			"		r.warehouse_id as wareHouseId\r\n" +
			
			"		from del_deliveryproduct_rel r\r\n" + 
			"		left join del_delivery_product p on p.id=r.product_id\r\n" + 
			"		left join bay_product_color cl on p.color_id = cl.id\r\n" + 
			"		left join bay_product_measure m on p.measure_id=m.id\r\n" + 
			"		left join bay_product_category c on p.cat_id = c.id\r\n" + 
			"		left join del_warehouse w on w.id = r.warehouse_id\r\n" + 
			
			"			where r.delivery_id = ? group by r.id  ";
	
	private static final String delListQueryForPVH = "  SELECT\r\n" + 
			"		r.product_id as deliveryProductId , \r\n" + 
			"		r.delivery_id as deliveryId , \r\n" + 
			"		r.product_price as productPrice , \r\n" + 
			"		r.product_count as productCount,\r\n" + 
			"		r.total_price as totalPrice , \r\n" +
			"		r.done_count as doneCount , \r\n" +
			"		r.id as relId ,\r\n" + 
			"		r.is_done as isDone ,\r\n" + 
			"		m.measure_name as measureName,\r\n" + 
			"		cl.color_name as colorName,\r\n" + 
			"		c.cat_name as catName ,\r\n" + 
			"		w.warehouse_name as wareHouseName ,\r\n" +
			"		r.warehouse_id as wareHouseId\r\n" +
			
			"		from del_deliveryproduct_rel r\r\n" + 
			"		left join del_delivery_product p on p.id=r.product_id\r\n" + 
			"		left join bay_product_color cl on p.color_id = cl.id\r\n" + 
			"		left join bay_product_measure m on p.measure_id=m.id\r\n" + 
			"		left join bay_product_category c on p.cat_id = c.id\r\n" + 
			"		left join del_warehouse w on w.id = r.warehouse_id\r\n" + 
			
			"			where r.done_count=r.product_count"
			+ "             and (select count(id) from bay_delproduct_rel_detail where rel_id = r.id)>0  "
			
			+ "             and r.delivery_id = ? group by r.id  ";
	
	private static final String delListQueryForClient = "  SELECT\r\n" + 
			"		r.product_id as deliveryProductId , \r\n" + 
			"		r.delivery_id as deliveryId , \r\n" + 
			"		r.product_price as productPrice , \r\n" + 
			"		r.product_count as productCount,\r\n" + 
			"		r.total_price as totalPrice , \r\n" +
			"		r.done_count as doneCount , \r\n" +
			"		r.id as relId ,\r\n" + 
			"		r.is_done as isDone ,\r\n" + 
			"		m.measure_name as measureName,\r\n" + 
			"		cl.color_name as colorName,\r\n" + 
			"		c.cat_name as catName ,\r\n" + 
			"		w.warehouse_name as wareHouseName ,\r\n" +
			"		r.warehouse_id as wareHouseId\r\n" +
			
			"		from del_deliveryproduct_rel r\r\n" + 
			"		left join del_delivery_product p on p.id=r.product_id\r\n" + 
			"		left join bay_product_color cl on p.color_id = cl.id\r\n" + 
			"		left join bay_product_measure m on p.measure_id=m.id\r\n" + 
			"		left join bay_product_category c on p.cat_id = c.id\r\n" + 
			"		left join del_warehouse w on w.id = r.warehouse_id\r\n" + 
			"          where r.delivery_id = ? group by r.id  ";
	
	public static final String delListUserQuery = " select \r\n" +
			
			"ur.del_product_id as relId , \r\n" + 
			"ur.user_id as userId , \r\n" +
			"ur.rel_id as listUserRelId , \r\n" +
			"ur.is_active as isActive , \r\n" +
			"ur.confirmed_done_count as confirmedDoneCount , \r\n" +
			
			"CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo\r\n" + 
			"from bay_list_user_rel ur \r\n" + 
			"	left join banqtechcore_user u on ur.user_id = u.id where ur.user_id is not null and  ur.del_product_id=? \r\n" + 
			"	group by ur.rel_id ";
	
	private static final String myJudgesQuery = "  select \r\n" + 
			"	CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo,\r\n" + 
			"	c.list_user_rel_id\r\n" + 
			"from \r\n" + 
			"	bay_list_user_rel_confirm c\r\n" + 
			"	left join bay_list_user_rel r on c.list_user_rel_id=r.rel_id\r\n" + 
			"	left join banqtechcore_user u on u.id=c.user_id \r\n" + 
			"where \r\n" + 
			"	c.is_confirmed=0	\r\n" + 
			"	and r.is_active =1\r\n" + 
			"	and r.del_product_id =?\r\n" + 
			"	and u.id not in \r\n" + 
			"  (select user_id from bay_list_user_rel where del_product_id= ? and is_active = 0)\r\n" + 
			"	and c.list_user_rel_id \r\n" + 
			"	in (select rel_id from bay_list_user_rel where user_id=? )\r\n" + 
			"	group by u.id   ";
	
	//"	and r.is_confirmed=0\r\n" +
	private static final String myConfirmationsQuery = " select \r\n" + 
			"CONCAT_WS('-',u.firstname,u.phonenumber) as relUserInfo,\r\n" + 
			"r.rel_id as relId ,\r\n" + 
			"r.done_count as doneCount, \r\n" +
			"c.confirm_id as confirmId \r\n" +
			
			"from \r\n" + 
			"bay_list_user_rel_confirm c\r\n" + 
			"left join bay_list_user_rel r on c.list_user_rel_id=r.rel_id\r\n" + 
			"left join banqtechcore_user u on r.user_id=u.id \r\n" +
			//end batlah yostoi hun uuruu idevhitei baih heregtei
			"left join bay_list_user_rel cr on cr.user_id=c.user_id \r\n" +
			 
			"where \r\n" + 
			"	r.done_count>0 \r\n" + 
			"	and  r.user_id !=? \r\n" + 
			"	and c.is_confirmed=0 \r\n" + 
			
			"	and r.is_active=1\r\n" +
			"	and cr.is_active=1\r\n" +
			
			"	and r.del_product_id=?\r\n" +
			"	and c.user_id in \r\n" + 
			"	(select user_id from bay_list_user_rel \r\n" + 
			"		where del_product_id= ? and user_id=? and is_active = 1)" +
			
			"group by u.id";
	
	
	
	private static final String kusokPvhListQuery= " select \r\n" + 
			"	d.id as detailId , \r\n" + 
			
			"	d.pvh_kusok_id as pvhKusokId ,	\r\n" + 
			"	d.product_id as productId,\r\n" + 
			"	d.product_count as productCount,\r\n" + 
			"	d.product_price as productPrice ,\r\n" + 
			"	d.total_price as totalPrice ,\r\n" + 
			"	d.is_direct as isDirect ,\r\n" + 
			"	d.done_count as doneCount ,\r\n" + 
			"	0 as doingCount ,\r\n" + 
			
			"	(case\r\n" + 
			"	when \r\n" + 
			"		d.work_price_id is null \r\n" + 
			"		then 0\r\n" + 
			"		else d.work_price_id\r\n" + 
			"   end ) as workPriceId , \r\n" +
			
			"	d.is_done as isDone ,\r\n" + 
			"	cl.color_name as colorName ,\r\n" + 
			"	m.measure_name as measureName , \r\n" +     
			"	c.cat_name as catName,\r\n" + 
			"	w.warehouse_name as wareHouseName, \r\n" + 
			"	wp.work_name as workName, \r\n" + 
			"	d.warehouse_id as wareHouseId \r\n" + 
			"from \r\n" + 
			"	bay_delproduct_rel_detail d \r\n" + 
			"	left join del_delivery_product p on p.id=d.product_id\r\n" + 
			"	left join bay_product_category c on c.id = p.cat_id\r\n" + 
			"	left join bay_product_color   cl on cl.id = p.color_id\r\n" + 
			"	left join bay_product_measure m on m.id = p.measure_id\r\n" + 
			"	left join del_warehouse w on d.warehouse_id=w.id\r\n" + 
			"	left join bay_work_price wp on d.work_price_id=wp.id\r\n" + 
			
			"	\r\n" + 
			"	where d.pvh_kusok_id = ? group by d.id  \r\n" + " "; 
	
	
	
	public static final String slicerSalaryListQuery = "  SELECT\r\n" + 
			"		r.product_id as deliveryProductId , \r\n" + 
			"		r.delivery_id as deliveryId , \r\n" + 
			"		r.product_price as productPrice , \r\n" + 
			"		r.product_count as productCount,\r\n" + 
			"		r.total_price as totalPrice , \r\n" +
			"		r.done_count as doneCount , \r\n" +
			"		r.id as relId ,\r\n" + 
			"		r.is_done as isDone ,\r\n" + 
			"		m.measure_name as measureName,\r\n" + 
			"		cl.color_name as colorName,\r\n" + 
			"		c.cat_name as catName ,\r\n" + 
			"		w.warehouse_name as wareHouseName ,\r\n" +
			"		r.warehouse_id as wareHouseId\r\n" +
			
			"		from del_deliveryproduct_rel r\r\n" + 
			"		left join del_delivery_product p on p.id=r.product_id\r\n" + 
			"		left join bay_product_color cl on p.color_id = cl.id\r\n" + 
			"		left join bay_product_measure m on p.measure_id=m.id\r\n" + 
			"		left join bay_product_category c on p.cat_id = c.id\r\n" + 
			"		left join del_warehouse w on w.id = r.warehouse_id\r\n" + 
			
			" 		left join bay_list_user_rel ur on r.id = ur.del_product_id "+ 
			
			"			where date(ur.modi_date)>=? and date(ur.modi_date)<=?  and  r.delivery_id = ? group by r.id  ";
	
	
	
	
	
	
	

}
