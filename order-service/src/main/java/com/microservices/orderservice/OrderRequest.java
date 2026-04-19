package com.microservices.orderservice;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OrderRequest {
    Long productId;
    int quantity;
}
