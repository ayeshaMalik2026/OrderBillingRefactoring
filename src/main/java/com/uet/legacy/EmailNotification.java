package com.uet.legacy;

public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}