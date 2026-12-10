package com.campuscare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CollegeRequest(
        @NotBlank(message = "College name is required.")
        @Size(max = 150, message = "College name cannot exceed 150 characters.")
        String name,

        @NotBlank(message = "College code is required.")
        @Size(max = 30, message = "College code cannot exceed 30 characters.")
        @Pattern(
                regexp = "^[a-zA-Z0-9_-]+$",
                message = "College code can contain only letters, numbers, hyphens and underscores."
        )
        String code,

        @NotBlank(message = "College email domain is required.")
        @Size(max = 150, message = "Email domain cannot exceed 150 characters.")
        @Pattern(
                regexp = "(?i)^[a-z0-9](?:[a-z0-9-]*[a-z0-9])?(?:\\.[a-z0-9](?:[a-z0-9-]*[a-z0-9])?)+$",
                message = "Please enter a valid email domain, without @."
        )
        String emailDomain

    ) {}





