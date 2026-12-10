package com.campuscare.entity;


import com.campuscare.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "users",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_user_email",
                columnNames = "email"
        ),
        indexes = @Index(
                name = "idx_user_college_role",
                columnList = "college_id, role"
        )
)
@Getter
@Setter
@NoArgsConstructor
public class User  extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 150)
    private String email;

    // Will always store a BCrypt hash (60 chars), never the plain password
    @Column(nullable = false, length = 100)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "college_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_user_college")
    )
    private College college;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;
}
