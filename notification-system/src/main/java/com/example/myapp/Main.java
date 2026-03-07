package com.example.myapp;

import com.example.myapp.service.*;
import com.example.myapp.service.sender.DefaultNotificationSenderFactory;
import com.example.myapp.service.sender.NotificationSenderFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NotificationSenderFactory notificationSenderFactory = new DefaultNotificationSenderFactory();
        NotificationDispatcher notificationDispatcher = new NotificationDispatcher(notificationSenderFactory);

        String phone = "12345";
        String message = "Hello World!";
        Notification notification = new SMS(phone, message);
        notificationDispatcher.dispatch(notification);

        String device = "iphone";
        String title = "test push";
        Notification notification2 = new Push(device, title, message);
        notificationDispatcher.dispatch(notification2);

        String sender = "abc@gmail.com";
        String subject = "test subject";
        Notification notification3 = new Email(sender, message, subject);
        notificationDispatcher.dispatch(notification3);
    }
}