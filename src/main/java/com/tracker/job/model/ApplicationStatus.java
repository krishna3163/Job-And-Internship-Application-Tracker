package com.tracker.job.model;

/**
 * ApplicationStatus Enum: Job application ke current stage/status ko track karta hai.
 * Lifecycle: APPLIED -> OA (Online Assessment) -> INTERVIEW -> SELECTED / REJECTED
 */
public enum ApplicationStatus {
    APPLIED,    // Job apply kar diya hai
    OA,         // Online Assessment / Coding Test link mil gaya hai
    INTERVIEW,  // Interview round scheduled ho gaya hai
    SELECTED,   // Job/Internship me Select ho gaye hain! 🎉
    REJECTED    // Reject ho gaye (Keep trying! 💪)
}
