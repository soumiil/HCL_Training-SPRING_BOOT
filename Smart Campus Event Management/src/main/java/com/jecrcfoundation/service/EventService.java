package com.jecrcfoundation.service;

import com.jecrcfoundation.User;
import com.jecrcfoundation.event.Event;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EventService {
    private final NotificationService notificationService;
    private final Event event;

    public EventService(@Qualifier("smsNotificationBean") NotificationService notificationService,
                        Event event) {
        this.notificationService = notificationService;
        this.event = event;
    }

    public void registerForEvent(User user) {
        System.out.println("Event registration in process please wait...");
        System.out.println(user.getName() + " has registered successfully for " + this.event.getEventName() + "!");
        notificationService.sendNotification();
    }
}
