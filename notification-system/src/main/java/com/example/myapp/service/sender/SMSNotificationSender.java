package com.example.myapp.service.sender;

import com.example.myapp.service.Notification;

import java.time.LocalDateTime;

public class SMSNotificationSender implements SchedulableNotificationSender {
    @Override
    public void schedule(Notification notification, LocalDateTime scheduledTime) {
        System.out.println("Scheduling SMS to " + notification.getRecipient() + " at " + scheduledTime);
    }

    @Override
    public void send(Notification notification) {
        System.out.println("Sending SMS to " + notification.getRecipient());
    }
}
