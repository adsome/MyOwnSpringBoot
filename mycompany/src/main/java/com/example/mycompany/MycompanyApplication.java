package com.example.mycompany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class MycompanyApplication {

	public static void main(String[] args) {
		SpringApplication.run(MycompanyApplication.class, args);
	}

//	@Bean // Example of defining a common utility Bean
//	public RestTemplate restTemplate() {
//		// A utility class managed by Spring IoC
//		return new RestTemplate();
//	}
}
