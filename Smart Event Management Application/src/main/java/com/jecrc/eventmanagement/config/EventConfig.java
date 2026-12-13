package com.jecrc.eventmanagement.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EventConfig {

    @Value("${event.name}")
    private String name;

    @Value("${event.category}")
    private String category;

    @Value("${event.venue}")
    private String venue;

    @Value("${event.date}")
    private String date;

    @Value("${event.organizer}")
    private String organizer;

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getVenue() {
        return venue;
    }

    public String getDate() {
        return date;
    }

    public String getOrganizer() {
        return organizer;
    }
}