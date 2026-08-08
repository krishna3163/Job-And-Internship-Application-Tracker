package com.tracker.job;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * JobTrackerApplication: Main Entry Point of Spring Boot Backend Project.
 * Beginner note: @EnableScheduling se automated background tasks (jaise daily email deadline reminders) enable hote hain.
 */
@SpringBootApplication
@EnableScheduling
public class JobTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobTrackerApplication.class, args);
        System.out.println("\n=========================================================");
        System.out.println("🚀 JOB & INTERNSHIP APPLICATION TRACKER STARTED SUCCESSFULLY!");
        System.out.println("🌐 Swagger UI Documentation: http://localhost:8080/swagger-ui.html");
        System.out.println("🗄️ H2 Database Console (Dev): http://localhost:8080/h2-console");
        System.out.println("=========================================================\n");
    }
}
