package com.tracker.job.controller;

import com.tracker.job.dto.response.ApiResponse;
import com.tracker.job.service.EmailReminderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ReminderController: Email Reminders and Deadline Notification Test APIs.
 */
@RestController
@RequestMapping("/api/v1/reminders")
@Tag(name = "4. Email Reminders", description = "Email notification testing and manual trigger APIs")
public class ReminderController {

    private final EmailReminderService emailReminderService;

    public ReminderController(EmailReminderService emailReminderService) {
        this.emailReminderService = emailReminderService;
    }

    @PostMapping("/test-email")
    @Operation(summary = "Send Test Email", description = "Current logged-in user ke email ID par test mail send karein")
    public ResponseEntity<ApiResponse<String>> sendTestEmail(Authentication authentication) {
        emailReminderService.sendTestEmail(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Test email triggered successfully!", "Email sent to registered user address!"));
    }

    @PostMapping("/trigger-deadlines-job")
    @Operation(summary = "Manually Trigger Deadline Reminders", description = "Upcoming 48 hours me application deadlines ke email notifications immediately trigger karein")
    public ResponseEntity<ApiResponse<String>> triggerDeadlinesJob() {
        emailReminderService.checkAndSendDeadlineReminders();
        return ResponseEntity.ok(ApiResponse.success("Deadline reminders check completed!", "Process executed successfully!"));
    }
}
