package com.tracker.job.dto.request;

import com.tracker.job.model.ApplicationStatus;
import com.tracker.job.model.JobType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JobApplicationRequest: Job application create/update karne ke liye incoming payload.
 */
public class JobApplicationRequest {

    @NotBlank(message = "Company ka naam mandatory hai")
    private String company;

    @NotBlank(message = "Job Title / Role mandatory hai")
    private String jobTitle;

    private JobType jobType;

    private String location;

    private String salary;

    @NotNull(message = "Application date mandatory hai")
    private LocalDate appliedDate;

    private LocalDate deadline;

    private LocalDateTime interviewDate;

    @NotNull(message = "Application Status mandatory hai")
    private ApplicationStatus status;

    private String notes;

    private String jobUrl;

    public JobApplicationRequest() {
    }

    public JobApplicationRequest(String company, String jobTitle, JobType jobType, String location, String salary, LocalDate appliedDate, LocalDate deadline, LocalDateTime interviewDate, ApplicationStatus status, String notes, String jobUrl) {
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
        this.jobUrl = jobUrl;
    }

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

    public String getJobUrl() { return jobUrl; }
    public void setJobUrl(String jobUrl) { this.jobUrl = jobUrl; }
}
