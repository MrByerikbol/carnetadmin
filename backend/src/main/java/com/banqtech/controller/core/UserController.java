package com.banqtech.controller.core;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.model.core.User;
import com.banqtech.service.core.UserService;

@RestController
@RequestMapping("/admin")
public class UserController {

    @SuppressWarnings("unused")
	@Autowired
    private UserService userService;

    @RequestMapping(value="/user", method = RequestMethod.GET)
    public List<User> listUser(){
        return  null;
    }
}
