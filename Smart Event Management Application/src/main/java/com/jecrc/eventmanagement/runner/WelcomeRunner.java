package com.jecrc.eventmanagement.runner;

import com.jecrc.eventmanagement.config.CollegeConfig;
import com.jecrc.eventmanagement.config.EventConfig;
import com.jecrc.eventmanagement.config.RegistrationConfig;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class WelcomeRunner implements CommandLineRunner {

    private final CollegeConfig collegeConfig;
    private final EventConfig eventConfig;
    private final RegistrationConfig registrationConfig;

    public WelcomeRunner(
            CollegeConfig collegeConfig,
            EventConfig eventConfig,
            RegistrationConfig registrationConfig) {

        this.collegeConfig = collegeConfig;
        this.eventConfig = eventConfig;
        this.registrationConfig = registrationConfig;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n--- WELCOME TO TECHFEST 2026 ---");

        System.out.println("College: " + collegeConfig.getName());
        System.out.println("Event: " + eventConfig.getName());
        System.out.println("Venue: " + eventConfig.getVenue());

        String status;

        if(registrationConfig.isEnabled()) {
            status = "OPEN";
        } else {
            status = "CLOSED";
        }

        System.out.println("Registration Status: " + status);
    }
}