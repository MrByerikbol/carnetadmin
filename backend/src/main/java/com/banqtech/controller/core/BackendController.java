package com.banqtech.controller.core;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController()
@RequestMapping("/api")
public class BackendController {



    public static final String HELLO_TEXT = "Hello from Spring Boot Backend!";



    @RequestMapping(path = "/hello")
    public @ResponseBody String sayHello() {

        return HELLO_TEXT;
    }



}
