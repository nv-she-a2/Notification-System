package com.example.myapp.service;

import com.example.myapp.enums.Channel;

public interface Notification {
    Channel getChannel();
    String getRecipient();
    String getMessage();
}
