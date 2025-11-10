package com.example.support_ticket_system.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.support_ticket_system.config.JwtUtil;
import com.example.support_ticket_system.models.User;
import com.example.support_ticket_system.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Register new user
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            if (userRepository.existsByEmail(user.getEmail())) {
                return ResponseEntity.badRequest().body("Email already exists!");
            }

            if (user.getRole() == null || user.getRole().isEmpty()) {
                user.setRole("USER");
            }

            userRepository.save(user);
            return ResponseEntity.ok("User registered successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Registration failed: " + e.getMessage());
        }
    }

    // ✅ Login user and return JWT token + role
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        try {
            User existing = userRepository.findByEmail(user.getEmail()).orElse(null);

            if (existing != null && existing.getPassword().equals(user.getPassword())) {
                String token = jwtUtil.generateToken(existing.getEmail());

                // ✅ Use Map to return proper JSON response
                Map<String, Object> response = new HashMap<>();
                response.put("token", token);
                response.put("role", existing.getRole());
                response.put("email", existing.getEmail());

                return ResponseEntity.ok(response);
            }

            return ResponseEntity.status(401).body("Invalid credentials!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Login failed: " + e.getMessage());
        }
    }
}
