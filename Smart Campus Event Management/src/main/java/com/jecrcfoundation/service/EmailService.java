package com.jecrcfoundation.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("emailNotificationBean")
@Qualifier
public class EmailService implements NotificationService {
    @Override
    public void sendNotification() {
        System.out.println("Event registration done, email sent.");
    }
}
