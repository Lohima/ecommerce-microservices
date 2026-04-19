package com.microservices.productservice.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "users-service")
public interface UserClient {
    @GetMapping("/users")
    List<String> getAllUsers();
}
