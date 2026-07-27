package com.tracker.job.service;

import com.tracker.job.dto.request.JobApplicationRequest;
import com.tracker.job.dto.request.StatusUpdateRequest;
import com.tracker.job.dto.response.JobApplicationResponse;
import com.tracker.job.dto.response.PagedResponse;
import com.tracker.job.model.ApplicationStatus;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

/**
 * JobApplicationService: Job Application CRUD, Status transitions, searching, pagination, aur resume attachment service interface.
 */
public interface JobApplicationService {

    // Nayi job application add karne ke liye
    JobApplicationResponse createApplication(JobApplicationRequest request, String username);

    // Single job application fetch karne ke liye (Ownership verified)
    JobApplicationResponse getApplicationById(Long id, String username);

    // Job applications search, filter, sort aur paginated return karne ke liye
    PagedResponse<JobApplicationResponse> getApplications(
            String username, ApplicationStatus status, String search,
            int page, int size, String sortBy, String sortDir);

    // Existing job application update karne ke liye
    JobApplicationResponse updateApplication(Long id, JobApplicationRequest request, String username);

    // Quick status transition update karne ke liye (e.g. APPLIED -> OA -> INTERVIEW)
    JobApplicationResponse updateStatus(Long id, StatusUpdateRequest request, String username);

    // Job application delete karne ke liye
    void deleteApplication(Long id, String username);

    // Application me Resume file upload & attach karne ke liye
    JobApplicationResponse uploadResume(Long id, MultipartFile file, String username);

    // Attached resume download/view karne ke liye
    Resource downloadResume(Long id, String username);

    // Resume attachment remove karne ke liye
    JobApplicationResponse deleteResume(Long id, String username);
}
