package com.tracker.job.controller;

import com.tracker.job.dto.request.JobApplicationRequest;
import com.tracker.job.dto.request.StatusUpdateRequest;
import com.tracker.job.dto.response.ApiResponse;
import com.tracker.job.dto.response.JobApplicationResponse;
import com.tracker.job.dto.response.PagedResponse;
import com.tracker.job.model.ApplicationStatus;
import com.tracker.job.service.JobApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * JobApplicationController: Job & Internship Applications REST endpoints.
 */
@RestController
@RequestMapping("/api/v1/applications")
@Tag(name = "2. Job Applications Management", description = "CRUD, Filter/Search, Pagination, Status Updates, and Resume attachment APIs")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    public JobApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    @PostMapping
    @Operation(summary = "Add New Job Application", description = "Nayi Job ya Internship application system me add karein")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> createApplication(
            @Valid @RequestBody JobApplicationRequest request,
            Authentication authentication) {
        JobApplicationResponse response = jobApplicationService.createApplication(request, authentication.getName());
        return new ResponseEntity<>(ApiResponse.success("Job application created successfully!", response), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get All Applications (With Search, Filter & Pagination)", description = "Filter by status, search query, sorting, aur paginated data fetch karein")
    public ResponseEntity<ApiResponse<PagedResponse<JobApplicationResponse>>> getApplications(
            @Parameter(description = "Filter by Application Status (APPLIED, OA, INTERVIEW, SELECTED, REJECTED)")
            @RequestParam(required = false) ApplicationStatus status,
            @Parameter(description = "Search query for company name, job title, or location")
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "appliedDate") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            Authentication authentication) {

        PagedResponse<JobApplicationResponse> response = jobApplicationService.getApplications(
                authentication.getName(), status, search, page, size, sortBy, sortDir);
        return ResponseEntity.ok(ApiResponse.success("Job applications fetched successfully!", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Application By ID", description = "Single job application details ID dwara fetch karein")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> getApplicationById(
            @PathVariable Long id,
            Authentication authentication) {
        JobApplicationResponse response = jobApplicationService.getApplicationById(id, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Job application details fetched!", response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Existing Application", description = "Job application details update karein")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> updateApplication(
            @PathVariable Long id,
            @Valid @RequestBody JobApplicationRequest request,
            Authentication authentication) {
        JobApplicationResponse response = jobApplicationService.updateApplication(id, request, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Job application updated successfully!", response));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Quick Status Update", description = "Application ka status transition update karein (e.g. APPLIED -> OA -> INTERVIEW)")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request,
            Authentication authentication) {
        JobApplicationResponse response = jobApplicationService.updateStatus(id, request, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Application status updated successfully!", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Job Application", description = "Job application record delete karein")
    public ResponseEntity<ApiResponse<Void>> deleteApplication(
            @PathVariable Long id,
            Authentication authentication) {
        jobApplicationService.deleteApplication(id, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Job application deleted successfully!", null));
    }

    @PostMapping(value = "/{id}/resume", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload & Attach Resume", description = "PDF, DOC, ya DOCX format me resume file application ke saath attach karein")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> uploadResume(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            Authentication authentication) {
        JobApplicationResponse response = jobApplicationService.uploadResume(id, file, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Resume uploaded and attached successfully!", response));
    }

    @GetMapping("/{id}/resume")
    @Operation(summary = "Download Attached Resume", description = "Application ke saath attached resume PDF download karein")
    public ResponseEntity<Resource> downloadResume(
            @PathVariable Long id,
            Authentication authentication) {
        Resource resource = jobApplicationService.downloadResume(id, authentication.getName());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @DeleteMapping("/{id}/resume")
    @Operation(summary = "Delete Attached Resume", description = "Attached resume file remove karein")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> deleteResume(
            @PathVariable Long id,
            Authentication authentication) {
        JobApplicationResponse response = jobApplicationService.deleteResume(id, authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Attached resume deleted successfully!", response));
    }
}
