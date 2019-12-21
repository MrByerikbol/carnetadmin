package com.banqtech.core.dao;

import com.banqtech.core.model.User;


public interface UserDAO  {

    User findByUsername(String username);

    // public boolean addMenu(Menu menu);

}
