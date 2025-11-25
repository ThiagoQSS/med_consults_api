package com.consultsapi.pweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@EnableSpringDataWebSupport
@SpringBootApplication
public class PwebApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(PwebApplication.class, args);
	}

}
