package com.microservices.productservice.service;

import com.microservices.productservice.dto.ProductResponse;
import com.microservices.productservice.entity.Product;
import com.microservices.productservice.feignclient.UserClient;
import com.microservices.productservice.repository.ProductRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
public class ProductService {
    private final UserClient userClient;
    private final ProductRepository productRepository;

    public ProductService(UserClient userClient, ProductRepository productRepository) {
        this.userClient = userClient;
        this.productRepository = productRepository;
    }

//    public List<String> getProducts(){
//        return List.of("Laptop", "Smartphone", "Tablet");
//    }
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "getUsersFallback")
    public List<String> getUsersFromService(){
        return userClient.getAllUsers();
    }


    @Retry(name = "userService")
    @CircuitBreaker(name = "userService", fallbackMethod = "getUsersFallback")
    public List<String> getUsersFromServiceRetry(){
        System.out.println("Calling UserService at " + LocalTime.now());
        return userClient.getAllUsers();//retry dont require completable future
    }

    @TimeLimiter(name = "userService")
    @CircuitBreaker(name = "userService", fallbackMethod = "getUsersFallbackTimeout")
    public CompletableFuture<List<String>> getUsersFromServiceWithTimeout(){
        System.out.println("Calling UserService at " + LocalTime.now());
        return CompletableFuture.supplyAsync(userClient::getAllUsers);//non blocking and timeout requires completable future
    }
    public List<String> getUsersFallback(Throwable t){
        System.out.println("Fallback triggered: " + t.getMessage());
        return List.of("User service is currently unavailable. Please try again later.");
    }

    public CompletableFuture<List<String>> getUsersFallbackTimeout(Throwable t){
        System.out.println("Fallback triggered: " + t.getMessage());
        return CompletableFuture.completedFuture(List.of("User service is currently unavailable. Please try again later."));
    }

    public int getProductCountById(Long productId) {
        return productRepository.findById(productId).map(Product::getStockQuantity).
                orElse(0);
    }

    @Transactional
    public void updateProductCount(Long productId, int remainingProducts) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setStockQuantity(remainingProducts);
        //productRepository.save(product);//not required to save because of @Transactional but we can do it for clarity
    }

    public ProductResponse getProductDetails(Long productId) {
        return productRepository.findById(productId)
                .map(product -> {
                    ProductResponse response = new ProductResponse();
                    response.setProductId(product.getId());
                    response.setProductName(product.getName());
                    response.setPrice(product.getPrice());
                    response.setStockQuantity(product.getStockQuantity());
                    return response;
                })
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}
