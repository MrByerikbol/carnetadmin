package com.banqtech;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
@SpringBootApplication

public class SpringBootVuejsApplication extends SpringBootServletInitializer /* implements CommandLineRunner */{
	private static Logger logger = LogManager.getLogger(SpringBootVuejsApplication.class);

	/*
	 * @Autowired DataSource dataSource;
	 */
	public static void main(String[] args) {	
		logger.info("la illah ila Allah Muhammad rasul allah . "
				+ " Osi kunge jetkizgen Allah tagala sheksiz rizamin . ");
		SpringApplication.run(SpringBootVuejsApplication.class, args);
	}
	/*
	 * @Override public void run(String... args) throws Exception {
	 * 
	 * System.out.println("DATASOURCE = " + dataSource);
	 * 
	 * }
	 */
}
