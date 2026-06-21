package com.project.expensetracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.expensetracker.entity.User;
import com.project.expensetracker.repository.UserRepository;
import com.project.expensetracker.security.JwtUtil;
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    public User registerUser(User user) {

        if(userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        return userRepository.save(user);
    }

    // Login
    public String loginUser(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                new RuntimeException("User not found"));

        if(user.getPassword().equals(password)) {
            return jwtUtil.generateToken(username);
        }

        throw new RuntimeException("Invalid Password");
    }
}