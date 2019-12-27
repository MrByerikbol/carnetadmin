package com.banqtech.dao.core;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.model.core.User;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


@Repository("userdao")
public class UserDAOImpl implements UserDAO {
    @PersistenceContext
    private EntityManager em;

    @Override
    public User findByUsername(String username) {
        try {
            Query  findByuUsernameQuery = em.createQuery("select user  from User user where user.username=?1");

            findByuUsernameQuery.setParameter(1,username);

            Object result = findByuUsernameQuery.getSingleResult();

            if (result!=null){
                return (User)result;
            }
            return null;
        }
        catch(Exception e ){
            e.printStackTrace();
            return null;
        }
    }
}
