package com.tracker.job.service.impl;

import com.tracker.job.dto.request.JobApplicationRequest;
import com.tracker.job.dto.request.StatusUpdateRequest;
import com.tracker.job.dto.response.JobApplicationResponse;
import com.tracker.job.dto.response.PagedResponse;
import com.tracker.job.exception.BadRequestException;
import com.tracker.job.exception.ResourceNotFoundException;
import com.tracker.job.exception.UnauthorizedAccessException;
import com.tracker.job.model.ApplicationStatus;
import com.tracker.job.model.JobApplication;
import com.tracker.job.model.User;
import com.tracker.job.repository.JobApplicationRepository;
import com.tracker.job.repository.UserRepository;
import com.tracker.job.service.FileStorageService;
import com.tracker.job.service.JobApplicationService;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

/**
 * JobApplicationServiceImpl: Job Applications business logic implementation.
 */
@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    public JobApplicationServiceImpl(JobApplicationRepository jobApplicationRepository, UserRepository userRepository, FileStorageService fileStorageService) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
    }

    @Override
    @Transactional
    public JobApplicationResponse createApplication(JobApplicationRequest request, String username) {
        User user = getUserByUsername(username);

        JobApplication application = JobApplication.builder()
                .user(user)
                .company(request.getCompany())
                .jobTitle(request.getJobTitle())
                .jobType(request.getJobType())
                .location(request.getLocation())
                .salary(request.getSalary())
                .appliedDate(request.getAppliedDate())
                .deadline(request.getDeadline())
                .interviewDate(request.getInterviewDate())
                .status(request.getStatus() != null ? request.getStatus() : ApplicationStatus.APPLIED)
                .notes(request.getNotes())
                .jobUrl(request.getJobUrl())
                .build();

        JobApplication saved = jobApplicationRepository.save(application);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public JobApplicationResponse getApplicationById(Long id, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);
        return mapToResponse(application);
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<JobApplicationResponse> getApplications(
            String username, ApplicationStatus status, String search,
            int page, int size, String sortBy, String sortDir) {

        User user = getUserByUsername(username);

        Sort.Direction direction = sortDir.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        String searchQuery = StringUtils.hasText(search) ? search.trim() : null;

        Page<JobApplication> applicationPage = jobApplicationRepository.searchApplications(
                user.getId(), status, searchQuery, pageable);

        List<JobApplicationResponse> content = applicationPage.getContent()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return PagedResponse.<JobApplicationResponse>builder()
                .content(content)
                .pageNumber(applicationPage.getNumber())
                .pageSize(applicationPage.getSize())
                .totalElements(applicationPage.getTotalElements())
                .totalPages(applicationPage.getTotalPages())
                .last(applicationPage.isLast())
                .first(applicationPage.isFirst())
                .build();
    }

    @Override
    @Transactional
    public JobApplicationResponse updateApplication(Long id, JobApplicationRequest request, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);

        application.setCompany(request.getCompany());
        application.setJobTitle(request.getJobTitle());
        if (request.getJobType() != null) application.setJobType(request.getJobType());
        application.setLocation(request.getLocation());
        application.setSalary(request.getSalary());
        application.setAppliedDate(request.getAppliedDate());
        application.setDeadline(request.getDeadline());
        application.setInterviewDate(request.getInterviewDate());
        if (request.getStatus() != null) application.setStatus(request.getStatus());
        application.setNotes(request.getNotes());
        application.setJobUrl(request.getJobUrl());

        JobApplication updated = jobApplicationRepository.save(application);
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public JobApplicationResponse updateStatus(Long id, StatusUpdateRequest request, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);

        application.setStatus(request.getStatus());
        if (request.getInterviewDate() != null) {
            application.setInterviewDate(request.getInterviewDate());
        }
        if (StringUtils.hasText(request.getNotes())) {
            String updatedNotes = application.getNotes() != null
                    ? application.getNotes() + "\n[" + request.getStatus() + " Note]: " + request.getNotes()
                    : "[" + request.getStatus() + " Note]: " + request.getNotes();
            application.setNotes(updatedNotes);
        }

        JobApplication updated = jobApplicationRepository.save(application);
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void deleteApplication(Long id, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);

        if (application.getResumeFilePath() != null) {
            fileStorageService.deleteFile(application.getResumeFilePath());
        }

        jobApplicationRepository.delete(application);
    }

    @Override
    @Transactional
    public JobApplicationResponse uploadResume(Long id, MultipartFile file, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);

        if (file.isEmpty()) {
            throw new BadRequestException("Uploaded file is empty!");
        }

        if (application.getResumeFilePath() != null) {
            fileStorageService.deleteFile(application.getResumeFilePath());
        }

        String storedFilePath = fileStorageService.storeFile(file, user.getId(), application.getId());

        application.setResumeFileName(file.getOriginalFilename());
        application.setResumeFilePath(storedFilePath);
        application.setResumeContentType(file.getContentType());

        JobApplication updated = jobApplicationRepository.save(application);
        return mapToResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public Resource downloadResume(Long id, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);

        if (application.getResumeFilePath() == null) {
            throw new ResourceNotFoundException("No resume attached to job application ID: " + id);
        }

        return fileStorageService.loadFileAsResource(application.getResumeFilePath());
    }

    @Override
    @Transactional
    public JobApplicationResponse deleteResume(Long id, String username) {
        User user = getUserByUsername(username);
        JobApplication application = getApplicationAndVerifyUser(id, user);

        if (application.getResumeFilePath() != null) {
            fileStorageService.deleteFile(application.getResumeFilePath());
            application.setResumeFileName(null);
            application.setResumeFilePath(null);
            application.setResumeContentType(null);
            application = jobApplicationRepository.save(application);
        }

        return mapToResponse(application);
    }

    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }

    private JobApplication getApplicationAndVerifyUser(Long applicationId, User user) {
        JobApplication application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("JobApplication", "id", applicationId));

        if (!application.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedAccessException("Aap is job application ko access ya modify nahi kar sakte!");
        }

        return application;
    }

    private JobApplicationResponse mapToResponse(JobApplication application) {
        return JobApplicationResponse.builder()
                .id(application.getId())
                .company(application.getCompany())
                .jobTitle(application.getJobTitle())
                .jobType(application.getJobType())
                .location(application.getLocation())
                .salary(application.getSalary())
                .appliedDate(application.getAppliedDate())
                .deadline(application.getDeadline())
                .interviewDate(application.getInterviewDate())
                .status(application.getStatus())
                .notes(application.getNotes())
                .resumeFileName(application.getResumeFileName())
                .hasResumeAttached(application.getResumeFilePath() != null)
                .jobUrl(application.getJobUrl())
                .createdAt(application.getCreatedAt())
                .updatedAt(application.getUpdatedAt())
                .build();
    }
}
