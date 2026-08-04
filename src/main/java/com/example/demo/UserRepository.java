package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

    // Find user by email
    User findByEmail(String email);

    // Find user by email and password (for login)
    User findByEmailAndPassword(String email, String password);
}