package com.tracker.job.service.impl;

import com.tracker.job.dto.response.DashboardStatsResponse;
import com.tracker.job.dto.response.JobApplicationResponse;
import com.tracker.job.exception.ResourceNotFoundException;
import com.tracker.job.model.ApplicationStatus;
import com.tracker.job.model.JobApplication;
import com.tracker.job.model.User;
import com.tracker.job.repository.JobApplicationRepository;
import com.tracker.job.repository.UserRepository;
import com.tracker.job.service.DashboardService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DashboardServiceImpl: Aggregates counts, calculates percentages, and fetches upcoming deadlines.
 */
@Service
public class DashboardServiceImpl implements DashboardService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;

    public DashboardServiceImpl(JobApplicationRepository jobApplicationRepository, UserRepository userRepository) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardStatsResponse getDashboardStats(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));

        Long userId = user.getId();

        long total = jobApplicationRepository.countByUserId(userId);
        long applied = jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.APPLIED);
        long oa = jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.OA);
        long interview = jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.INTERVIEW);
        long selected = jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.SELECTED);
        long rejected = jobApplicationRepository.countByUserIdAndStatus(userId, ApplicationStatus.REJECTED);

        double responseRate = 0.0;
        double selectionRate = 0.0;
        if (total > 0) {
            long respondedCount = oa + interview + selected + rejected;
            responseRate = Math.round(((double) respondedCount / total) * 100.0 * 10.0) / 10.0;
            selectionRate = Math.round(((double) selected / total) * 100.0 * 10.0) / 10.0;
        }

        LocalDate today = LocalDate.now();
        LocalDate sevenDaysLater = today.plusDays(7);
        List<JobApplication> upcomingDeadlinesList = jobApplicationRepository
                .findByUserIdAndDeadlineBetweenOrderByDeadlineAsc(userId, today, sevenDaysLater);

        List<JobApplicationResponse> upcomingDeadlines = upcomingDeadlinesList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        List<JobApplication> recentAppsList = jobApplicationRepository
                .findTop5ByUserIdOrderByCreatedAtDesc(userId);

        List<JobApplicationResponse> recentApplications = recentAppsList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return DashboardStatsResponse.builder()
                .totalApplications(total)
                .appliedCount(applied)
                .oaCount(oa)
                .interviewCount(interview)
                .selectedCount(selected)
                .rejectedCount(rejected)
                .responseRatePercentage(responseRate)
                .selectionRatePercentage(selectionRate)
                .upcomingDeadlines(upcomingDeadlines)
                .recentApplications(recentApplications)
                .build();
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
