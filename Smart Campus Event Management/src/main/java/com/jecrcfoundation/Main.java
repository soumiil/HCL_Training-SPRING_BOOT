package com.jecrcfoundation;

import com.jecrcfoundation.service.EventService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        EventService eventService = context.getBean(EventService.class);

        User user = context.getBean(User.class);

        eventService.registerForEvent(user);
    }
}
