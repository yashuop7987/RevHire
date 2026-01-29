package com.org.application.service;

import com.org.application.dao.*;
import com.org.application.model.Job;
import com.org.application.model.JobApplication;
import com.org.application.model.JobSeeker;
import com.org.application.model.Resume;

import java.util.List;

public class JobSeekerService {
    private JobSeekerDaoImpl jobSeekerDao = new JobSeekerDaoImpl();
    public void createProfile(JobSeeker jobSeeker, int userId) {
        jobSeekerDao.createProfile(jobSeeker, userId);
    }
    public void updateProfile(JobSeeker jobSeeker) {
        jobSeekerDao.updateProfile(jobSeeker);
    }
    public JobSeeker getProfile(int userId) {
        return jobSeekerDao.getProfile(userId);
    }
    public int getJobSeekerIdByUserId(int userId) {
        return jobSeekerDao.getJobSeekerIdByUserId(userId);
    }
    public int getUserIdByJobseekerId(int jobSeekerId)
    {
        return jobSeekerDao.getUserIdByJobseekerID(jobSeekerId);
    }
}
