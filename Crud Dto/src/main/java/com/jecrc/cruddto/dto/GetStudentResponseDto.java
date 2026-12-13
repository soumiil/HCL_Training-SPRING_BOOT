package com.jecrc.cruddto.dto;

import java.time.LocalDateTime;

public record GetStudentResponseDto(
        Long id,
        String name,
        int age,
        String email,
        int rollNo,
        String subject,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
