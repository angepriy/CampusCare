package com.campuscare.controller;


import com.campuscare.dto.CollegeRequest;
import com.campuscare.dto.CollegeResponse;
import com.campuscare.entity.College;
import com.campuscare.mapper.CollegeMapper;
import com.campuscare.service.CollegeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/colleges")
@RequiredArgsConstructor
public class CollegeController {
    private final CollegeService collegeService;

    // Create a new college
    @PostMapping
    public ResponseEntity<CollegeResponse> createCollege(
            @Valid @RequestBody CollegeRequest request) {

        College college = CollegeMapper.toEntity(request);
        College savedCollege = collegeService.createCollege(college);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CollegeMapper.toResponse(savedCollege));
    }

    // Get all colleges
    @GetMapping
    public ResponseEntity<List<CollegeResponse>> getAllColleges() {

        List<CollegeResponse> colleges = collegeService.getAllColleges()
                .stream()
                .map(CollegeMapper::toResponse)
                .toList();

        return ResponseEntity.ok(colleges);
    }

    // Get college by ID
    @GetMapping("/{id}")
    public ResponseEntity<CollegeResponse> getCollegeById(
            @PathVariable Long id) {

        return collegeService.getCollegeById(id)
                .map(CollegeMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get college by code
    @GetMapping("/code/{code}")
    public ResponseEntity<CollegeResponse> getCollegeByCode(
            @PathVariable String code) {

        return collegeService.getCollegeByCode(code)
                .map(CollegeMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update college
    @PutMapping("/{id}")
    public ResponseEntity<CollegeResponse> updateCollege(
            @PathVariable Long id,
            @Valid @RequestBody CollegeRequest request) {

        College college = CollegeMapper.toEntity(request);
        College updatedCollege = collegeService.updateCollege(id, college);

        return ResponseEntity.ok(
                CollegeMapper.toResponse(updatedCollege)
        );
    }

    // Deactivate college
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateCollege(
            @PathVariable Long id) {

        collegeService.deactivateCollege(id);

        return ResponseEntity.noContent().build();
    }
}
