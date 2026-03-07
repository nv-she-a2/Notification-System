package com.example.myapp.service.sender;

import com.example.myapp.enums.Channel;

import java.util.Optional;

public interface NotificationSenderFactory {
    Optional<NotificationSender> getSender(Channel channel);
    Optional<SchedulableNotificationSender> getSchedulableSender(Channel channel);
}
