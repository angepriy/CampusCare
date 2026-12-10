package com.campuscare.mapper;

import com.campuscare.dto.StudentResponse;
import com.campuscare.entity.College;
import com.campuscare.entity.Student;
import com.campuscare.entity.User;
import com.campuscare.enums.Role;

public class StudentMapper {
    private StudentMapper() {
        // Prevent object creation
    }

    // Build the login account of a student (password must already be hashed)
    public static User toUser(String fullName, String email, String encodedPassword, College college) {

        User user = new User();

        user.setFullName(fullName.trim());
        user.setEmail(email);
        user.setPassword(encodedPassword);
        user.setRole(Role.STUDENT);
        user.setCollege(college);

        return user;
    }

    // Build the student profile linked to the user
    public static Student toStudent(String enrollmentNumber, User user, College college) {

        Student student = new Student();

        student.setEnrollmentNumber(enrollmentNumber);
        student.setUser(user);
        student.setCollege(college);

        return student;
    }

    // Convert Student to safe response
    public static StudentResponse toResponse(Student student) {

        User user = student.getUser();
        College college = student.getCollege();

        return new StudentResponse(
                user.getId(),
                student.getId(),
                user.getFullName(),
                user.getEmail(),
                student.getEnrollmentNumber(),
                user.getRole(),
                college.getId(),
                college.getName(),
                student.getCreatedAt()
        );
    }
}
