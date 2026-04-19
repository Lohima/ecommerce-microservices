package com.microservices.notificationservice.service;

import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService{
    public void sendNotification(String userId,String emailId) {
        System.out.println("Email notification sent to user: " +userId+" at email :" +emailId);
    }
}
