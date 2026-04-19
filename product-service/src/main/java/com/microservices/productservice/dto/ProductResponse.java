package com.microservices.productservice.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Data
@Getter
@Setter
public class ProductResponse {
    private Long productId;
    private String productName;
    private BigDecimal price;
    private Integer stockQuantity;
}
