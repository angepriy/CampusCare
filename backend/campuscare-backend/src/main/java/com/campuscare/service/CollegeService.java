package com.campuscare.service;

import com.campuscare.entity.College;

import java.util.List;
import java.util.Optional;

public interface CollegeService {

    // Create a new college
    College createCollege(College college);

    // Get all colleges
    List<College> getAllColleges();

    // Get college by ID
    Optional<College> getCollegeById(Long id);

    // Find college by unique code
    Optional<College> getCollegeByCode(String code);

    // Update college details
    College updateCollege(Long id, College college);

    // Deactivate a college
    void deactivateCollege(Long id);

}
