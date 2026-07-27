package com.tracker.job.service;

/**
 * EmailReminderService: Upcoming deadlines aur interview reminders student ko email bhejne wala interface.
 */
public interface EmailReminderService {

    // Scheduled cron job: Automated daily check for upcoming application deadlines
    void checkAndSendDeadlineReminders();

    // Manual test email trigger logged-in user ke email पर test mail verify karne ke liye
    void sendTestEmail(String username);
}
