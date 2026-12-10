package com.campuscare.service;

import com.campuscare.dto.StudentRegistrationRequest;
import com.campuscare.dto.StudentResponse;


public interface StudentService {
    // Self-registration of a student
    StudentResponse registerStudent(StudentRegistrationRequest request);
}
