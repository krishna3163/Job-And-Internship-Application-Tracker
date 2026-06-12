package com.tracker.job.model;

/**
 * Role Enum: User ke role ko differentiate karne ke liye (User or Admin).
 * Beginner note: Spring Security me Roles standard prefix 'ROLE_' se shuru hote hain.
 */
public enum Role {
    ROLE_USER,  // Standard Student / Job Seeker User
    ROLE_ADMIN  // System Administrator
}
