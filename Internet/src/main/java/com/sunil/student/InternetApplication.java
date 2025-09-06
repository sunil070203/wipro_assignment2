package com.sunil.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class InternetApplication {

	public static void main(String[] args) {
	ConfigurableApplicationContext connect 	= SpringApplication.run(InternetApplication.class, args);
		
//		Home h = new Home();
//		h.connect();
	
	Home h = connect.getBean(Home.class);
	h.connect();
	
	}

}
