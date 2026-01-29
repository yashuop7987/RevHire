package com.org.application.dao;

import com.org.application.model.Job;

import java.util.List;

public interface JobDao {
    void createJob(Job job,int id);

    List<Job> getJobsByEmployerId(int employerId);
    List<Job> getJobs();
    void updateJob(Job job);

    void closeOpenJob(int jobId,String status);
    void deleteJobByJobId(int jobId);

    Job getJobById(int jobId);

    List<Job> getJobsByName(String jobName);
    List<Job> searchJobsByLocation(String location);
    List<Job> searchJobsByExperience(int experience);
    List<Job> searchJobsByCompanyName(String name);
    Job getJobByJobId(int jobId);

    int getEmployerIdByJobId(int jobId);
}
