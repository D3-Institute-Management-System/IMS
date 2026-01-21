package com.institute.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.institute.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}

