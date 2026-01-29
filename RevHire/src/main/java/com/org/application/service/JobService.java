package com.org.application.service;

import com.org.application.dao.JobDaoImpl;
import com.org.application.model.Job;

import java.util.List;

public class JobService{
    private JobDaoImpl jobDao = new JobDaoImpl();

    public void createJob(Job job,int id) {
        jobDao.createJob(job,id);

    }

    public void updateJob(Job job) {
        jobDao.updateJob(job);
    }

    public void closeOpenJob(int jobId,String status) {
        jobDao.closeOpenJob(jobId,status);
    }

    public List<Job> getJobsById(int employerId)
    {
        return jobDao.getJobsByEmployerId(employerId);
    }

    public List<Job> getJob(String jobName) {
        return jobDao.getJobsByName(jobName);
    }

    public List<Job> getJobByLocation(String location)
    {
        return jobDao.searchJobsByLocation(location);
    }

    public List<Job> searchJobsByExperience(int experience){
        return jobDao.searchJobsByExperience(experience);
    }

    public List<Job> searchJobsByCompanyName(String name){
        return jobDao.searchJobsByCompanyName(name);
    }

    public Job getJobById(int employerId)
    {
        return jobDao.getJobById(employerId);
    }

    public Job getJobByJobId(int jobId)
    {
        return jobDao.getJobByJobId(jobId);
    }

    public int getEmployerIdByJobId(int jobId)
    {
        return jobDao.getEmployerIdByJobId(jobId);
    }

    public List<Job> viewJobs() {

        return jobDao.getJobs();
    }

    public void deleteJobById(int jobId)
    {
        jobDao.deleteJobByJobId(jobId);
    }


}
