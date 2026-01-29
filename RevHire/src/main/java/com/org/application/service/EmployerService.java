package com.org.application.service;

import com.org.application.dao.EmployerDaoImpl;
import com.org.application.dao.JobDao;
import com.org.application.dao.JobDaoImpl;
import com.org.application.model.Employer;
import com.org.application.model.Job;

import java.util.Scanner;

public class EmployerService {

    private EmployerDaoImpl employerDao = new EmployerDaoImpl();
    private Scanner sc = new Scanner(System.in);
    private JobDaoImpl jobDao = new JobDaoImpl();

    public String createCompanyProfile(Employer employer) {
        return employerDao.saveEmployer(employer);
    }

    public void updateCompanyProfile(Employer employer,int id) {
        employerDao.updateEmployer(employer,id);
        System.out.println("Company profile updated.");
    }



    public void manageJobs(int employerId) {
        System.out.println("Manage jobs feature (to be implemented)");
    }

    public void viewApplicants(int employerId) {
        System.out.println("View applicants feature (to be implemented)");
    }

    public void shortlistOrReject() {
        System.out.println("Shortlist / Reject feature (to be implemented)");
    }

    public void searchApplicants() {
        System.out.println("Search applicants feature (to be implemented)");
    }

    public Employer viewProfile(int id)
    {
        return employerDao.viewProfile(id);
    }

    public int getEmployerIdByUserId(int userId)
    {
        return employerDao.getEmployerIdByUserId(userId);
    }

    public int getUserIdByEmployerId(int employerId){
        return employerDao.getUserIdByEmployerId(employerId);
    }
}
