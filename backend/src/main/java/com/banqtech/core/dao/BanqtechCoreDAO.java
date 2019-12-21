package com.banqtech.core.dao;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import com.banqtech.core.model.Menu;

public interface BanqtechCoreDAO {

    public List<Menu> getRoleMenus(String rolename);
    public boolean saveObject(Object menu);
    public List<Menu> getSystemMenus();
    public Object getCurrentHQL(String hql,String loadId);
    public boolean saveNative(String query , Object[] params);
    public List getList(String hql);
    public Object getCurrentById(String hql , long id);
    public boolean updateRecord(Object object);
    public Object getObjectByAnyField(String hql, String fiealdValue);
    public Object getHqlSingleResult(String hql);
    //public DataSourceResult getKendoGridData(String jsonString);
    
}
