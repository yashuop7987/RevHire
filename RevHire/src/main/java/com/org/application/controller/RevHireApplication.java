package com.org.application.controller;

import com.org.application.util.inputUtil;

import java.util.Scanner;

public class RevHireApplication {
    private static UserController userController = new UserController();
    private EmployerController employerController= new EmployerController();
    private JobSeekerController jobSeekerController = new JobSeekerController();

    public void jobSeekerMenu()
    {
        boolean b = true;
        while (b) {
            System.out.println("1. Create Profile");
            System.out.println("2. Manage Profile");
            System.out.println("3. View Profile");
            System.out.println("4. Create Resume");
            System.out.println("5. View Resume");
            System.out.println("6. Manage Resume");
            System.out.println("7. Apply for jobs.");
            System.out.println("8. Search Job By Job Role");
            System.out.println("9. Search Job By Job Location");
            System.out.println("10. Search Job By Experience");
            System.out.println("11. Search Job By Company Name");
            System.out.println("12. View Applications and their status.");
            System.out.println("13. Withdraw the application.");
            System.out.println("14. Notifications.");
            System.out.println("15. Change Password.");
            System.out.println("16. logout");
            int option;
            try {
             option = Integer.parseInt(inputUtil.sc.nextLine());
         } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number");
                continue;
            }

            switch(option)
            {
                case 1:
                    jobSeekerController.createProfile();
                    break;
                case 2:
                    jobSeekerController.updateProfile();
                    break;
                case 3:
                    jobSeekerController.showProfile();
                    break;
                case 4:
                    jobSeekerController.createResume();
                    break;
                case 5:
                    jobSeekerController.viewResumes();
                    break;
                case 6:
                    jobSeekerController.updateResume();
                    break;
                case 7:
                    jobSeekerController.applyJob();
                    break;
                case 8:
                    jobSeekerController.searchJobs();

                    break;
                case 9:
                    jobSeekerController.searchByLocation();

                    break;
                case 10:
                    jobSeekerController.searchByExperience();
                    break;
                case 11:
                    jobSeekerController.searchByCompanyName();
                    break;
                case 12:
                    jobSeekerController.viewApplication();
                    break;
                case 13:
                    jobSeekerController.withdrawApplication();
                    break;
                case 14:
                    jobSeekerController.viewNotifications();
                    break;
                case 15:
                    userController.changePassword();
                    break;
                case 16:
                    System.out.println("Logged Out Successfully..");
                    b=false;
                    break;
                default:
                    System.out.println("invalid option");
            }


        }
    }


    public void EmployerMenu() {

        boolean b = true;
        while (b) {

            System.out.println("1. Create Company Profile");
            System.out.println("2. View Profile");
            System.out.println("3. Manage Company Profile");
            System.out.println("4. Create Job Posting");
            System.out.println("5. Update Job Posting");
            System.out.println("6. Delete Job Posting");
            System.out.println("7. Close/Open Jobs");
            System.out.println("8. View Applicants Details");
            System.out.println("9. ShortList or Reject Applicants");
            System.out.println("10. Bulk ShortList or Reject Applicant");
            System.out.println("11. Search and Filter Applicants");
            System.out.println("12. Notifications");
            System.out.println("13. Change Password");
            System.out.println("14. logout");

            int option = 0;
            try {
                option = Integer.parseInt(inputUtil.sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number");
            }
            switch (option) {
                case 1:
                    employerController.createCompanyProfile();
                    break;

                case 2:
                    employerController.viewProfile();
                    break;

                case 3:
                    employerController.updateProfile();
                    break;

                case 4:
                    employerController.createJobPosting();
                    break;

                case 5:
                    employerController.manageJobPosting();
                    break;
                case 6:
                    employerController.deleteJobPosting();
                    break;
                case 7:
                    employerController.closeOpenJobPosting();
                    break;
                case 8:
                    employerController.viewApplicants();
                    break;

                case 9:
                    employerController.shortlistOrRejectApplicant();
                    break;

                case 10:
                    employerController.bulkUpdateStatus();
                    break;
                case 11:
                    employerController.searchApplicants();
                    break;
                case 12:
                    employerController.viewNotifications();
                    break;
                case 13:
                    userController.changePassword();
                    break;
                case 14:
                    b = false;
                    System.out.println("Logged out successfully...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    static void Menu()
    {
        boolean b =true;
        while (b)
        {
            System.out.println("|-----------------------------|");
            System.out.println("|--WELCOME TO REVHIRE PORTAL--|");
            System.out.println("|-----------------------------|");
            System.out.println("1. Login ➜] ");
            System.out.println("2. Register ✍");
            System.out.println("3. Exit ⏻");

            int option = Integer.parseInt(inputUtil.sc.nextLine());
            if(option==1)
            {
                userController.login();
            }
            if(option==2)
            {
                userController.register();

            }

            if(option==3)
            {
                b=false;
                inputUtil.sc.close();
            }
        }

    }

    static void main(String[] args) {

        RevHireApplication.Menu();


}
}
