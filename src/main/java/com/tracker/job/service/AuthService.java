package com.tracker.job.service;

import com.tracker.job.dto.request.LoginRequest;
import com.tracker.job.dto.request.RegisterRequest;
import com.tracker.job.dto.response.AuthResponse;
import com.tracker.job.dto.response.UserDto;

/**
 * AuthService: User registration, login authentication, and profile retrieval service interface.
 */
public interface AuthService {

    // Naye user ko register karke AuthResponse (JWT + Details) return karta hai
    AuthResponse register(RegisterRequest registerRequest);

    // Existing user ko authenticate karke JWT token generate karta hai
    AuthResponse login(LoginRequest loginRequest);

    // Currently logged-in user ki profile DTO details fetch karta hai
    UserDto getCurrentUserProfile(String username);
}
