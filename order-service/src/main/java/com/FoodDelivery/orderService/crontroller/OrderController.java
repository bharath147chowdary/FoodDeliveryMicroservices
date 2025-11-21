package com.FoodDelivery.orderService.crontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FoodDelivery.orderService.dtos.OrderDto;
import com.FoodDelivery.orderService.dtos.OrderRequestDto;
import com.FoodDelivery.orderService.services.OrderService;


@RestController
@RequestMapping("/orders")
public class OrderController {

@Autowired
    private OrderService orderService;

    @PostMapping("/createOrder")
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderRequestDto requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(requestDTO));
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<OrderDto> getOrderById(@PathVariable Long id) {
//        return orderService.getOrderById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }


}
