package com.org.application.controller;

import com.org.application.dao.JobApplicationDao;
import com.org.application.exception.InvalidPassword;
import com.org.application.exception.ResumeNotFound;
import com.org.application.model.*;
import com.org.application.service.*;
import com.org.application.util.inputUtil;

import java.sql.Statement;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class JobSeekerController {
    private JobSeekerService jobSeekerService = new JobSeekerService();
    private NotificationService notificationService= new NotificationService();
    private JobService jobService = new JobService();
    private EmployerService employerService = new EmployerService();
    private UserService userService = new UserService();
    private ResumeService resumeService =new ResumeService();
    private JobApplicationService jobApplicationService = new JobApplicationService();


    public void createProfile()
    {
       int user_id= UserController.loggedInUser.getUserId();
        System.out.println("Enter Email ➜ ");
        String email = inputUtil.sc.nextLine();
        System.out.println("Enter First Name ➜ ");
        String first_Name = inputUtil.sc.nextLine();
        System.out.println("Enter Last Name : ");
        String last_Name = inputUtil.sc.nextLine();
        System.out.println("Enter Contact Number : ");
        String contact = inputUtil.sc.nextLine();
        System.out.println("Enter Address : ");
        String address = inputUtil.sc.nextLine();
        JobSeeker jobSeeker = new JobSeeker();
        jobSeeker.setAddress(address);
        jobSeeker.setContact_Number(contact);
        jobSeeker.setFirst_Name(first_Name);
        jobSeeker.setLast_Name(last_Name);
        jobSeeker.setEmail(email);
        jobSeekerService.createProfile(jobSeeker,user_id);
        return;
    }

    public void updateProfile()
    {
        int userId = UserController.loggedInUser.getUserId();
        JobSeeker existing = jobSeekerService.getProfile(userId);

        System.out.println("Press Enter to keep existing value");

        System.out.print("Email (" + existing.getEmail() + "): ");
        String email = inputUtil.sc.nextLine();
        if (!email.isEmpty()) existing.setEmail(email);

        System.out.print("First Name (" + existing.getFirst_Name() + "): ");
        String firstName = inputUtil.sc.nextLine();
        if (!firstName.isEmpty()) existing.setFirst_Name(firstName);

        System.out.print("Last Name (" + existing.getLast_Name() + "): ");
        String lastName = inputUtil.sc.nextLine();
        if (!lastName.isEmpty()) existing.setLast_Name(lastName);

        System.out.print("Contact Number (" + existing.getContact_Number() + "): ");
        String contact =inputUtil.sc.nextLine();
        if (!contact.isEmpty())
            existing.setContact_Number(contact);

        System.out.print("Address (" + existing.getAddress() + "): ");
        String address = inputUtil.sc.nextLine();
        if (!address.isEmpty()) existing.setAddress(address);

        jobSeekerService.updateProfile(existing);
        return;

    }

    public void showProfile()
    {
        int userId = UserController.loggedInUser.getUserId();
        JobSeeker existing = jobSeekerService.getProfile(userId);
        System.out.println("Welcome Your Profile");
        System.out.println("Email : "+existing.getEmail());
        System.out.println("First Name : "+existing.getFirst_Name());
        System.out.println("Last Name : "+existing.getLast_Name());
        System.out.println("Address : "+existing.getAddress());
        System.out.println("Contact : "+existing.getContact_Number());
        return;
    }


    public void createResume()
    {
        int id = jobSeekerService.getJobSeekerIdByUserId(UserController.loggedInUser.getUserId());
        Resume resume = new Resume();
        System.out.println("Enter Objective : ");
        String objective = inputUtil.sc.nextLine();
        System.out.println("Enter Education : ");
        String education = inputUtil.sc.nextLine();
        System.out.println("Enter Experience : ");
        String experience = inputUtil.sc.nextLine();
        System.out.println("Enter Projects : ");
        String projects = inputUtil.sc.nextLine();
        System.out.println("Enter Skills");
        String skills = inputUtil.sc.nextLine();
        resume.setObjective(objective);
        resume.setEducation(education);
        resume.setSkills(skills);
        resume.setExperience(experience);
        resume.setProjects(projects);
        resumeService.addResume(resume,id);
        return;

    }

    public void viewResumes()
    {
        int id = jobSeekerService.getJobSeekerIdByUserId(UserController.loggedInUser.getUserId());

        List<Resume> resumes = resumeService.getResumesByJobSeekerId(id);
        if(resumes==null)
        {
            throw new ResumeNotFound("please create resume");
        }

        for (Resume resume : resumes) {

            System.out.println("======================================");
            System.out.println("Resume ID        : " + resume.getResume_id());
            System.out.println("Experience       : " + resume.getExperience() + " Years");
            System.out.println("Education        : " + resume.getEducation());
            System.out.println("Skills           : " + resume.getSkills());
            System.out.println("Objective        : " + resume.getObjective());
            System.out.println("Projects          : "+resume.getProjects());
            System.out.println("======================================\n");
        }

    }

    public void updateResume()
    {

        int id = jobSeekerService.getJobSeekerIdByUserId(UserController.loggedInUser.getUserId());
        List<Resume> resumes = resumeService.getResumesByJobSeekerId(id);

        for (Resume resume : resumes) {
        System.out.println(
                "Resume ID : " + resume.getResume_id() +
                        " | Skills : " + resume.getSkills() +
                        " | Experience : " + resume.getExperience() + " yrs" +
                        " | Education : " + resume.getEducation() +
                        " | Objective : " + resume.getObjective()
        );
    }
        System.out.println("Enter Id Of Resume To Update : ");
        int resId = Integer.parseInt(inputUtil.sc.nextLine());
        Resume res = resumeService.viewResume(resId);

        System.out.println("Press Enter to keep existing value");
        res.setJobSeeker_id(id);
        System.out.print("Objective (" + res.getObjective() + "): ");
        String objective = inputUtil.sc.nextLine();
        if (!objective.isEmpty()) res.setObjective(objective);
        System.out.print("Education (" + res.getEducation() + "): ");
        String education = inputUtil.sc.nextLine();
        if (!education.isEmpty()) res.setEducation(education);
        System.out.print("Experience (" + res.getExperience() + "): ");
        String experience = inputUtil.sc.nextLine();
        if (!experience.isEmpty()) res.setExperience(experience);
        System.out.print("Skills (" + res.getSkills() + "): ");
        String skills = inputUtil.sc.nextLine();
        if (!skills.isEmpty()) res.setSkills(skills);
        System.out.print("Projects (" + res.getProjects() + "): ");
        String projects = inputUtil.sc.nextLine();
        if (!objective.isEmpty()) res.setProjects(projects);
        resumeService.updateResume(res);
    }

   public void applyJob()
   {
       int userId = UserController.loggedInUser.getUserId();
       int jobSeekerId = jobSeekerService.getJobSeekerIdByUserId(userId);

       //get jobs
       List<Job> jobs = jobService.viewJobs();
       System.out.println("JOBS LIST");
       for(Job job :jobs)
       {
           System.out.println(" Job ID : "+job.getId()+
                   " | Job Name : "+job.getTitle()+" | Job Status : "+job.getStatus()+" | Skills : "+job.getSkills()+" | Experience : "+job.getExperience());
       }


       System.out.println("\n Enter JOB Id to apply for JOB :");
       int jobId = Integer.parseInt(inputUtil.sc.nextLine());
       Job job = jobService.getJobByJobId(jobId);
       //get resumes for apply
       List<Resume> resumes = resumeService.getResumesByJobSeekerId(jobSeekerId);
       System.out.println("-----SAVED RESUMES-----");
       for(Resume resume:resumes)
       {
           System.out.println("Resume id : "+resume.getResume_id()+"| Skills :"+resume.getSkills()+"| Objective : "+resume.getObjective()+"| Education : "+resume.getEducation());
       }



       System.out.println("Enter the Resume Id to apply the job !");
       int resumeId = Integer.parseInt(inputUtil.sc.nextLine());
       Resume res = new Resume();
       for(Resume resume:resumes)
       {
           if(resumeId==resume.getResume_id())
           {
               res.setSkills(resume.getSkills());
               res.setExperience(resume.getExperience());

           }
       }
       System.out.println("Resume Skills RAW : [" + res.getSkills() + "]");
       System.out.println("Job Skills RAW    : [" + job.getSkills() + "]");
       // Skill match
       Set<String> resumeSkills = new HashSet<>();
       for (String s : res.getSkills().split(",")) {
           resumeSkills.add(s.toLowerCase().trim());
       }
       Set<String> jobSkills = new HashSet<>();
       for (String s : job.getSkills().split(",")) {
           jobSkills.add(s.toLowerCase().trim());
       }

       if (!resumeSkills.containsAll(jobSkills)) {

           Set<String> missingSkills = new HashSet<>(jobSkills);
           missingSkills.removeAll(resumeSkills);

           throw new RuntimeException(
                   "❌ SKILL MISMATCH\n" +
                           "Required Skills : " + jobSkills + "\n" +
                           "Your Skills     : " + resumeSkills + "\n" +
                           "Missing Skills  : " + missingSkills
           );
       }

       // Experience match
       String expText = res.getExperience();

       int resumeExp = 0;

       if (expText != null) {
           String digits = expText.replaceAll("[^0-9]", "");

           if (!digits.isEmpty()) {
               resumeExp = Integer.parseInt(digits);
           }
       }
       if (resumeExp < job.getExperience()) {
           System.out.println("❌ Experience mismatch");
           System.out.println("Required : " + job.getExperience() + " years");
           System.out.println("Your Exp : " + resumeExp + " years");
           return;
       }





       System.out.println("Cover Letter : ");
       String letter = inputUtil.sc.nextLine();
       jobApplicationService.applyJob(jobId,jobSeekerId,letter,resumeId);
      int employerUserId =  jobService.getEmployerIdByJobId(jobId);
       int userID = employerService.getUserIdByEmployerId(employerUserId);
      notificationService.notifyUser(
               userID,
               "New application received for Job ID: " + jobId
       );
   }


   public void viewApplication()
   { int userId = UserController.loggedInUser.getUserId();
       int jobSeekerId = jobSeekerService.getJobSeekerIdByUserId(userId);
       List<JobApplication> apps = jobApplicationService.viewMyApplications(jobSeekerId);

       if (apps.isEmpty()) {
           System.out.println("No applications found");
           return;
       }

       System.out.println("-------------------------------------------------");
       System.out.println("Application ID | Job Title | Status | Applied Date");
       System.out.println("-------------------------------------------------");

       for (JobApplication app : apps) {
           System.out.println(
                   app.getId() + " | " +
                           app.getJobTitle() + " | " +
                           app.getStatus() + " | " +
                           app.getAppliedDate()
           );
       }

   }

    public void viewNotifications() {

        int userId = UserController.loggedInUser.getUserId();

        List<Notification> list =
                notificationService.getUserNotifications(userId);

        if (list.isEmpty()) {
            System.out.println("No notifications");
            return;
        }

        System.out.println("------ Notifications ------");

        for (Notification n : list) {
            System.out.println(
                    (n.isRead() ? "[READ] " : "[NEW] ") +
                            n.getMessage() +
                            " | " + n.getCreatedAt()
            );
        }
    }

    public void searchJobs()
    {
        System.out.println("SEARCH JOBS");
        System.out.println("Enter Job Name : ");
        String content = inputUtil.sc.nextLine();
        List<Job> jobs = jobService.getJob(content);

        System.out.println("\n================ JOB LISTINGS ================\n");

        for (Job job : jobs) {
            System.out.println("🆔 Job ID        : " + job.getId());
            System.out.println("📌 Job Name     : " + job.getTitle());
            System.out.println("🏢 Company Name  : " + job.getCompany_name());
            System.out.println("📍 Location      : " + job.getLocation());
            System.out.println("🛠 Skills        : " + job.getSkills());
            System.out.println("📊 Experience    : " + job.getExperience() + " years");
            System.out.println("💰 Salary        : ₹" + job.getSalary());
            System.out.println("📅 Deadline      : " + job.getDeadline());
            System.out.println("📌 Job Type      : " + job.getJobType());
            System.out.println("📎 Status        : " + job.getStatus());
            System.out.println("---------------------------------------------");
        }

    }

    public void searchByLocation()
    {
        System.out.println("SEARCH JOBS BY LOCATION");
        System.out.println("ENTER LOCATION : ");
        String location = inputUtil.sc.nextLine();
        List<Job> jobs = jobService.getJobByLocation(location);
        System.out.println("\n================ JOB LISTINGS ================\n");

        for (Job job : jobs) {
            System.out.println("🆔 Job ID        : " + job.getId());
            System.out.println("📌 Job Title     : " + job.getTitle());
            System.out.println("🏢 Company Name  : " + job.getCompany_name());
            System.out.println("📍 Location      : " + job.getLocation());
            System.out.println("🛠 Skills        : " + job.getSkills());
            System.out.println("📊 Experience    : " + job.getExperience() + " years");
            System.out.println("💰 Salary        : ₹" + job.getSalary());
            System.out.println("📅 Deadline      : " + job.getDeadline());
            System.out.println("📌 Job Type      : " + job.getJobType());
            System.out.println("📎 Status        : " + job.getStatus());
            System.out.println("---------------------------------------------");
        }
    }

  public void searchByExperience()
  {
      System.out.println("SEARCH JOBS BY EXPERIENCE");
      System.out.println("ENTER EXPERIENCE : ");
      int years = Integer.parseInt(inputUtil.sc.nextLine());
      List<Job> jobs = jobService.searchJobsByExperience(years);

      System.out.println("\n================ JOB LISTINGS ================\n");

      for (Job job : jobs) {
          System.out.println("🆔 Job ID        : " + job.getId());
          System.out.println("📌 Job Title     : " + job.getTitle());
          System.out.println("🏢 Company Name  : " + job.getCompany_name());
          System.out.println("📍 Location      : " + job.getLocation());
          System.out.println("🛠 Skills        : " + job.getSkills());
          System.out.println("📊 Experience    : " + job.getExperience() + " years");
          System.out.println("💰 Salary        : ₹" + job.getSalary());
          System.out.println("📅 Deadline      : " + job.getDeadline());
          System.out.println("📌 Job Type      : " + job.getJobType());
          System.out.println("📎 Status        : " + job.getStatus());
          System.out.println("---------------------------------------------");
      }
  }

  public void searchByCompanyName()
  {

      System.out.println("🔍 SEARCH JOBS BY COMPANY NAME : ");
      System.out.print("Enter Name : ");
      String companyName = inputUtil.sc.nextLine();


      List<Job> jobs = jobService.searchJobsByCompanyName(companyName);
      if (jobs.isEmpty()) {
          System.out.println("❌ No jobs found for " + companyName +".");
          return;
      }

      System.out.println("\n================ JOB LISTINGS ================\n");

      for (Job job : jobs) {
          System.out.println("🆔 Job ID        : " + job.getId());
          System.out.println("📌 Job Name     : " + job.getTitle());
          System.out.println("🏢 Company Name  : " + job.getCompany_name());
          System.out.println("📍 Location      : " + job.getLocation());
          System.out.println("🛠 Skills        : " + job.getSkills());
          System.out.println("📊 Experience    : " + job.getExperience() + " years");
          System.out.println("💰 Salary        : ₹" + job.getSalary());
          System.out.println("📅 Deadline      : " + job.getDeadline());
          System.out.println("📌 Job Type      : " + job.getJobType());
          System.out.println("📎 Status        : " + job.getStatus());
          System.out.println("---------------------------------------------");
      }

  }

  public void withdrawApplication()
  {
      int userId = UserController.loggedInUser.getUserId();
      int jobSeekerId = jobSeekerService.getJobSeekerIdByUserId(userId);
      List<JobApplication> apps = jobApplicationService.viewMyApplications(jobSeekerId);

      if (apps.isEmpty()) {
          System.out.println("No applications found");
          return;
      }

      System.out.println("-------------------------------------------------");
      System.out.println("Application ID | Job Title | Status | Applied Date");
      System.out.println("-------------------------------------------------");

      for (JobApplication app : apps) {
          System.out.println(
                  app.getId() + " | " +
                          app.getJobTitle() + " | " +
                          app.getStatus() + " | " +
                          app.getAppliedDate()
          );
      }
      System.out.println("ENTER APPLICATION ID TO WITHDRAW APPLICATION : ");
      int appID = Integer.parseInt(inputUtil.sc.nextLine());
      if(jobApplicationService.withdrawApplication(appID))
      {
          System.out.println("Application Withdrawn.");
      }else{
          System.out.println("Application Already Withdrawn.");
      }

  }

}
