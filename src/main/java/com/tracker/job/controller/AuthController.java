package com.tracker.job.controller;

import com.tracker.job.dto.request.LoginRequest;
import com.tracker.job.dto.request.RegisterRequest;
import com.tracker.job.dto.response.ApiResponse;
import com.tracker.job.dto.response.AuthResponse;
import com.tracker.job.dto.response.UserDto;
import com.tracker.job.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * AuthController: User registration, login, aur profile APIs.
 */
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "1. Authentication", description = "User registration, login, and user profile management APIs")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register Naya Student/User", description = "Naye student account ke registration ke liye")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest registerRequest) {
        AuthResponse response = authService.register(registerRequest);
        return new ResponseEntity<>(ApiResponse.success("User registered successfully!", response), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "User Login & JWT Token Generation", description = "Username/Email aur password se login karke Bearer JWT Token praapt karein")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        AuthResponse response = authService.login(loginRequest);
        return ResponseEntity.ok(ApiResponse.success("Login successful!", response));
    }

    @GetMapping("/me")
    @Operation(summary = "Get Logged-in User Profile", description = "Current authenticated user ki profile details fetch karein")
    public ResponseEntity<ApiResponse<UserDto>> getCurrentUser(Authentication authentication) {
        UserDto userDto = authService.getCurrentUserProfile(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("User profile fetched successfully!", userDto));
    }
}
