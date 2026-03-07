package com.example.myapp.service;

import com.example.myapp.enums.Channel;

public class Push implements Notification {
    private final String toDeviceId;
    private final String title;
    private final String body;

    public Push(String toDeviceId, String title, String body) {
        this.toDeviceId = toDeviceId;
        this.title = title;
        this.body = body;
    }

    @Override
    public Channel getChannel() {
        return Channel.PUSH;
    }

    @Override
    public String getRecipient() {
        return toDeviceId;
    }

    @Override
    public String getMessage() {
        return body;
    }

    public String getTitle() {
        return title;
    }
}
