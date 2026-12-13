package com.jecrc.eventmanagement.runner;

import com.jecrc.eventmanagement.config.CollegeConfig;
import com.jecrc.eventmanagement.config.EventConfig;
import com.jecrc.eventmanagement.config.RegistrationConfig;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupReportRunner implements ApplicationRunner {

    private final CollegeConfig collegeConfig;
    private final EventConfig eventConfig;
    private final RegistrationConfig registrationConfig;

    public StartupReportRunner(
            CollegeConfig collegeConfig,
            EventConfig eventConfig,
            RegistrationConfig registrationConfig) {

        this.collegeConfig = collegeConfig;
        this.eventConfig = eventConfig;
        this.registrationConfig = registrationConfig;
    }

    @Override
    public void run(ApplicationArguments args) {

        System.out.println("\n--- APPLICATION STARTUP REPORT ---");

        System.out.println("Application: Smart College Event Management System");

        System.out.println("Academic Year: "
                + collegeConfig.getAcademicYear());

        System.out.println("Maximum Participants: "
                + registrationConfig.getMaxParticipants());

        System.out.println("Registration Fee: Rs. "
                + registrationConfig.getFee());

        System.out.println("Early Bird Discount: "
                + registrationConfig.getDiscount() + "%");

        System.out.println("Event Organizer: "
                + eventConfig.getOrganizer());
    }
}