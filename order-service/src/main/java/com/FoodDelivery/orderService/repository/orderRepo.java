package com.FoodDelivery.orderService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FoodDelivery.orderService.dao.OrderDetaill;

public interface orderRepo extends JpaRepository<OrderDetaill, Long> {
	

}
