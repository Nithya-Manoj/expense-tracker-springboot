package com.project.expensetracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.expensetracker.entity.User;
import com.project.expensetracker.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {

        return userService.registerUser(user);

    }
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

    return userService.loginUser(
            user.getUsername(),
            user.getPassword());
    }
}
