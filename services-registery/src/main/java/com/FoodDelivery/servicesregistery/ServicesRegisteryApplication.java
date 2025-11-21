package com.FoodDelivery.servicesregistery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ServicesRegisteryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServicesRegisteryApplication.class, args);
	}

}
