package com.campuscare.controller;


import com.campuscare.dto.DepartmentRequest;
import com.campuscare.dto.DepartmentResponse;
import com.campuscare.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/colleges/{collegeId}/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    // Create a department
    @PostMapping
    public ResponseEntity<DepartmentResponse> createDepartment(
            @PathVariable Long collegeId,
            @Valid @RequestBody DepartmentRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(departmentService.createDepartment(collegeId, request));
    }

    // Get all departments of a college
    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getDepartments(
            @PathVariable Long collegeId) {

        return ResponseEntity.ok(departmentService.getDepartmentsByCollege(collegeId));
    }

    // Get one department
    @GetMapping("/{departmentId}")
    public ResponseEntity<DepartmentResponse> getDepartment(
            @PathVariable Long collegeId,
            @PathVariable Long departmentId) {

        return ResponseEntity.ok(departmentService.getDepartment(collegeId, departmentId));
    }

    // Rename a department
    @PutMapping("/{departmentId}")
    public ResponseEntity<DepartmentResponse> updateDepartment(
            @PathVariable Long collegeId,
            @PathVariable Long departmentId,
            @Valid @RequestBody DepartmentRequest request) {

        return ResponseEntity.ok(
                departmentService.updateDepartment(collegeId, departmentId, request)
        );
    }

    // Deactivate a department
    @PatchMapping("/{departmentId}/deactivate")
    public ResponseEntity<Void> deactivateDepartment(
            @PathVariable Long collegeId,
            @PathVariable Long departmentId) {

        departmentService.deactivateDepartment(collegeId, departmentId);

        return ResponseEntity.noContent().build();
    }
}
