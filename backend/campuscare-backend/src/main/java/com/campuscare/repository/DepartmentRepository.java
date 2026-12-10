package com.campuscare.repository;

import com.campuscare.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    // All departments of one college, sorted by name
    List<Department> findByCollegeIdOrderByNameAsc(Long collegeId);

    // Find a department ONLY if it belongs to the given college (data isolation)
    Optional<Department> findByIdAndCollegeId(Long id, Long collegeId);

    // Duplicate check while creating
    boolean existsByCollegeIdAndNameIgnoreCase(Long collegeId, String name);

    // Duplicate check while updating (ignore the department being updated)
    boolean existsByCollegeIdAndNameIgnoreCaseAndIdNot(Long collegeId, String name, Long id);
}
