package com.banqtech.dao.core;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.banqtech.model.core.DataSourceResult;
import com.banqtech.model.core.User2;


public interface BanqtechCoreNativeDAO {
	public DataSourceResult getGeneralKendoGridData(String jsonString,Object[] queryparameters);
	
	@SuppressWarnings("rawtypes")
	public List getNativeList(String query,Object[] queryparameters);
	public Object getCurrentObject(String query , Object[] queryparameters);
	public Object getBanqtechCurrentObject(String query , Object[] queryparameters);
	public Object getNativeListSP(String query);
	public boolean deleteRecord(String deleteQuery , Object[] params);
	public Long queryForLong(String countQuery , Object[] params);
	public double getTotalKm(String d,String v,String f);
	public boolean deleteRecordByMultiParam(String query , Object[] params , int[] types);
	public List getListByNamedParam(String query , Map<String, List> param);

	public void updateRecord(String deleteQuery , Object[] params );
	public String getCurrentField(String query , Object[] params);
	   
    public Object getSingleObjectById(String query ,Object[] params , String rowMapperClassPath);
    public Object getSingleObjectByMultiField(String query, Object[] params , String rowMapperClassPath);
    public Collection findAll(String query , Object[] params , String rowMapperClassPath);
	public long insertObjectAndGetId(String insertQuery , Object[] params );
	
	public boolean isUserExistWithCurrentEmail(String email);
	

	
}
