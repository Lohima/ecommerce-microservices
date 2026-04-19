package com.microservices.userservice.controller;

import com.microservices.userservice.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController{
    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }
    @GetMapping("/users")
    public List<String> getAllUsers() throws InterruptedException {
//        double random = Math.random();
//
//        if (random < 0.6) {
//            // 60% chance: Fast failure (perfect for testing retries)
//            System.out.println("UserService: Fast failure simulation");
//            throw new RuntimeException("Service temporarily unavailable");
//        } else if (random < 0.8) {
//            // 20% chance: Slow response (perfect for testing timeouts)
//            System.out.println("UserService: Slow response simulation (2s delay)");
//            Thread.sleep(2000);
//            return this.userService.getAllUsers();
//        } else {
//            // 20% chance: Fast success
//            System.out.println("UserService: Fast success");
//            return this.userService.getAllUsers();
//        }
        return this.userService.getAllUsers();
    }
}