package com.jecrc.cruddto.dto;

import java.time.LocalDateTime;

public record CreateStudentResponseDto(
        Long id,
        String name,
        int age,
        String email,
        int rollNo,
        String subject,
        String message,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}