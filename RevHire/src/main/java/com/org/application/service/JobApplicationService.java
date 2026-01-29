package com.org.application.service;

import com.org.application.dao.JobApplicationDao;
import com.org.application.dao.JobApplicationDaoImpl;
import com.org.application.model.ApplicationStatus;
import com.org.application.model.JobApplication;

import java.util.Date;
import java.util.List;

public class JobApplicationService {
    private JobApplicationDao jobApplicationDao = new JobApplicationDaoImpl();

    public List<JobApplication> getApplicantsByJobId(int jobId)
    {
        return jobApplicationDao.getApplicationsByJobId(jobId);
    }
   public void updateApplicationStatus(int applicationId, String status,String comments){
        jobApplicationDao.updateApplicationStatus(applicationId,status,comments);

      /* notificationService.notifyUser(
               jobDao,
               "Your application for '" + "' is " + status
       );*/
    }
    public int getJobSeekerIdByApplicationId(int applicationId){
        return jobApplicationDao.getJobSeekerIdByApplicationId(applicationId);
    }
   public void bulkUpdateStatus(List<Integer> applicationIds, String status, String comments){
        jobApplicationDao.bulkUpdateStatus(applicationIds,status,comments);
    }

    //void applyJob(JobApplication app);
   public List<JobApplication> searchApplicants(int jobId, String skill, String education, Integer experience, String appliedDate){
       return jobApplicationDao.searchApplicants(jobId,skill,education,experience, appliedDate);
   }

    public void applyJob(int jobId, int jobSeekerId,String coverLetter,int resumeId) {


        JobApplication app = new JobApplication();
        app.setJobId(jobId);
        app.setJobSeekerId(jobSeekerId);
        app.setResumeId(resumeId);
        app.setCoverLetter(coverLetter);
        app.setStatus("APPLIED");

        jobApplicationDao.applyJob(app);
        System.out.println("✅ Job applied successfully");


    }
    public List<JobApplication> viewMyApplications(int jobSeekerId) {

        return jobApplicationDao.getApplicationsByJobSeeker(jobSeekerId);
    }

    public boolean withdrawApplication(int applicationId){
        return jobApplicationDao.withdrawApplication(applicationId);
    }
}
