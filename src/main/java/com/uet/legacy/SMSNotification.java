package com.uet.legacy;

public class SMSNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}