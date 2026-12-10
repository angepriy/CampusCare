package com.campuscare.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "students",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_student_user", columnNames = "user_id"),
                @UniqueConstraint(
                        name = "uk_student_college_enrollment",
                        columnNames = {"college_id", "enrollment_number"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Student extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_student_user")
    )
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "college_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_student_college")
    )
    private College college;

    @Column(name = "enrollment_number", nullable = false, length = 30)
    private String enrollmentNumber;
}
