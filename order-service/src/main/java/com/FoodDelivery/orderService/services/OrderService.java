package com.FoodDelivery.orderService.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FoodDelivery.orderService.dao.OrderDetaill;
import com.FoodDelivery.orderService.dao.OrderItem;
import com.FoodDelivery.orderService.dtos.OrderDto;
import com.FoodDelivery.orderService.dtos.OrderItemDTO;
import com.FoodDelivery.orderService.dtos.OrderRequestDto;
import com.FoodDelivery.orderService.dtos.ResponceRestaurantDto;
import com.FoodDelivery.orderService.feignclients.RestaurantClient;
import com.FoodDelivery.orderService.repository.orderRepo;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final RestaurantClient restaurantClient;
  
    private final orderRepo orderRepository;

    @Autowired
    public OrderService(RestaurantClient restaurantClient,orderRepo orderRepository) {
        this.restaurantClient = restaurantClient;
        this.orderRepository = orderRepository;
    }

    public Object getOrderById(Long id) {
        // TODO: implement retrieval from repository when available
        return null;
    }

    public OrderDto createOrder(OrderRequestDto requestDTO) {
        Long restaurantId = requestDTO.getRestaurantId();

        double totalAmount = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();

        if (requestDTO.getItems() != null) {
            for (OrderItemDTO item : requestDTO.getItems()) {
                long menuItemId = item.getMenuItemId();
                int quantity = item.getQuantity();
                double price = getMenuItemPrice(menuItemId, restaurantId);
                totalAmount += price * quantity;
                ;
            }
        }
        
        

        // Create order DAO object (items left empty until repository/persistence is wired)
        
        OrderDetaill newOrder = new OrderDetaill(requestDTO.getUserId(), restaurantId, "initial", totalAmount, new ArrayList<>());
        
        for (OrderItemDTO item : requestDTO.getItems()) {
        orderItems.add(new OrderItem(item.getMenuItemId(), item.getQuantity(), newOrder));
        }
        newOrder.setItems(orderItems);
    
        OrderDetaill savedOrder = orderRepository.save(newOrder);
        // Map to OrderDto to return; fill fields from request and calculated total
        OrderDto dto = new OrderDto(
				savedOrder.getId(),
				savedOrder.getStatus(),
				savedOrder.getTotalAmount(),
				savedOrder.getUserId(),
				savedOrder.getRestaurantId(),
				requestDTO.getItems()
		);

        return dto;
    }

    public double getMenuItemPrice(long menuItemId, long restaurantId) {
        double cost = 0.0;
        ResponceRestaurantDto resDto = null;
try {
         resDto = restaurantClient.getRestarentById(restaurantId);
}catch(Exception e) {
	System.out.println("Exception in fetching restaurant details: " + e.getMessage());
}
        if (resDto != null && resDto.getIteamMenu() != null) {
            cost = resDto.getIteamMenu().stream()
                    .filter(item -> item.getIteamId() == menuItemId)
                    .findFirst()
                    .map(item -> item.getIteamPrice())
                    .orElse(0.0);
        }
        if (cost == 0.0) {
            throw new RuntimeException("Menu item not found with id: " + menuItemId + " in restaurant id: " + restaurantId);
        }
        return cost;
    }

}