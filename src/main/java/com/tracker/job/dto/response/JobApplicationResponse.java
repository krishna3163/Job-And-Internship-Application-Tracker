package com.tracker.job.dto.response;

import com.tracker.job.model.ApplicationStatus;
import com.tracker.job.model.JobType;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JobApplicationResponse: REST API response me job application detailed response.
 */
public class JobApplicationResponse {

    private Long id;
    private String company;
    private String jobTitle;
    private JobType jobType;
    private String location;
    private String salary;
    private LocalDate appliedDate;
    private LocalDate deadline;
    private LocalDateTime interviewDate;
    private ApplicationStatus status;
    private String notes;
    private String resumeFileName;
    private boolean hasResumeAttached;
    private String jobUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public JobApplicationResponse() {
    }

    public JobApplicationResponse(Long id, String company, String jobTitle, JobType jobType, String location, String salary, LocalDate appliedDate, LocalDate deadline, LocalDateTime interviewDate, ApplicationStatus status, String notes, String resumeFileName, boolean hasResumeAttached, String jobUrl, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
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
        this.hasResumeAttached = hasResumeAttached;
        this.jobUrl = jobUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static JobApplicationResponseBuilder builder() {
        return new JobApplicationResponseBuilder();
    }

    public static class JobApplicationResponseBuilder {
        private Long id;
        private String company;
        private String jobTitle;
        private JobType jobType;
        private String location;
        private String salary;
        private LocalDate appliedDate;
        private LocalDate deadline;
        private LocalDateTime interviewDate;
        private ApplicationStatus status;
        private String notes;
        private String resumeFileName;
        private boolean hasResumeAttached;
        private String jobUrl;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public JobApplicationResponseBuilder id(Long id) { this.id = id; return this; }
        public JobApplicationResponseBuilder company(String company) { this.company = company; return this; }
        public JobApplicationResponseBuilder jobTitle(String jobTitle) { this.jobTitle = jobTitle; return this; }
        public JobApplicationResponseBuilder jobType(JobType jobType) { this.jobType = jobType; return this; }
        public JobApplicationResponseBuilder location(String location) { this.location = location; return this; }
        public JobApplicationResponseBuilder salary(String salary) { this.salary = salary; return this; }
        public JobApplicationResponseBuilder appliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; return this; }
        public JobApplicationResponseBuilder deadline(LocalDate deadline) { this.deadline = deadline; return this; }
        public JobApplicationResponseBuilder interviewDate(LocalDateTime interviewDate) { this.interviewDate = interviewDate; return this; }
        public JobApplicationResponseBuilder status(ApplicationStatus status) { this.status = status; return this; }
        public JobApplicationResponseBuilder notes(String notes) { this.notes = notes; return this; }
        public JobApplicationResponseBuilder resumeFileName(String resumeFileName) { this.resumeFileName = resumeFileName; return this; }
        public JobApplicationResponseBuilder hasResumeAttached(boolean hasResumeAttached) { this.hasResumeAttached = hasResumeAttached; return this; }
        public JobApplicationResponseBuilder jobUrl(String jobUrl) { this.jobUrl = jobUrl; return this; }
        public JobApplicationResponseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public JobApplicationResponseBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public JobApplicationResponse build() {
            return new JobApplicationResponse(id, company, jobTitle, jobType, location, salary, appliedDate, deadline, interviewDate, status, notes, resumeFileName, hasResumeAttached, jobUrl, createdAt, updatedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public boolean isHasResumeAttached() { return hasResumeAttached; }
    public void setHasResumeAttached(boolean hasResumeAttached) { this.hasResumeAttached = hasResumeAttached; }

    public String getJobUrl() { return jobUrl; }
    public void setJobUrl(String jobUrl) { this.jobUrl = jobUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
