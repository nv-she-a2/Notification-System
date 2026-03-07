package com.example.myapp.service;

import com.example.myapp.service.sender.NotificationSenderFactory;

import java.time.LocalDateTime;

public class NotificationDispatcher {
    private final NotificationSenderFactory senderFactory;

    public NotificationDispatcher(NotificationSenderFactory senderFactory) {
        this.senderFactory = senderFactory;
    }

    public void dispatch(Notification notification) {
        senderFactory.getSender(notification.getChannel())
                .ifPresentOrElse(sender -> sender.send(notification),
                        () -> System.out.println("Unsupported notification channel: " + notification.getChannel()));
    }

    public void schedule(Notification notification, LocalDateTime scheduledTime) {
        senderFactory.getSchedulableSender(notification.getChannel())
                .ifPresentOrElse(sender -> sender.schedule(notification, scheduledTime),
                        () -> System.out.println("Scheduling not supported for notification channel: " + notification.getChannel()));
    }
}
