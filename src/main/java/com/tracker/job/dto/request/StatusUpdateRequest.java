package com.tracker.job.dto.request;

import com.tracker.job.model.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * StatusUpdateRequest: Job application ka quick status change payload.
 */
public class StatusUpdateRequest {

    @NotNull(message = "New Status mandatory hai")
    private ApplicationStatus status;

    private LocalDateTime interviewDate;

    private String notes;

    public StatusUpdateRequest() {
    }

    public StatusUpdateRequest(ApplicationStatus status, LocalDateTime interviewDate, String notes) {
        this.status = status;
        this.interviewDate = interviewDate;
        this.notes = notes;
    }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public LocalDateTime getInterviewDate() { return interviewDate; }
    public void setInterviewDate(LocalDateTime interviewDate) { this.interviewDate = interviewDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
