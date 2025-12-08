package com.example.support_ticket_system.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.support_ticket_system.config.JwtUtil;
import com.example.support_ticket_system.models.User;
import com.example.support_ticket_system.repository.UserRepository;
import com.example.support_ticket_system.service.EmailService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin // allows frontend access if needed
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailService emailService;

    private Map<String, String> otpStorage = new HashMap<>();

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
            return ResponseEntity.internalServerError()
                    .body("Registration failed: " + e.getMessage());
        }
    }

    // ✅ Login user and return JWT token + role
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        try {
            User existing = userRepository.findByEmail(user.getEmail()).orElse(null);

            if (existing != null && existing.getPassword().equals(user.getPassword())) {
                String token = jwtUtil.generateToken(existing.getEmail());

                Map<String, Object> response = new HashMap<>();
                response.put("token", token);
                response.put("role", existing.getRole());
                response.put("email", existing.getEmail());

                return ResponseEntity.ok(response);
            }

            return ResponseEntity.status(401).body("Invalid credentials!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Login failed: " + e.getMessage());
        }
    }

    // ✅ Send OTP during registration
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestParam("email") String email) {
        try {
            String otp = emailService.sendOtpEmail(email);
            otpStorage.put(email, otp);
            return ResponseEntity.ok("OTP sent successfully to " + email);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Error sending OTP: " + e.getMessage());
        }
    }

    // ✅ Verify OTP entered by user
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestParam("email") String email,
                                       @RequestParam("otp") String otp) {
        String storedOtp = otpStorage.get(email);
        if (storedOtp != null && storedOtp.equals(otp)) {
            otpStorage.remove(email);
            return ResponseEntity.ok("OTP verified successfully!");
        }
        return ResponseEntity.badRequest().body("Invalid or expired OTP!");
    }
    // ✅ Forgot Password - Send OTP to reset password
@PostMapping("/forgot-password")
public ResponseEntity<?> forgotPassword(@RequestParam("email") String email) {
    try {
        // Check if user exists
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().body("❌ No account found with that email!");
        }

        // Generate a new OTP
        String otp = emailService.sendOtpEmail(email);
        otpStorage.put(email + "_reset", otp); // store OTP for reset

        return ResponseEntity.ok("✅ Password reset OTP sent successfully to " + email);
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError()
                .body("❌ Error sending reset OTP: " + e.getMessage());
    }
}

// ✅ Reset Password - Verify OTP and update new password
@PostMapping("/reset-password")
public ResponseEntity<?> resetPassword(@RequestParam("email") String email,
                                       @RequestParam("otp") String otp,
                                       @RequestParam("newPassword") String newPassword) {
    try {
        // Check if OTP exists and matches
        String storedOtp = otpStorage.get(email + "_reset");
        if (storedOtp == null) {
            return ResponseEntity.badRequest().body("❌ No OTP found or it has expired!");
        }

        if (!storedOtp.equals(otp)) {
            return ResponseEntity.badRequest().body("❌ Invalid OTP!");
        }

        // OTP verified -> update password
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().body("❌ User not found!");
        }

        user.setPassword(newPassword);
        userRepository.save(user);

        // Clear OTP after successful reset
        otpStorage.remove(email + "_reset");

        return ResponseEntity.ok("✅ Password has been reset successfully for " + email);
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError()
                .body("❌ Error resetting password: " + e.getMessage());
    }
}


   }
