package com.campuscare.service.impl;

import com.campuscare.dto.DepartmentRequest;
import com.campuscare.dto.DepartmentResponse;
import com.campuscare.entity.College;
import com.campuscare.entity.Department;
import com.campuscare.exception.DuplicateResourceException;
import com.campuscare.exception.ResourceNotFoundException;
import com.campuscare.mapper.DepartmentMapper;
import com.campuscare.repository.CollegeRepository;
import com.campuscare.repository.DepartmentRepository;
import com.campuscare.service.DepartmentService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final CollegeRepository collegeRepository;

    // Create a department inside a college
    @Override
    public DepartmentResponse createDepartment(Long collegeId, DepartmentRequest request) {

        College college = findCollege(collegeId);

        if (!college.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot add departments to an inactive college."
            );
        }

        String name = request.name().trim();

        if (departmentRepository.existsByCollegeIdAndNameIgnoreCase(collegeId, name)) {
            throw new DuplicateResourceException(
                    "Department already exists in this college."
            );
        }

        Department saved = departmentRepository.save(
                DepartmentMapper.toEntity(request, college)
        );

        return DepartmentMapper.toResponse(saved);
    }

    // All departments of a college
    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getDepartmentsByCollege(Long collegeId) {

        findCollege(collegeId);

        return departmentRepository.findByCollegeIdOrderByNameAsc(collegeId)
                .stream()
                .map(DepartmentMapper::toResponse)
                .toList();
    }

    // One department of a college
    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartment(Long collegeId, Long departmentId) {

        return DepartmentMapper.toResponse(findDepartment(collegeId, departmentId));
    }

    // Rename a department
    @Override
    public DepartmentResponse updateDepartment(
            Long collegeId, Long departmentId, DepartmentRequest request) {

        Department department = findDepartment(collegeId, departmentId);

        String name = request.name().trim();

        if (departmentRepository.existsByCollegeIdAndNameIgnoreCaseAndIdNot(
                collegeId, name, departmentId)) {

            throw new DuplicateResourceException(
                    "Department already exists in this college."
            );
        }

        department.setName(name);

        // saveAndFlush so that updatedAt is refreshed BEFORE we build the response
        return DepartmentMapper.toResponse(departmentRepository.saveAndFlush(department));
    }

    // Deactivate a department
    @Override
    public void deactivateDepartment(Long collegeId, Long departmentId) {

        Department department = findDepartment(collegeId, departmentId);

        department.setActive(false);

        departmentRepository.save(department);
    }

    // ---------- private helpers ----------

    private College findCollege(Long collegeId) {

        validateId(collegeId, "college");

        return collegeRepository.findById(collegeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "College not found with ID: " + collegeId
                ));
    }

    // Department is always searched INSIDE its college -> one college can never see another's data
    private Department findDepartment(Long collegeId, Long departmentId) {

        validateId(collegeId, "college");
        validateId(departmentId, "department");

        return departmentRepository.findByIdAndCollegeId(departmentId, collegeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + departmentId + " in this college."
                ));
    }

    private void validateId(Long id, String entityName) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid " + entityName + " ID.");
        }
    }

}
