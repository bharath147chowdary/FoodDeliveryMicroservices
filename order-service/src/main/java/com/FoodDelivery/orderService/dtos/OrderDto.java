package com.FoodDelivery.orderService.dtos;

import java.util.List;

  public record   OrderDto ( Long id,
  String status,
  Double totalAmount,
  Long userId,
  Long restaurantId,
  List<OrderItemDTO> items) {
	  
  }
