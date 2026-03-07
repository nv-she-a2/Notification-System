package com.example.myapp.service.sender;

import com.example.myapp.service.Notification;

import java.time.LocalDateTime;

public interface SchedulableNotificationSender extends NotificationSender {
    void schedule(Notification notification, LocalDateTime scheduledTime);
}
