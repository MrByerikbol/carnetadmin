package com.banqtech;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
@SpringBootApplication
public class SpringBootVuejsApplication extends SpringBootServletInitializer{
	private static Logger logger = LogManager.getLogger(SpringBootVuejsApplication.class);
	
	public static void main(String[] args) {	
		logger.info("hey joloochoo ");
		SpringApplication.run(SpringBootVuejsApplication.class, args);
	}
}
