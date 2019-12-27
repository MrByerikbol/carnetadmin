package com.banqtech.dao.core;

import com.banqtech.model.core.User;


public interface UserDAO  {

    User findByUsername(String username);

    // public boolean addMenu(Menu menu);

}
