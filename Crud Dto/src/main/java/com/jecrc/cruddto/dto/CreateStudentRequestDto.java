package com.jecrc.cruddto.dto;

public record CreateStudentRequestDto(
        String name,
        int age,
        String email,
        int rollNo,
        String subject
) {}
