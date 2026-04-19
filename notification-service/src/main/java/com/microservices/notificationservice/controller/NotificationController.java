package com.microservices.notificationservice.controller;

import com.microservices.notificationservice.service.EmailNotificationService;
import com.microservices.notificationservice.service.SMSNotificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
public class NotificationController {
    private final EmailNotificationService emailNotificationService;
    private final SMSNotificationService smsNotificationService;

    public NotificationController(EmailNotificationService emailNotificationService, SMSNotificationService smsNotificationService) {
        this.emailNotificationService = emailNotificationService;
        this.smsNotificationService = smsNotificationService;
    }

    @PostMapping("/notifications")
    public String sendNotification(){
        CompletableFuture.runAsync(() ->this.emailNotificationService.sendNotification("TestUser","testmail@gmail.com"));//both start at same time not one after other
        CompletableFuture.runAsync(() ->this.smsNotificationService.sendNotification("1234567890"));
        System.out.println("Notification sending initiated...");
        return "Notifications sent successfully!";
    }
}
