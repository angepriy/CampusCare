package com.campuscare.mapper;

import com.campuscare.dto.DepartmentRequest;
import com.campuscare.dto.DepartmentResponse;
import com.campuscare.entity.College;
import com.campuscare.entity.Department;

public class DepartmentMapper {
    private DepartmentMapper() {
        // Prevent object creation
    }

    // Convert DepartmentRequest to Department entity (college is supplied by the service)
    public static Department toEntity(DepartmentRequest request, College college) {

        Department department = new Department();

        department.setName(request.name().trim());
        department.setCollege(college);

        return department;
    }

    // Convert Department entity to DepartmentResponse
    public static DepartmentResponse toResponse(Department department) {

        return new DepartmentResponse(
                department.getId(),
                department.getName(),
                department.getCollege().getId(),
                department.isActive(),
                department.getCreatedAt(),
                department.getUpdatedAt()
        );
    }
}
