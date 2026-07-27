package com.tracker.job.service.impl;

import com.tracker.job.exception.ResourceNotFoundException;
import com.tracker.job.model.JobApplication;
import com.tracker.job.model.User;
import com.tracker.job.repository.JobApplicationRepository;
import com.tracker.job.repository.UserRepository;
import com.tracker.job.service.EmailReminderService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * EmailReminderServiceImpl: Automated scheduled background email reminder job and manual email test service.
 */
@Service
public class EmailReminderServiceImpl implements EmailReminderService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JavaMailSender mailSender;

    public EmailReminderServiceImpl(JobApplicationRepository jobApplicationRepository, UserRepository userRepository, JavaMailSender mailSender) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.userRepository = userRepository;
        this.mailSender = mailSender;
    }

    @Override
    @Scheduled(cron = "0 0 9 * * ?")
    public void checkAndSendDeadlineReminders() {
        System.out.println("⏰ Checking upcoming job application deadlines for email reminders...");

        LocalDate today = LocalDate.now();
        LocalDate twoDaysLater = today.plusDays(2);

        List<JobApplication> upcoming = jobApplicationRepository.findAllUpcomingDeadlines(today, twoDaysLater);

        for (JobApplication app : upcoming) {
            try {
                sendDeadlineEmail(app.getUser().getEmail(), app);
                System.out.println("📧 Reminder email sent to " + app.getUser().getEmail() + " for " + app.getCompany());
            } catch (Exception ex) {
                System.err.println("Failed to send email to " + app.getUser().getEmail() + ": " + ex.getMessage());
            }
        }
    }

    @Override
    public void sendTestEmail(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(user.getEmail());
            helper.setSubject("🎯 Test Email - Job Application Tracker");
            helper.setText("<h3>Hello " + user.getFullName() + "! 👋</h3>" +
                           "<p>Your email notification system is working perfectly in <b>Job & Internship Application Tracker</b>.</p>" +
                           "<p>Happy Job Hunting! 🚀</p>", true);

            mailSender.send(message);
            System.out.println("✅ Test email sent to: " + user.getEmail());
        } catch (Exception ex) {
            System.err.println("Could not send email (Check application.properties mail settings): " + ex.getMessage());
            throw new RuntimeException("Could not send email to " + user.getEmail() + ". Please configure SMTP settings in application.properties! Reason: " + ex.getMessage());
        }
    }

    private void sendDeadlineEmail(String recipientEmail, JobApplication app) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(recipientEmail);
        helper.setSubject("⏰ Reminder: Application Deadline Approaching for " + app.getCompany());

        String content = "<h3>Hi " + app.getUser().getFullName() + ",</h3>" +
                "<p>Your job application for <b>" + app.getJobTitle() + "</b> at <b>" + app.getCompany() + "</b> has an upcoming deadline on <b>" + app.getDeadline() + "</b>.</p>" +
                "<p>Current Status: <b>" + app.getStatus() + "</b></p>" +
                "<br/><p>Best of luck!<br/><i>Job Tracker System</i></p>";

        helper.setText(content, true);
        mailSender.send(message);
    }
}
