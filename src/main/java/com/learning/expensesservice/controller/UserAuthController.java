package com.learning.expensesservice.controller;

import com.learning.expensesservice.dto.request.AuthRequest;
import com.learning.expensesservice.dto.request.LoginRequest;
import com.learning.expensesservice.service.UserAuthEntityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "User Authentication", description = "Endpoints for user authentication")
public class UserAuthController {

    private final UserAuthEntityService userAuthEntityService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Registers a new user with the provided authentication details.")
    public ResponseEntity<String> registerUser(@RequestBody AuthRequest authRequest) {
        authRequest.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        userAuthEntityService.register(authRequest);
        return ResponseEntity.ok("User registered successfully");
    }
}
