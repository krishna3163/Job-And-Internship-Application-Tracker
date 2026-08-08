package com.tracker.job.config;

import com.tracker.job.model.*;
import com.tracker.job.repository.JobApplicationRepository;
import com.tracker.job.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DataInitializer: Startup par demo student user aur initial job applications seed karta hai.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed-data.enabled:true}")
    private boolean seedDataEnabled;

    public DataInitializer(UserRepository userRepository, JobApplicationRepository jobApplicationRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jobApplicationRepository = jobApplicationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!seedDataEnabled) {
            return;
        }

        if (!userRepository.existsByUsername("demo_student")) {
            User demoUser = User.builder()
                    .username("demo_student")
                    .email("user@example.com")
                    .password(passwordEncoder.encode("password123"))
                    .fullName("Rahul Sharma")
                    .role(Role.ROLE_USER)
                    .build();

            demoUser = userRepository.save(demoUser);
            System.out.println("✅ Seed Demo User Created: Username 'demo_student' / Email 'user@example.com' / Password 'password123'");

            createSampleApplications(demoUser);
        }
    }

    private void createSampleApplications(User user) {
        JobApplication app1 = JobApplication.builder()
                .user(user)
                .company("Google")
                .jobTitle("Software Engineering Intern")
                .jobType(JobType.INTERNSHIP)
                .location("Bangalore, India")
                .salary("1,00,000 / month")
                .appliedDate(LocalDate.now().minusDays(15))
                .deadline(LocalDate.now().plusDays(5))
                .status(ApplicationStatus.OA)
                .notes("OA link received on Gmail. Solve 2 Leetcode medium questions before deadline.")
                .jobUrl("https://careers.google.com/jobs/results/123456")
                .build();

        JobApplication app2 = JobApplication.builder()
                .user(user)
                .company("Microsoft")
                .jobTitle("Full Stack Developer")
                .jobType(JobType.FULL_TIME)
                .location("Hyderabad, India")
                .salary("18 LPA")
                .appliedDate(LocalDate.now().minusDays(20))
                .interviewDate(LocalDateTime.now().plusDays(2))
                .status(ApplicationStatus.INTERVIEW)
                .notes("Technical Round 1 scheduled. Revise System Design & Spring Boot concepts.")
                .jobUrl("https://careers.microsoft.com/us/en/job/78910")
                .build();

        JobApplication app3 = JobApplication.builder()
                .user(user)
                .company("Amazon")
                .jobTitle("SDE-1")
                .jobType(JobType.FULL_TIME)
                .location("Remote")
                .salary("22 LPA")
                .appliedDate(LocalDate.now().minusDays(30))
                .status(ApplicationStatus.SELECTED)
                .notes("Offer Letter received! 🎉 Joining date: 1st July.")
                .build();

        JobApplication app4 = JobApplication.builder()
                .user(user)
                .company("Flipkart")
                .jobTitle("Backend Engineer Intern")
                .jobType(JobType.INTERNSHIP)
                .location("Bangalore")
                .salary("65,000 / month")
                .appliedDate(LocalDate.now().minusDays(10))
                .status(ApplicationStatus.APPLIED)
                .notes("Applied through campus portal referral.")
                .build();

        JobApplication app5 = JobApplication.builder()
                .user(user)
                .company("Adobe")
                .jobTitle("Product Intern")
                .jobType(JobType.INTERNSHIP)
                .location("Noida")
                .salary("50,000 / month")
                .appliedDate(LocalDate.now().minusDays(40))
                .status(ApplicationStatus.REJECTED)
                .notes("Resume not shortlisted this time.")
                .build();

        jobApplicationRepository.save(app1);
        jobApplicationRepository.save(app2);
        jobApplicationRepository.save(app3);
        jobApplicationRepository.save(app4);
        jobApplicationRepository.save(app5);

        System.out.println("✅ Seed Sample Job Applications created for Demo User!");
    }
}
