package com.campuscare.service.impl;

import com.campuscare.entity.College;
import com.campuscare.exception.DuplicateResourceException;
import com.campuscare.exception.ResourceNotFoundException;
import com.campuscare.repository.CollegeRepository;
import com.campuscare.service.CollegeService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CollegeServiceImpl implements CollegeService {
    private static final String DOMAIN_REGEX =
            "(?i)^[a-z0-9](?:[a-z0-9-]*[a-z0-9])?(?:\\.[a-z0-9](?:[a-z0-9-]*[a-z0-9])?)+$";

    private final CollegeRepository collegeRepository;

    // Create a new college
    @Override
    public College createCollege(College college) {

        validateCollegeDetails(college);

        String code = college.getCode().trim().toUpperCase(Locale.ROOT);
        String emailDomain = college.getEmailDomain().trim().toLowerCase(Locale.ROOT);

        if (collegeRepository.existsByCode(code)) {
            throw new DuplicateResourceException("College code already exists.");
        }

        if (collegeRepository.existsByEmailDomainIgnoreCase(emailDomain)) {
            throw new DuplicateResourceException("College email domain already exists.");
        }

        college.setName(college.getName().trim());
        college.setCode(code);
        college.setEmailDomain(emailDomain);
        college.setActive(true);

        return collegeRepository.save(college);
    }

    // Get all colleges
    @Override
    @Transactional(readOnly = true)
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    // Get college by ID
    @Override
    @Transactional(readOnly = true)
    public Optional<College> getCollegeById(Long id) {

        validateId(id);

        return collegeRepository.findById(id);
    }

    // Find college by unique code
    @Override
    @Transactional(readOnly = true)
    public Optional<College> getCollegeByCode(String code) {

        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("College code cannot be empty.");
        }

        return collegeRepository.findByCode(code.trim().toUpperCase(Locale.ROOT));
    }

    // Update college details
    @Override
    public College updateCollege(Long id, College updatedCollege) {

        validateId(id);
        validateCollegeDetails(updatedCollege);

        College existingCollege = collegeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "College not found with ID: " + id
                ));

        String code = updatedCollege.getCode().trim().toUpperCase(Locale.ROOT);
        String emailDomain = updatedCollege.getEmailDomain().trim().toLowerCase(Locale.ROOT);

        Optional<College> codeCollege = collegeRepository.findByCode(code);

        if (codeCollege.isPresent() && !codeCollege.get().getId().equals(id)) {
            throw new DuplicateResourceException("College code already exists.");
        }

        Optional<College> domainCollege =
                collegeRepository.findByEmailDomainIgnoreCase(emailDomain);

        if (domainCollege.isPresent() && !domainCollege.get().getId().equals(id)) {
            throw new DuplicateResourceException("College email domain already exists.");
        }

        existingCollege.setName(updatedCollege.getName().trim());
        existingCollege.setCode(code);
        existingCollege.setEmailDomain(emailDomain);

        return collegeRepository.save(existingCollege);
    }

    // Deactivate a college
    @Override
    public void deactivateCollege(Long id) {

        validateId(id);

        College college = collegeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "College not found with ID: " + id
                ));

        college.setActive(false);

        collegeRepository.save(college);
    }

    // Validate ID
    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid college ID.");
        }
    }

    // Validate college details
    private void validateCollegeDetails(College college) {

        if (college == null) {
            throw new IllegalArgumentException("College details cannot be null.");
        }

        if (college.getName() == null || college.getName().isBlank()) {
            throw new IllegalArgumentException("College name is required.");
        }

        if (college.getCode() == null || college.getCode().isBlank()) {
            throw new IllegalArgumentException("College code is required.");
        }

        if (college.getEmailDomain() == null || college.getEmailDomain().isBlank()) {
            throw new IllegalArgumentException("College email domain is required.");
        }

        String domain = college.getEmailDomain().trim();

        if (domain.contains("@") || !domain.matches(DOMAIN_REGEX)) {
            throw new IllegalArgumentException("Please enter a valid email domain, without @.");
        }
    }
}
