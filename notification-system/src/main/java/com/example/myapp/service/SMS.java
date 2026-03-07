package com.example.myapp.service;

import com.example.myapp.enums.Channel;

public class SMS implements Notification {
    private final String toPhoneNumber;
    private final String message;

    public SMS(String toPhoneNumber, String message) {
        this.toPhoneNumber = toPhoneNumber;
        this.message = message;
    }

    @Override
    public Channel getChannel() {
        return Channel.SMS;
    }

    @Override
    public String getRecipient() {
        return toPhoneNumber;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
