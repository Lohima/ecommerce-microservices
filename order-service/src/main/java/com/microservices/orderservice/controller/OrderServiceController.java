package com.microservices.orderservice.controller;

import com.microservices.orderservice.OrderRequest;
import com.microservices.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderServiceController {
    public final OrderService orderService;
    public OrderServiceController(OrderService orderService){
        this.orderService = orderService;
    }

    @PostMapping("/users/{userId}/orders")
    public String placeOrder(@PathVariable Long userId,@RequestBody OrderRequest orderRequest){
        return this.orderService.placeOrder(userId,orderRequest);
    }
}
