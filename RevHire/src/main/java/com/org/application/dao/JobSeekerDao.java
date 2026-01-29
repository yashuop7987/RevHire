package com.org.application.dao;

import com.org.application.model.Job;
import com.org.application.model.JobSeeker;

public interface JobSeekerDao {
    public void createProfile(JobSeeker jobSeeker,int userId);
    public void updateProfile(JobSeeker jobSeeker);
    public JobSeeker getProfile(int id);
    public int getJobSeekerIdByUserId(int userId);
     int getUserIdByJobseekerID(int jobSeekerId);
}
