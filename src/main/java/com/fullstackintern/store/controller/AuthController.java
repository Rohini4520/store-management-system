package com.fullstackintern.store.controller;

import com.fullstackintern.store.dto.LoginRequest;
import com.fullstackintern.store.dto.SignupRequest;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.repository.UserRepository;
import com.fullstackintern.store.security.JwtUtil;
import com.fullstackintern.store.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;
import java.util.Map;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authManager;
    private final AuthService authService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    // Signup endpoint
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        User u = authService.signup(req);
        return ResponseEntity.ok(Map.of(
                "message", "User created successfully",
                "email", u.getEmail()
        ));
    }

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        // Authenticate user credentials
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
        );

        // Fetch user details from DB
        User u = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate JWT token
        String token = jwtUtil.generateToken(u.getEmail(), Map.of("role", u.getRole().name()));

        // Return token and user info
        return ResponseEntity.ok(Map.of(
                "token", token,
                "role", u.getRole().name(),
                "email", u.getEmail()
        ));
    }
}