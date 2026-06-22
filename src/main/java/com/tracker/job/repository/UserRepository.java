package com.tracker.job.repository;

import com.tracker.job.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * UserRepository interface: Spring Data JPA user table se read/write operations easily handle karta hai.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Username se user find karne ke liye (Login aur Security verification)
    Optional<User> findByUsername(String username);

    // Email ID se user find karne ke liye
    Optional<User> findByEmail(String email);

    // Check karta hai username pehle se registered hai ya nahi
    Boolean existsByUsername(String username);

    // Check karta hai email pehle se registered hai ya nahi
    Boolean existsByEmail(String email);
}
