package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    // Register a new user
    public User registerUser(User user) {
        return repository.save(user);
    }

    // Login with email and password
    public User loginUser(String email, String password) {
        return repository.findByEmailAndPassword(email, password);
    }

    // Find user by email
    public User findByEmail(String email) {
        return repository.findByEmail(email);
    }
}