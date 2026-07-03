package com.tracker.job.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * RegisterRequest: Naya user registration validation payload.
 */
public class RegisterRequest {

    @NotBlank(message = "Username mandatory hai")
    @Size(min = 3, max = 50, message = "Username 3 se 50 characters ke beech hona chahiye")
    private String username;

    @NotBlank(message = "Email address mandatory hai")
    @Email(message = "Valid email ID provide karein (e.g. student@gmail.com)")
    private String email;

    @NotBlank(message = "Password mandatory hai")
    @Size(min = 6, message = "Password kam se kam 6 characters ka hona chahiye")
    private String password;

    @NotBlank(message = "Full Name mandatory hai")
    private String fullName;

    public RegisterRequest() {
    }

    public RegisterRequest(String username, String email, String password, String fullName) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
