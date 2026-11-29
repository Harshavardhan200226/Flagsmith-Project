package com.normal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.normal.service.TriageService;

@SpringBootApplication
public class GreenfieldApplication {

	public static void main(String[] args) {
		SpringApplication.run(GreenfieldApplication.class, args);
	}
	  @Bean
	    TriageService triageService() {
	        return new TriageService();
	  }
}
