package com.org.application.controller;

import com.org.application.model.*;
import com.org.application.service.*;
import com.org.application.util.inputUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class EmployerController {
    private static int employerId=0;
    private EmployerService employerService = new EmployerService();
    private JobService jobService = new JobService();
    private JobApplicationService jobApplicationService = new JobApplicationService();
    NotificationService notificationService = new NotificationService();
    private JobSeekerService jobSeekerService = new JobSeekerService();

    public void createCompanyProfile()
    {
        System.out.println("Enter Company Email : ");
        String email = inputUtil.sc.nextLine();
        System.out.println("Enter Company Name : ");
        String name = inputUtil.sc.nextLine();
        System.out.println("Enter Company Address : ");
        String address=inputUtil.sc.nextLine();
        System.out.println("Enter Company Description");
        String desc = inputUtil.sc.nextLine();
        System.out.println("Enter Industry : ");
        String industry = inputUtil.sc.nextLine();
        System.out.println("Enter Company Website : ");
        String website = inputUtil.sc.nextLine();
        System.out.println("Enter Company Location");
        String location = inputUtil.sc.nextLine();
        Employer employer = new Employer();
        employer.setCompanyName(name);
        employer.setAddress(address);
        employer.setDescription(desc);
        employer.setIndustry(industry);
        employer.setWebsite(website);
        employer.setLocation(location);
        employer.setUser_id(UserController.loggedInUser.getUserId());
        employer.setEmail(email);
        System.out.println(employerService.createCompanyProfile(employer));



    }

    public void viewProfile()
    {
       int id1 = UserController.loggedInUser.getUserId();
        Employer emp =employerService.viewProfile(id1);
        employerId=emp.getId();
        System.out.println("Company Name :");
        System.out.println(emp.getCompanyName());
        System.out.println("Company Email :");
        System.out.println(emp.getEmail());
        System.out.println("Company Address :");
        System.out.println(emp.getAddress());
        System.out.println("Company Description");
        System.out.println(emp.getDescription());
        System.out.println("Industry :");
        System.out.println(emp.getIndustry());
        System.out.println("Company Website :");
        System.out.println(emp.getWebsite());
        System.out.println("Company Location : ");
        System.out.println(emp.getLocation());

    }

   public void updateProfile()
   {
       int userId = UserController.loggedInUser.getUserId();
       Employer emp = employerService.viewProfile(userId);

       System.out.println("Press Enter to keep existing value");



       System.out.println("Company Email : ("+emp.getEmail()+")");
       String email = inputUtil.sc.nextLine();
       if(!email.isEmpty()) emp.setEmail(email);
       System.out.println("Company Name : ("+emp.getCompanyName()+")");
       String name = inputUtil.sc.nextLine();
       if(!name.isEmpty()) emp.setCompanyName(name);
       System.out.println("Company Address : ("+emp.getAddress()+")");
       String address=inputUtil.sc.nextLine();
       if(!address.isEmpty()) emp.setAddress(address);
       System.out.println("Company Description : ("+emp.getDescription()+")");
       String desc = inputUtil.sc.nextLine();
       if(!desc.isEmpty()) emp.setDescription(desc);
       System.out.println("Industry : ("+emp.getIndustry()+")");
       String industry = inputUtil.sc.nextLine();
       if(!industry.isEmpty()) emp.setIndustry(industry);
       System.out.println("Company Website : ("+emp.getWebsite()+")");
       String website = inputUtil.sc.nextLine();
       if(!website.isEmpty()) emp.setWebsite(website);
       System.out.println("Company Location : ("+emp.getLocation()+")");
       String location = inputUtil.sc.nextLine();
       if(!location.isEmpty()) emp.setLocation(location);
       employerService.updateCompanyProfile(emp,userId);

   }

   public void createJobPosting()
   {
       System.out.println("Enter Company Name : ");
       String name = inputUtil.sc.nextLine();
       System.out.println("Enter Job Title : ");
       String title = inputUtil.sc.nextLine();
       System.out.println("Enter Job Description : ");
       String description = inputUtil.sc.nextLine();
       System.out.println("Enter JobType : ");
       String jobType = inputUtil.sc.nextLine();
       System.out.println("Enter Skills : ");
       String skills =inputUtil.sc.nextLine();
       System.out.println("Enter Location : ");
       String location= inputUtil.sc.nextLine();
       System.out.println("Enter Salary : ");
       double salary = Double.parseDouble(inputUtil.sc.nextLine());
       System.out.println("Enter Experience : ");
       int experience = Integer.parseInt(inputUtil.sc.nextLine());
       System.out.println("Enter deadline");
       String input = inputUtil.sc.nextLine();

       java.sql.Date deadline  = java.sql.Date.valueOf(input);
       System.out.println("Enter Status : ");
       String status = inputUtil.sc.nextLine();
       Job job = new Job();
       job.setDescription(description);
       job.setExperience(experience);
       job.setStatus(status);
       job.setSkills(skills);
       job.setDeadline(deadline);
       job.setJobType(jobType);
       job.setSalary(salary);
       job.setLocation(location);
       job.setTitle(title);
       job.setCompany_name(name);
       int id = employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId());
       jobService.createJob(job,id);


   }

   public void manageJobPosting()
   {
       System.out.println("Press Enter to keep existing value");
       int employerId = employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId());
       List<Job> jobs = jobService.getJobsById(employerId);

       for(Job j:jobs)
       {
           System.out.println("Job Id - "+j.getId()+"| Job Title -  "+j.getTitle()+"| Job Type - "+j.getJobType());
       }
       System.out.println("enter job id to update : ");
       System.out.println("Job Id -");
       int id =Integer.parseInt(inputUtil.sc.nextLine());
       Job job = jobService.getJobByJobId(id);
       System.out.println("Company Name :("+job.getCompany_name());
       String name =inputUtil.sc.nextLine();
       if(!name.isEmpty()) job.setCompany_name(name);
       System.out.println("Job Title : ("+job.getTitle()+")");
       String title = inputUtil.sc.nextLine();
       if(!title.isEmpty()) job.setTitle(title);
       System.out.println("Job Description : ("+job.getDescription()+")");
       String description = inputUtil.sc.nextLine();
       if(!description.isEmpty())job.setDescription(description);
       System.out.println("JobType : ("+job.getJobType()+")");
       String jobType =inputUtil.sc.nextLine();
       if(!jobType.isEmpty())job.setJobType(jobType);
       System.out.println("Skills : "+job.getSkills()+")");
       String skills =inputUtil.sc.nextLine();
       if(!skills.isEmpty()) job.setSkills(skills);
       System.out.println("Location : "+job.getLocation()+")");
       String location= inputUtil.sc.nextLine();
       if(!location.isEmpty())job.setLocation(location);
       System.out.println("Salary : ("+job.getSalary()+")");
       double salary = Double.parseDouble(inputUtil.sc.nextLine());
       if(salary!=0)job.setSalary(salary);
       System.out.println("Experience : ("+job.getExperience()+")");
       int experience = Integer.parseInt(inputUtil.sc.nextLine());
       if(experience!=-1) job.setExperience(experience);
       System.out.println("Enter deadline (yyyy-MM-dd) (press Enter to skip): ");
       String input =inputUtil.sc.nextLine();

       java.sql.Date deadline = null;

       if (!input.isBlank()) {
           try {
               deadline = java.sql.Date.valueOf(input);
               job.setDeadline(deadline);
           } catch (IllegalArgumentException e) {
               System.out.println("❌ Invalid date format. Use yyyy-MM-dd");
           }
       }
       System.out.println("Status : ("+job.getStatus()+")");
       String status = inputUtil.sc.nextLine();
       if(!status.isEmpty())job.setStatus(status);
       jobService.updateJob(job);


   }


   public void deleteJobPosting(){

       int employerId = employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId());
       List<Job> jobs = jobService.getJobsById(employerId);

       for(Job j:jobs)
       {
           System.out.println("Job Id - "+j.getId()+" | Job Title -  "+j.getTitle());
       }
       System.out.println("Enter Job Id to Delete : ");
       int id = Integer.parseInt(inputUtil.sc.nextLine());
       jobService.deleteJobById(id);

   }

   public void closeOpenJobPosting()
   {

       int employerId = employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId());
       List<Job> jobs = jobService.getJobsById(employerId);

       for(Job j:jobs)
       {
           System.out.println("Job Id - "+j.getId()+" | Job Title - "+j.getTitle()+"| Job Status - "+j.getStatus());
       }
       System.out.println("Enter Job Id to Change The Status(OPEN/CLOSE) : ");
       int id = Integer.parseInt(inputUtil.sc.nextLine());
       System.out.println("SELECT THE STATUS ");
       System.out.println("1. OPEN");
       System.out.println("2. CLOSED");
       int choice = Integer.parseInt(inputUtil.sc.nextLine());
       String status= (choice == 1) ? "OPEN" : "CLOSED";
       jobService.closeOpenJob(id,status);


   }

   public void viewApplicants()
   {
       Job job = jobService.getJobById(employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId()));
       int id = job.getId();
       List<JobApplication> list = jobApplicationService.getApplicantsByJobId(id);

       if (list.isEmpty()) {
           System.out.println("No applicants found");
           return;
       }

       for (JobApplication app : list) {

           JobSeeker js = app.getJobSeeker();
           Resume r = app.getResume();

           System.out.println("\n==============================");
           System.out.println("Application ID : " + app.getId());
           System.out.println("Applied Date   : " + app.getAppliedDate());
           System.out.println("Status         : " + app.getStatus());

           System.out.println("\n--- Job Seeker Profile ---");
           System.out.println("Name    : " + js.getFirst_Name() + " " + js.getLast_Name());
           System.out.println("Email   : " + js.getEmail());
           System.out.println("Contact : " + js.getContact_Number());

           System.out.println("\n--- Resume ---");
           System.out.println("Objective  : " + r.getObjective());
           System.out.println("Education  : " + r.getEducation());
           System.out.println("Experience : " + r.getExperience());
           System.out.println("Skills     : " + r.getSkills());
           System.out.println("Projects   : " + r.getProjects());

       }
   }
    public void bulkUpdateStatus() {
         Job job = jobService.getJobById(employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId()));
        List<JobApplication> list = jobApplicationService.getApplicantsByJobId(job.getId());
        List<Integer> applicationIds = new ArrayList<>();
        for(JobApplication jobApplication:list)
        {
            applicationIds.add(jobApplication.getId());
        }
        System.out.println("Enter Choice : ");
        System.out.println("1. Shortlist All");
        System.out.println("2. Reject All");

        int choice = Integer.parseInt(inputUtil.sc.nextLine());
        String status = (choice == 1)
                ? ApplicationStatus.SHORTLISTED
                : ApplicationStatus.REJECTED;
        System.out.println("comments : ");
        String comments = inputUtil.sc.nextLine();
        jobApplicationService.bulkUpdateStatus(applicationIds,status,comments);
        System.out.println("✅ Bulk action completed");
    }
    public void shortlistOrRejectApplicant() {
        Job job=jobService.getJobById(employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId()));
        List<Job> jobs = jobService.getJobsById((employerService.getEmployerIdByUserId(UserController.loggedInUser.getUserId())));
        System.out.println("LIST OF JOBS : ");

        for(Job j:jobs) {
            System.out.println("JOB ID : " + j.getId()+" | JOB TITLE : "+j.getTitle()+" | JOB STATUS :"+j.getStatus());
        }


        System.out.println("ENTER JOB ID TO VIEW APPLICATIONS : ");
        int jobID =Integer.parseInt(inputUtil.sc.nextLine());
        List<JobApplication> applications = jobApplicationService.getApplicantsByJobId(jobID);

        for(JobApplication jobApplication : applications)
        {
            JobSeeker jobSeeker = jobApplication.getJobSeeker();
            Resume resume = jobApplication.getResume();
            System.out.println("APPLICANT  ID "+jobApplication.getId()+
                    "\n FIRST NAME : "+jobSeeker.getFirst_Name()+
                    "\n LAST NAME : "+jobSeeker.getLast_Name()+
                    "\n EMAIL : "+jobSeeker.getEmail()+
                    "\n STATUS : "+jobApplication.getStatus()+
                    "\n RESUME : "+
                    "\n Skills : "+resume.getSkills()+
                    "\n Experience : "+resume.getExperience()+
                    "\n Education : "+resume.getEducation());
        }
        System.out.print("Enter Application ID ➜ ");
        int appId = Integer.parseInt(inputUtil.sc.nextLine());
        System.out.println("1. Shortlist");
        System.out.println("2. Reject");

        int choice = Integer.parseInt(inputUtil.sc.nextLine());
        String status = (choice == 1)
                ? ApplicationStatus.SHORTLISTED
                : ApplicationStatus.REJECTED;
        System.out.println("Enter Comments : ");
        String comments = inputUtil.sc.nextLine();
        jobApplicationService.updateApplicationStatus(appId,status,comments);
        //notificationService.sendStatusNotification(appId, status);
        int jobSeekerId = jobApplicationService.getJobSeekerIdByApplicationId(appId);
         int userID = jobSeekerService.getUserIdByJobseekerId(jobSeekerId);
         Job j = jobService.getJobByJobId(jobID);
        notificationService.notifyUser(
                userID,
                "Your application for Job ID : " +jobID + " Job Title : " +j.getTitle()+" is " + status
        );

        System.out.println("✅ Application updated successfully");

    }
    public void searchApplicants() {

        System.out.println("Enter Job ID:");
        int jobId = Integer.parseInt(inputUtil.sc.nextLine());

        System.out.println("Enter Skill (or press Enter to skip):");
        String skill = inputUtil.sc.nextLine();

        System.out.println("Enter Education (or press Enter to skip):");
        String education = inputUtil.sc.nextLine();

        System.out.println("Enter Experience (or press Enter to skip):");
        String expInput = inputUtil.sc.nextLine();
        Integer experience = expInput.isEmpty() ? null : Integer.parseInt(expInput);

        System.out.println("Enter Applied Date (yyyy-mm-dd) or press Enter:");
        String date = inputUtil.sc.nextLine();

        List<JobApplication> list = jobApplicationService.searchApplicants(
                jobId,
                skill,
                education,
                experience,
                date
        );

        if (list.isEmpty()) {
            System.out.println("No applicants found ❌");
            return;
        }

        for (JobApplication app : list) {
            System.out.println("Application ID: " + app.getId());
            System.out.println("Status: " + app.getStatus());
            System.out.println("Applied Date: " + app.getAppliedDate());
            System.out.println("------------------------");
        }
    }

    public void viewNotifications() {

        int userId = UserController.loggedInUser.getUserId();

        List<Notification> list =
                notificationService.getUserNotifications(userId);

        if (list.isEmpty()) {
            System.out.println("No notifications 📭");
            return;
        }

        for (Notification n : list) {
            System.out.println("🔔 " + n.getMessage()
                    + " | " + n.getCreatedAt());
        }
    }

}
