package com.campuscare.service.impl;


import com.campuscare.dto.StudentRegistrationRequest;
import com.campuscare.dto.StudentResponse;
import com.campuscare.entity.College;
import com.campuscare.entity.Student;
import com.campuscare.entity.User;
import com.campuscare.exception.DuplicateResourceException;
import com.campuscare.mapper.StudentMapper;
import com.campuscare.repository.CollegeRepository;
import com.campuscare.repository.StudentRepository;
import com.campuscare.repository.UserRepository;
import com.campuscare.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl  implements StudentService {
    private final CollegeRepository collegeRepository;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    // Self-registration of a student
    @Override
    public StudentResponse registerStudent(StudentRegistrationRequest request) {

        // 1. Normalize input
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String enrollmentNumber = request.enrollmentNumber().trim().toUpperCase(Locale.ROOT);

        // 2. Identify the college from the email domain
        String domain = extractDomain(email);

        College college = collegeRepository.findByEmailDomainIgnoreCase(domain)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Your college is not registered on CampusCare. "
                                + "Please use your official college email."
                ));

        if (!college.isActive()) {
            throw new IllegalArgumentException(
                    "Registrations are currently closed for this college."
            );
        }

        // 3. Duplicate checks
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateResourceException(
                    "An account with this email already exists."
            );
        }

        if (studentRepository.existsByCollegeIdAndEnrollmentNumberIgnoreCase(
                college.getId(), enrollmentNumber)) {

            throw new DuplicateResourceException(
                    "This enrollment number is already registered in your college."
            );
        }

        // 4. Hash the password and save user + student (one transaction)
        String encodedPassword = passwordEncoder.encode(request.password());

        User user = userRepository.save(
                StudentMapper.toUser(request.fullName(), email, encodedPassword, college)
        );

        Student student = studentRepository.save(
                StudentMapper.toStudent(enrollmentNumber, user, college)
        );

        return StudentMapper.toResponse(student);
    }

    // "rahul@xyz.edu.in" -> "xyz.edu.in"
    private String extractDomain(String email) {

        int atIndex = email.lastIndexOf('@');

        if (atIndex <= 0 || atIndex == email.length() - 1) {
            throw new IllegalArgumentException("Invalid email address.");
        }

        return email.substring(atIndex + 1);
    }
}
