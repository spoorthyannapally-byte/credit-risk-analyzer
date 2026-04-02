package com.creditrisk.controller;

import com.creditrisk.entity.User;
import com.creditrisk.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // ✅ REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User request) {

        Optional<User> user = userRepository.findByAccountNumber(request.getAccountNumber());

        if (user.isEmpty()) {
            user = userRepository.findByEmployeeId(request.getEmployeeId());
        }

        return user.orElseThrow(() -> new RuntimeException("User not found"));
    }
}