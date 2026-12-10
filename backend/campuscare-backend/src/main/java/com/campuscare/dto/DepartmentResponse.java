package com.campuscare.dto;

import java.time.LocalDateTime;

public record DepartmentResponse(
        Long id,
        String name,
        Long collegeId,
        boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
 ) {
}
