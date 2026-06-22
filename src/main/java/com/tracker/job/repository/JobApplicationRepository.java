package com.tracker.job.repository;

import com.tracker.job.model.ApplicationStatus;
import com.tracker.job.model.JobApplication;
import com.tracker.job.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * JobApplicationRepository interface: Job applications ke saare database queries aur filtering logic ke liye.
 */
@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    // Logged-in user ki specific ID aur application ID se fetching (Security Ownership check)
    Optional<JobApplication> findByIdAndUserId(Long id, Long userId);

    // Specific user ki saari job applications paginated format me fetch karne ke liye
    Page<JobApplication> findByUserId(Long userId, Pageable pageable);

    // Flexible Filter Query: User ID, optional Status, aur multi-field search (company, job title, notes) ke basis par filtering
    @Query("SELECT j FROM JobApplication j WHERE j.user.id = :userId " +
           "AND (:status IS NULL OR j.status = :status) " +
           "AND (:search IS NULL OR LOWER(j.company) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "     OR LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :search, '%')) " +
           "     OR LOWER(j.location) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<JobApplication> searchApplications(
            @Param("userId") Long userId,
            @Param("status") ApplicationStatus status,
            @Param("search") String search,
            Pageable pageable
    );

    // Dashboard Statistics Query: Specific user ke total applications count
    long countByUserId(Long userId);

    // Dashboard Statistics Query: Specific status me kitne applications hain count karne ke liye
    long countByUserIdAndStatus(Long userId, ApplicationStatus status);

    // Dashboard Query: User ke upcoming deadlines next 'X' days me fetch karne ke liye
    List<JobApplication> findByUserIdAndDeadlineBetweenOrderByDeadlineAsc(Long userId, LocalDate startDate, LocalDate endDate);

    // Dashboard Query: Recent 5 applications fetch karne ke liye
    List<JobApplication> findTop5ByUserIdOrderByCreatedAtDesc(Long userId);

    // Scheduled Task Query: Saare users ki upcoming deadlines next 2 days me fetch karne ke liye (Email notifications ke liye)
    @Query("SELECT j FROM JobApplication j WHERE j.deadline IS NOT NULL AND j.deadline BETWEEN :startDate AND :endDate")
    List<JobApplication> findAllUpcomingDeadlines(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
