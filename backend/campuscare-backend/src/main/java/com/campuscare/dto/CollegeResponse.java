package com.campuscare.dto;

import java.time.LocalDateTime;

public record CollegeResponse(
        Long id,

        String name,

        String code,

        String emailDomain,

        boolean isActive,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

 ) {
 }
