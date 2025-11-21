package com.FoodDelivery.orderService.feignclients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.FoodDelivery.orderService.config.FeignConfig;
import com.FoodDelivery.orderService.dtos.ResponceRestaurantDto;

@FeignClient(name = "Restaurant-services",configuration = FeignConfig.class)
public interface RestaurantClient {

	    @GetMapping("/Restaurant/name/{name}")
	    ResponceRestaurantDto getRestarentByName(@PathVariable String Restroname);
	    
	    @GetMapping("/Restaurant/{id}")
		ResponceRestaurantDto getRestarentById(@PathVariable("id") Long RestroId); 
	
}
