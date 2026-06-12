package com.tracker.job.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JobApplication Entity: Job aur Internship applications ka table representation.
 */
@Entity
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String company;

    @Column(nullable = false, length = 100)
    private String jobTitle;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JobType jobType;

    @Column(length = 100)
    private String location;

    @Column(length = 50)
    private String salary;

    @Column(nullable = false)
    private LocalDate appliedDate;

    private LocalDate deadline;

    private LocalDateTime interviewDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private String resumeFileName;
    private String resumeFilePath;
    private String resumeContentType;

    @Column(length = 500)
    private String jobUrl;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public JobApplication() {
    }

    public JobApplication(Long id, User user, String company, String jobTitle, JobType jobType, String location, String salary, LocalDate appliedDate, LocalDate deadline, LocalDateTime interviewDate, ApplicationStatus status, String notes, String resumeFileName, String resumeFilePath, String resumeContentType, String jobUrl, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.user = user;
        this.company = company;
        this.jobTitle = jobTitle;
        this.jobType = jobType;
        this.location = location;
        this.salary = salary;
        this.appliedDate = appliedDate;
        this.deadline = deadline;
        this.interviewDate = interviewDate;
        this.status = status;
        this.notes = notes;
        this.resumeFileName = resumeFileName;
        this.resumeFilePath = resumeFilePath;
        this.resumeContentType = resumeContentType;
        this.jobUrl = jobUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static JobApplicationBuilder builder() {
        return new JobApplicationBuilder();
    }

    public static class JobApplicationBuilder {
        private Long id;
        private User user;
        private String company;
        private String jobTitle;
        private JobType jobType = JobType.FULL_TIME;
        private String location;
        private String salary;
        private LocalDate appliedDate;
        private LocalDate deadline;
        private LocalDateTime interviewDate;
        private ApplicationStatus status = ApplicationStatus.APPLIED;
        private String notes;
        private String resumeFileName;
        private String resumeFilePath;
        private String resumeContentType;
        private String jobUrl;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public JobApplicationBuilder id(Long id) { this.id = id; return this; }
        public JobApplicationBuilder user(User user) { this.user = user; return this; }
        public JobApplicationBuilder company(String company) { this.company = company; return this; }
        public JobApplicationBuilder jobTitle(String jobTitle) { this.jobTitle = jobTitle; return this; }
        public JobApplicationBuilder jobType(JobType jobType) { this.jobType = jobType; return this; }
        public JobApplicationBuilder location(String location) { this.location = location; return this; }
        public JobApplicationBuilder salary(String salary) { this.salary = salary; return this; }
        public JobApplicationBuilder appliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; return this; }
        public JobApplicationBuilder deadline(LocalDate deadline) { this.deadline = deadline; return this; }
        public JobApplicationBuilder interviewDate(LocalDateTime interviewDate) { this.interviewDate = interviewDate; return this; }
        public JobApplicationBuilder status(ApplicationStatus status) { this.status = status; return this; }
        public JobApplicationBuilder notes(String notes) { this.notes = notes; return this; }
        public JobApplicationBuilder resumeFileName(String resumeFileName) { this.resumeFileName = resumeFileName; return this; }
        public JobApplicationBuilder resumeFilePath(String resumeFilePath) { this.resumeFilePath = resumeFilePath; return this; }
        public JobApplicationBuilder resumeContentType(String resumeContentType) { this.resumeContentType = resumeContentType; return this; }
        public JobApplicationBuilder jobUrl(String jobUrl) { this.jobUrl = jobUrl; return this; }
        public JobApplicationBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public JobApplicationBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public JobApplication build() {
            return new JobApplication(id, user, company, jobTitle, jobType, location, salary, appliedDate, deadline, interviewDate, status, notes, resumeFileName, resumeFilePath, resumeContentType, jobUrl, createdAt, updatedAt);
        }
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = ApplicationStatus.APPLIED;
        }
        if (this.jobType == null) {
            this.jobType = JobType.FULL_TIME;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public JobType getJobType() { return jobType; }
    public void setJobType(JobType jobType) { this.jobType = jobType; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public LocalDate getAppliedDate() { return appliedDate; }
    public void setAppliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    public LocalDateTime getInterviewDate() { return interviewDate; }
    public void setInterviewDate(LocalDateTime interviewDate) { this.interviewDate = interviewDate; }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getResumeFileName() { return resumeFileName; }
    public void setResumeFileName(String resumeFileName) { this.resumeFileName = resumeFileName; }

    public String getResumeFilePath() { return resumeFilePath; }
    public void setResumeFilePath(String resumeFilePath) { this.resumeFilePath = resumeFilePath; }

    public String getResumeContentType() { return resumeContentType; }
    public void setResumeContentType(String resumeContentType) { this.resumeContentType = resumeContentType; }

    public String getJobUrl() { return jobUrl; }
    public void setJobUrl(String jobUrl) { this.jobUrl = jobUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
