package com.org.application.dao;

import com.org.application.model.JobApplication;

import java.util.List;

public interface JobApplicationDao {
    void applyJob(JobApplication app);
    List<JobApplication> getApplicationsByJobSeeker(int jobSeekerId);
    void updateApplicationStatus(int applicationId, String status,String comments);
    void bulkUpdateStatus(List<Integer> applicationIds, String status, String comments);
    List<JobApplication> getApplicationsByJobId(int jobId);
    List<JobApplication> searchApplicants(Integer jobId, String skills, String education, Integer experience, String appliedDate);
    int getJobSeekerIdByApplicationId(int applicationId);
    boolean withdrawApplication(int applicationId);
}
