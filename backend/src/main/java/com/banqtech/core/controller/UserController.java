package com.banqtech.core.controller;

import com.banqtech.core.model.User;
import com.banqtech.core.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
