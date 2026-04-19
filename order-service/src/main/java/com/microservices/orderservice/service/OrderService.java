package com.microservices.orderservice.service;

import com.microservices.orderservice.Order;
import com.microservices.orderservice.OrderRepository;
import com.microservices.orderservice.OrderRequest;
import com.microservices.orderservice.dto.ProductResponse;
import com.microservices.orderservice.feignClient.NotificationClient;
import com.microservices.orderservice.feignClient.ProductClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderService {
    public final ProductClient productClient;
    public final NotificationClient notificationClient;
    public final OrderRepository orderRepository;

    public OrderService(ProductClient productClient, NotificationClient notificationClient, OrderRepository orderRepository) {
        this.productClient = productClient;
        this.notificationClient = notificationClient;
        this.orderRepository = orderRepository;
    }

    public String placeOrder(Long userId, OrderRequest orderRequest){
        int count = this.productClient.getProductCountById(orderRequest.getProductId());
        if(count < 1 || count < orderRequest.getQuantity()){
            return "Product is out of stock";
        }

        // Get product details to capture product name and price
        ProductResponse productDetails = this.productClient.getProductDetails(orderRequest.getProductId());

        int remainingProducts = count - orderRequest.getQuantity();
        this.productClient.updateProductCount(orderRequest.getProductId(),remainingProducts);

        //skipping payment part wantedly
        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(orderRequest.getProductId());
        order.setProductName(productDetails.getProductName()); // Set product name from product service
        order.setQuantity(orderRequest.getQuantity());
        order.setPrice(productDetails.getPrice().doubleValue()); // Set price from product service
        order.setTotalAmount(productDetails.getPrice().doubleValue() * orderRequest.getQuantity()); // Calculate total amount
        order.setStatus(Order.OrderStatus.PLACED);
        order.setOrderDate(LocalDateTime.now());
        orderRepository.save(order);

        this.notificationClient.sendNotification();

        return "Order Placed Successfully";
    }

    public String updateStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        orderRepository.save(order);
        notificationClient.sendNotification();
        return "Order status updated to " + status;
    }

    private boolean isValidTransition(Order.OrderStatus current, Order.OrderStatus next) {
        return switch (current) {
            case PLACED -> next == Order.OrderStatus.CONFIRMED || next == Order.OrderStatus.CANCELLED;
            case CONFIRMED -> next == Order.OrderStatus.SHIPPED || next == Order.OrderStatus.CANCELLED;
            case SHIPPED -> next == Order.OrderStatus.DELIVERED;
            default -> false;
        };
    }
}
