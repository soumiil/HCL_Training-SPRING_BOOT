package com.jecrc.eventmanagement.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CollegeConfig {

    private final String name;
    private final String location;
    private final String department;
    private final String academicYear;
    private final String coordinator;

    public CollegeConfig(@Value("${college.name}") String name,
                         @Value("${college.location}") String location,
                         @Value("${college.department}") String department,
                         @Value("${college.academic-year}") String academicYear,
                         @Value("${college.coordinator}") String coordinator) {
        this.name = name;
        this.location = location;
        this.department = department;
        this.academicYear = academicYear;
        this.coordinator = coordinator;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDepartment() {
        return department;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public String getCoordinator() {
        return coordinator;
    }
}