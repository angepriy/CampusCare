package com.campuscare.repository;

import com.campuscare.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Used by login (Phase 4)
    Optional<User> findByEmailIgnoreCase(String email);

    // Used by registration to block duplicate accounts
    boolean existsByEmailIgnoreCase(String email);
}
