package com.campuscare.repository;

import com.campuscare.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Enrollment number must be unique inside one college
    boolean existsByCollegeIdAndEnrollmentNumberIgnoreCase(Long collegeId,
                                                           String enrollmentNumber);
}
