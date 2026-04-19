package com.microservices.notificationservice.service;

import org.springframework.stereotype.Service;

@Service
public class SMSNotificationService implements NotificationService{
    public void sendNotification(String phoneNumber) {
        System.out.println( "SMS notification sent to phone number : " +phoneNumber);
    }
}
