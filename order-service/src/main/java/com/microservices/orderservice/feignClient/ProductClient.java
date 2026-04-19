package com.microservices.orderservice.feignClient;

import com.microservices.orderservice.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient("product-service")
public interface ProductClient {
    @GetMapping("/products/{id}/count")
    int getProductCountById(@PathVariable("id") Long productId);

    @PostMapping("/products/{productId}/{count}")
    void updateProductCount(@PathVariable Long productId,@PathVariable("count") int remainingProducts);

    @GetMapping("/products/{productId}")
    ProductResponse getProductDetails(@PathVariable Long productId);
}
