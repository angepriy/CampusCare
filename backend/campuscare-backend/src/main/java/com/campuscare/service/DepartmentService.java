package com.campuscare.service;

import com.campuscare.dto.DepartmentRequest;
import com.campuscare.dto.DepartmentResponse;

import java.util.List;

public interface DepartmentService {
    // Create a department inside a college
    DepartmentResponse createDepartment(Long collegeId, DepartmentRequest request);

    // All departments of a college
    List<DepartmentResponse> getDepartmentsByCollege(Long collegeId);

    // One department of a college
    DepartmentResponse getDepartment(Long collegeId, Long departmentId);

    // Rename a department
    DepartmentResponse updateDepartment(Long collegeId, Long departmentId, DepartmentRequest request);

    // Deactivate a department
    void deactivateDepartment(Long collegeId, Long departmentId);
}
