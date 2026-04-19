package com.microservices.orderservice;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@Getter
@Setter
public class Order {
    public enum OrderStatus {
        PLACED,
        CONFIRMED,
        SHIPPED,
        DELIVERED,
        CANCELLED
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private Long userId;

    private Long productId;     // reference only (NOT foreign key)
    private String productName; // snapshot at order time
    private int quantity;
    private double price;

    private double totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status; // PLACED, CONFIRMED, SHIPPED, etc.

    private LocalDateTime orderDate;
}
