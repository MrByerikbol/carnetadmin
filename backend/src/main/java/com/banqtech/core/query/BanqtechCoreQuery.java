package com.banqtech.core.query;

@SuppressWarnings("unused")
public class BanqtechCoreQuery {

	private static final String kendoMenuListQuery = "select id as id, name as name , url as url , icon as icon from banqtechcore_menu where name is not NULL order by id desc";
	
	private static final String rolemenuquery = "select id as id, name as name , url as url , icon as icon from banqtechcore_menu where parent_id is NULL order by id desc";
	
	private static final String RolelistQuery = "select id , name , defination from banqtechcore_role order by id";
	private static final String UserListQuery = ""
			+ "	select "
			+ "	u.username as username, u.id as id  , u.phonenumber as phonenumber , b.branch_name as branchname"
			+ " from banqtechcore_user u left join fleet_branch b on u.branchid=b.id ";
	
	private static final String callMainQuey_old=
			" select  cal.id, " +
			" CONCAT(YEAR(cal.datecreated),'-', " + 
			" CASE WHEN MONTH(cal.datecreated)<10 THEN CONCAT('0',MONTH(cal.datecreated)) ELSE MONTH(cal.datecreated) END,'-', " + 
			" CASE WHEN DAY(cal.datecreated)<10 THEN CONCAT('0',DAY(cal.datecreated)) ELSE DAY(cal.datecreated) END,' ', " + 
			" CASE WHEN HOUR(cal.datecreated)<10 THEN CONCAT('0',HOUR(cal.datecreated)) ELSE HOUR(cal.datecreated) END,':', " + 
			" CASE WHEN MINUTE(cal.datecreated)<10 THEN CONCAT('0',MINUTE(cal.datecreated)) ELSE MINUTE(cal.datecreated) END,':', " + 
			" CASE WHEN SECOND(cal.datecreated)<10 THEN CONCAT('0',SECOND(cal.datecreated)) ELSE SECOND(cal.datecreated) END ) as datecreated ,  " + 
			"	cal.callnumber as callnumber,  " + 
			"	v.gov_code as gov_code,  " + 
			"	u.username as username,   " +
			"	u.phonenumber as phonenumber  " + 
			"	from   " + 
			"		fleet_call cal   " + 
			"		left join fleet_callvehiclerel cvrel on cal.id=cvrel.call_id  " + 
			"		left join gg_sm_einsitecar v on cvrel.veh_id=v.id  " + 
			"		left join fleet_callvehuserrel ur on cvrel.id=ur.callvehid  " + 
			"		left join banqtechcore_user u on ur.userid=u.id " + 
			"		group by cal.id ";
	private static final String callMainQuey=	" SELECT @curRow := @curRow + 1 AS row_number, A.* FROM (" + 
			" select id,vehicle_id, gov_code, CALLER_TEL ,CASE_SEQ, CREATE_DTIME,CREATE_DTIME1, '0' as is_other,ifnull(dt_in,'') as dt_in,ifnull(dt_out,'') as dt_out, ifnull(till_in,'') as till_in , ifnull(till_out,'') as till_out,ifnull(dt_hos,'') as dt_hos,KHR_CD,HOUSE_CD,KHRLL_CD, STRT_CD,ETC_ADDR,PAT_FNAME, PAT_LNAME, driver_name, driver_phone,  doctor_name, doctor_phone,is_urgent,LAT,LNG,driver_id,doctor_id  from v_call  " + 
			" union select a.id, a.vehicle_id, b.gov_code, phone,code, DATE_FORMAT(a.datecreated, '%Y-%m-%d %H:%i'),'','1','','','','','','','','','','','','','','','','',0,0,0,0,0 from fleet_call_other a  " + 
			" inner join fleet_vehicle b on b.id=a.vehicle_id where is_closed=2  " + 
			"	order by doctor_name,CREATE_DTIME " + 
			" )A " + 
			" JOIN    (SELECT @curRow := 0) r ";
	
	private static final String userbranchquery = "select id , branch_name from fleet_branch where id >=1 and id<=4 order by id";
	
	//begining of the new queries 
	private static final String userListQuery  = " "
			+ " select \r\n" + 
			"	username , \r\n" + 
			"	firstname , \r\n" + 
			"	lastname , \r\n" + 
			"	phonenumber\r\n" + 
			"	\r\n" + 
			"	from banqtechcore_user  order by id desc ";
	
	
	
	
	
	
}