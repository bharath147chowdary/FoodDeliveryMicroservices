package com.FoodDelivery.orderService.feignclients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.FoodDelivery.orderService.dtos.UserResponceDto;

@FeignClient(name = "user-service", url = "http://localhost:8081")
public interface userClient {
	
	public interface UserClient {
	    @GetMapping("/users/{id}")
	    UserResponceDto getUserById(@PathVariable Long id);
	}

	
	
}
