package com.microservices.productservice.controller;

import com.microservices.productservice.dto.ProductResponse;
import com.microservices.productservice.entity.Product;
import com.microservices.productservice.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
public class ProductServiceController {
    private final ProductService productService;

    public ProductServiceController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    List<Product> getProducts(){
        return this.productService.getAllProducts();
    }

    @GetMapping("/products/users")
    List<String> getUsersFromService(){
        return this.productService.getUsersFromService();
    }

    @GetMapping("/products/users-retry")
    List<String> getUsersFromServiceRetry(){
        return this.productService.getUsersFromServiceRetry();
    }

    @GetMapping("/products/users-timeout")
    CompletableFuture<List<String>> getUsersFromServiceWithTimeout(){
        return this.productService.getUsersFromServiceWithTimeout();
    }

    @GetMapping("products/{id}/count")
    int getProductCountById(@PathVariable("id") Long productId){
        return this.productService.getProductCountById(productId);
    }

    @PostMapping("/products/{productId}/{count}")
    void updateProductCount(@PathVariable Long productId,@PathVariable("count") int remainingProducts){
        this.productService.updateProductCount(productId,remainingProducts);
    }

    @GetMapping("/products/{productId}")
    ProductResponse getProductDetails(@PathVariable Long productId){
        return this.productService.getProductDetails(productId);
    }

}
