package com.tracker.job.dto.response;

import java.util.List;

/**
 * DashboardStatsResponse: Dashboard page ke summary stats metrics ke liye.
 */
public class DashboardStatsResponse {

    private long totalApplications;
    private long appliedCount;
    private long oaCount;
    private long interviewCount;
    private long selectedCount;
    private long rejectedCount;
    private double responseRatePercentage;
    private double selectionRatePercentage;
    private List<JobApplicationResponse> upcomingDeadlines;
    private List<JobApplicationResponse> recentApplications;

    public DashboardStatsResponse() {
    }

    public DashboardStatsResponse(long totalApplications, long appliedCount, long oaCount, long interviewCount, long selectedCount, long rejectedCount, double responseRatePercentage, double selectionRatePercentage, List<JobApplicationResponse> upcomingDeadlines, List<JobApplicationResponse> recentApplications) {
        this.totalApplications = totalApplications;
        this.appliedCount = appliedCount;
        this.oaCount = oaCount;
        this.interviewCount = interviewCount;
        this.selectedCount = selectedCount;
        this.rejectedCount = rejectedCount;
        this.responseRatePercentage = responseRatePercentage;
        this.selectionRatePercentage = selectionRatePercentage;
        this.upcomingDeadlines = upcomingDeadlines;
        this.recentApplications = recentApplications;
    }

    public static DashboardStatsResponseBuilder builder() {
        return new DashboardStatsResponseBuilder();
    }

    public static class DashboardStatsResponseBuilder {
        private long totalApplications;
        private long appliedCount;
        private long oaCount;
        private long interviewCount;
        private long selectedCount;
        private long rejectedCount;
        private double responseRatePercentage;
        private double selectionRatePercentage;
        private List<JobApplicationResponse> upcomingDeadlines;
        private List<JobApplicationResponse> recentApplications;

        public DashboardStatsResponseBuilder totalApplications(long totalApplications) { this.totalApplications = totalApplications; return this; }
        public DashboardStatsResponseBuilder appliedCount(long appliedCount) { this.appliedCount = appliedCount; return this; }
        public DashboardStatsResponseBuilder oaCount(long oaCount) { this.oaCount = oaCount; return this; }
        public DashboardStatsResponseBuilder interviewCount(long interviewCount) { this.interviewCount = interviewCount; return this; }
        public DashboardStatsResponseBuilder selectedCount(long selectedCount) { this.selectedCount = selectedCount; return this; }
        public DashboardStatsResponseBuilder rejectedCount(long rejectedCount) { this.rejectedCount = rejectedCount; return this; }
        public DashboardStatsResponseBuilder responseRatePercentage(double responseRatePercentage) { this.responseRatePercentage = responseRatePercentage; return this; }
        public DashboardStatsResponseBuilder selectionRatePercentage(double selectionRatePercentage) { this.selectionRatePercentage = selectionRatePercentage; return this; }
        public DashboardStatsResponseBuilder upcomingDeadlines(List<JobApplicationResponse> upcomingDeadlines) { this.upcomingDeadlines = upcomingDeadlines; return this; }
        public DashboardStatsResponseBuilder recentApplications(List<JobApplicationResponse> recentApplications) { this.recentApplications = recentApplications; return this; }

        public DashboardStatsResponse build() {
            return new DashboardStatsResponse(totalApplications, appliedCount, oaCount, interviewCount, selectedCount, rejectedCount, responseRatePercentage, selectionRatePercentage, upcomingDeadlines, recentApplications);
        }
    }

    public long getTotalApplications() { return totalApplications; }
    public void setTotalApplications(long totalApplications) { this.totalApplications = totalApplications; }

    public long getAppliedCount() { return appliedCount; }
    public void setAppliedCount(long appliedCount) { this.appliedCount = appliedCount; }

    public long getOaCount() { return oaCount; }
    public void setOaCount(long oaCount) { this.oaCount = oaCount; }

    public long getInterviewCount() { return interviewCount; }
    public void setInterviewCount(long interviewCount) { this.interviewCount = interviewCount; }

    public long getSelectedCount() { return selectedCount; }
    public void setSelectedCount(long selectedCount) { this.selectedCount = selectedCount; }

    public long getRejectedCount() { return rejectedCount; }
    public void setRejectedCount(long rejectedCount) { this.rejectedCount = rejectedCount; }

    public double getResponseRatePercentage() { return responseRatePercentage; }
    public void setResponseRatePercentage(double responseRatePercentage) { this.responseRatePercentage = responseRatePercentage; }

    public double getSelectionRatePercentage() { return selectionRatePercentage; }
    public void setSelectionRatePercentage(double selectionRatePercentage) { this.selectionRatePercentage = selectionRatePercentage; }

    public List<JobApplicationResponse> getUpcomingDeadlines() { return upcomingDeadlines; }
    public void setUpcomingDeadlines(List<JobApplicationResponse> upcomingDeadlines) { this.upcomingDeadlines = upcomingDeadlines; }

    public List<JobApplicationResponse> getRecentApplications() { return recentApplications; }
    public void setRecentApplications(List<JobApplicationResponse> recentApplications) { this.recentApplications = recentApplications; }
}
