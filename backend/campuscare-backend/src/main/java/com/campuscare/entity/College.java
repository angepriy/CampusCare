package com.campuscare.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

    @Entity
    @Table(
            name = "colleges",
            uniqueConstraints = {
                    @UniqueConstraint(
                            name = "uk_college_code",
                            columnNames = "code"
                    ),
                    @UniqueConstraint(
                            name = "uk_college_email_domain",
                            columnNames = "email_domain"
                    )
            }
    )
    @Getter
    @Setter
    @NoArgsConstructor
    public class College {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, length = 150)
        private String name;

        @Column(nullable = false, length = 30)
        private String code;

        @Column(name = "email_domain", nullable = false, length = 150)
        private String emailDomain;

        @Column(name = "is_active", nullable = false)
        private boolean isActive = true;

        @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;

        @Column(name = "updated_at", nullable = false)
        private LocalDateTime updatedAt;

        @PrePersist
        protected void onCreate() {
            LocalDateTime now = LocalDateTime.now();
            createdAt = now;
            updatedAt = now;
        }

        @PreUpdate
        protected void onUpdate() {
            updatedAt = LocalDateTime.now();
        }
    }


