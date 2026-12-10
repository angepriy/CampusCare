package com.campuscare.repository;


import com.campuscare.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CollegeRepository extends JpaRepository<College, Long> {


    // Find college using unique college code
    Optional<College> findByCode(String code);

    // Find college using official email domain
    Optional<College> findByEmailDomainIgnoreCase(String emailDomain);

    // Check whether college code already exists
    boolean existsByCode(String code);

    // Check whether email domain already exists
    boolean existsByEmailDomainIgnoreCase(String emailDomain);

}
