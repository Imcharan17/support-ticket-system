package com.example.support_ticket_system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.support_ticket_system.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);

    // find all users with given role (e.g., "Admin")
    List<User> findByRole(String role);
}
