package com.microservices.userservice.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    public List<String> getAllUsers(){
        return List.of("Alice", "Bob", "Charlie");
    }
}
