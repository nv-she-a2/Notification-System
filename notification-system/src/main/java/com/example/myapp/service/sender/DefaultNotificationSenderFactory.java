package com.example.myapp.service.sender;

import com.example.myapp.enums.Channel;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DefaultNotificationSenderFactory implements NotificationSenderFactory {

    private final Map<Channel, NotificationSender> senderMap;
    private final Map<Channel, SchedulableNotificationSender> schedulableSenderMap;

    public DefaultNotificationSenderFactory() {
        this.senderMap = new HashMap<>();
        this.schedulableSenderMap = new HashMap<>();

        EmailNotificationSender emailSender = new EmailNotificationSender();
        PushNotificationSender pushSender = new PushNotificationSender();
        SMSNotificationSender smsSender = new SMSNotificationSender();

        senderMap.put(Channel.EMAIL, emailSender);
        senderMap.put(Channel.PUSH, pushSender);
        senderMap.put(Channel.SMS, smsSender);

        schedulableSenderMap.put(Channel.EMAIL, emailSender);
        schedulableSenderMap.put(Channel.PUSH, pushSender);
        schedulableSenderMap.put(Channel.SMS, smsSender);
    }

    @Override
    public Optional<NotificationSender> getSender(Channel channel) {
        return Optional.ofNullable(senderMap.get(channel));
    }

    @Override
    public Optional<SchedulableNotificationSender> getSchedulableSender(Channel channel) {
        return Optional.ofNullable(schedulableSenderMap.get(channel));
    }
}
