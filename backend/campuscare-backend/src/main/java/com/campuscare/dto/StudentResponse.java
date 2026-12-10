package com.campuscare.dto;

import com.campuscare.enums.Role;

import java.time.LocalDateTime;

public record StudentResponse(
        Long userId,
        Long studentId,
        String fullName,
        String email,
        String enrollmentNumber,
        Role role,
        Long collegeId,
        String collegeName,
        LocalDateTime createdAt
) {
}
