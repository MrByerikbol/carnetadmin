package com.banqtech.core.dao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.banqtech.core.model.Menu;
import com.banqtech.core.model.Role;
import com.banqtech.core.model.RoleMenuRel;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.List;
@Transactional
@Repository("banqtechcoredao")
public class BantechCoreDAOImpl implements BanqtechCoreDAO {
	@Autowired
	JdbcTemplate jdbctemplate;
    @PersistenceContext
    EntityManager em ;
    
    public Object getObjectByAnyField(String hql, String fiealdValue) {
    	try {
    		Query query = em.createQuery(hql);
        	query.setParameter(0, fiealdValue);
        	Object object =query.getSingleResult();
        	return object;
    	}
    	catch(Exception e) {
    		System.err.println("an error occured when getting current object "+e.getMessage());
    		return null;
    	}
    }
    
    @SuppressWarnings({ "unchecked" })
	@Override
    public List<Menu> getRoleMenus(String rolename) {

        if ("ROLE_SUPER".equals(rolename)){
            Query  findByuUsernameQuery = em.createQuery("select menu from Menu menu where menu.parent_id is NULL");
            Object result = findByuUsernameQuery.getResultList();
            if (result!=null){
               // System.out.println( "this is the result "+ ((List) result).size());
                return (List<Menu>) result;
            }
            return null;
        }
        else {
        	Query findRoleByname = em.createQuery("from Role where name=:name");
        	findRoleByname.setParameter("name", rolename);
        	
        	Role role = (Role)findRoleByname.getSingleResult();
        	List<Menu> dbmenus = new ArrayList<Menu>();
        	List<RoleMenuRel> vmenus = role.getVmenus();
        	for (RoleMenuRel vmenu : vmenus) {
        		dbmenus.add(vmenu.getMenu());
        	}
        	return dbmenus;
        	
        } 
        
        //return null;
    }
    @Override
    public boolean saveObject(Object obj){
        try {
            em.persist(obj);
           
            return true;
        }catch(Exception e){
            System.out.println("dao object insert error "+e.getMessage());
            return false;
        }
    }
    @Override
    public boolean updateRecord(Object object) {
    	try {
            em.merge(object);
            //em.flush();
            return true;
        }catch(Exception e){
        	System.out.println("dao object insert error "+e.getMessage());
            return false;
        }
    }
    
    @SuppressWarnings("unchecked")
	@Override
    public List<Menu> getSystemMenus(){
    	Query menulist = em.createQuery("from Menu menu");
    	
    	return menulist.getResultList();
    }
    
    @Override 
    public boolean saveNative(String queryString,Object[] params) {
    	@SuppressWarnings("unused")
		int query = jdbctemplate.update(queryString,params);
    	
    	return true ;
    	
    }
    public Object getCurrentHQL(String hql,String loadId) {
    	Query query=  em.createQuery(hql);
    	query.setParameter(0, loadId);
    	Object object = query.getSingleResult();
    	return object;
    }
    
    public Object getCurrentById(String hql , long id) {
    	Query query = em.createQuery(hql);
    	query.setParameter(0, id);
    	Object object =query.getSingleResult();
    	return object;
    }
    
    public List getList(String hql) {
    	
    	Query query = em.createQuery(hql);
    	
    	List resultList = query.getResultList();
    	
    	return resultList;
    }
    public Object getHqlSingleResult (String hql) {
    	Query query = em.createQuery(hql);
    	
    	return query.getSingleResult();
    }
    
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
