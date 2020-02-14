package com.banqtech;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.config.MethodInvokingFactoryBean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.context.SecurityContextHolder;
@SpringBootApplication
//@EnableTransactionManagement
public class SpringBootVuejsApplication extends SpringBootServletInitializer /* implements CommandLineRunner */{
	private static Logger logger = LogManager.getLogger(SpringBootVuejsApplication.class);

	/*
	 * @Override protected SpringApplicationBuilder
	 * configure(SpringApplicationBuilder application) { return
	 * application.sources(SpringBootVuejsApplication.class); }
	 */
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
	@Bean
	public MethodInvokingFactoryBean methodInvokingFactoryBean() {
	    MethodInvokingFactoryBean methodInvokingFactoryBean = new MethodInvokingFactoryBean();
	    methodInvokingFactoryBean.setTargetClass(SecurityContextHolder.class);
	    methodInvokingFactoryBean.setTargetMethod("setStrategyName");
	    methodInvokingFactoryBean.setArguments(new String[]{SecurityContextHolder.MODE_INHERITABLETHREADLOCAL});
	    return methodInvokingFactoryBean;
	}
}
