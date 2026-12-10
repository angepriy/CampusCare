package com.campuscare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record StudentRegistrationRequest(
        @NotBlank(message = "Full name is required.")
        @Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters.")
        @Pattern(
                regexp = "^[\\p{L} .'-]+$",
                message = "Full name can contain only letters, spaces, dots, apostrophes and hyphens."
        )
        String fullName,

        @NotBlank(message = "Email is required.")
        @Email(message = "Please enter a valid email address.")
        @Size(max = 150, message = "Email cannot exceed 150 characters.")
        String email,

        @NotBlank(message = "Password is required.")
        @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters.")
        @Pattern(
                regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
                message = "Password must contain at least one letter and one number."
        )
        String password,

        @NotBlank(message = "Enrollment number is required.")
        @Size(max = 30, message = "Enrollment number cannot exceed 30 characters.")
        @Pattern(
                regexp = "^[A-Za-z0-9/-]+$",
                message = "Enrollment number can contain only letters, numbers, / and -."
        )
        String enrollmentNumber
) {
}
