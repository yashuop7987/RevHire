package com.org.application.controller;

import com.org.application.dao.UserDao;
import com.org.application.dao.UserDaoImpl;
import com.org.application.model.User;
import com.org.application.service.UserService;
import com.org.application.util.inputUtil;

import java.util.Scanner;

public class UserController {
    private UserDao userDao = new UserDaoImpl();
    private UserService userService = new UserService();

    RevHireApplication main = new RevHireApplication();
    public static User loggedInUser;

    public void login() {

        System.out.println("Enter username ➜");
        String username = inputUtil.sc.nextLine();

        System.out.println("Enter password ➜");
        String password = inputUtil.sc.nextLine();
        User user = userService.login(username, password);
        loggedInUser = user;
        if (user!=null) {
            System.out.println("Login Successfull ..");
            if (user.getUserRole().equals("JOB_SEEKER")) {
                System.out.println("Logged in as : "+username);
                System.out.println("Role : Job Seeker");
                main.jobSeekerMenu();
            }

            if (user.getUserRole().equals("EMPLOYER")) {

                System.out.println("Logged in as : "+username);
                System.out.println("Role : Employer");

                main.EmployerMenu();
            }
        }else {
            System.out.println("❌ Invalid username or password");
            System.out.println("❌ Wrong username or password");

            System.out.println("1. Try Again");
            System.out.println("2. Forgot Password");
            System.out.println("3. Back to Main Menu");

            int choice = Integer.parseInt(inputUtil.sc.nextLine());

            if (choice == 1) {
                login();
            } else if (choice == 2) {
                forgotPassword();
            } else if (choice == 3) {
                return;
            }
        }
        }


    public void forgotPassword() {

        System.out.println("ENTER USERNAME:");
        String username = inputUtil.sc.nextLine();

        System.out.println("ANSWER SECURITY QUESTION:");
        String answer = inputUtil.sc.nextLine();

        System.out.println("ENTER NEW PASSWORD:");
        String newPassword = inputUtil.sc.nextLine();

        boolean success = userService
                .resetPasswordUsingSecurityQuestion(username, answer, newPassword);

        if (success) {
            System.out.println("✅ Password reset successful.");
        } else {
            System.out.println("❌ Incorrect security answer.");
        }
    }
    public void register()
    {
        System.out.println("Select Role ➜");
        System.out.println("1. Job Seeker");
        System.out.println("2. Employer");
        int choice = Integer.parseInt(inputUtil.sc.nextLine());
        String role = (choice == 1) ? "JOB_SEEKER" : "EMPLOYER";
        System.out.println("Enter Email ➜ ");
        String email = inputUtil.sc.nextLine();
        System.out.print("Enter username ➜ ");
        String username = inputUtil.sc.nextLine();
        System.out.print("Enter Password ➜");
        String password = inputUtil.sc.nextLine();
        System.out.println("Enter Security Question  ➜ ");
        String securityQuestion = inputUtil.sc.nextLine();
        System.out.println("Enter Security Answer  ➜");
        String securityAnswer = inputUtil.sc.nextLine();
        int userId = userService.register(email, username, password,role,securityQuestion,securityAnswer);
        System.out.println("Registration successful ✅"+userId);

    }

    public void changePassword()
    {
        int userId = UserController.loggedInUser.getUserId();

        System.out.println("ENTER OLD PASSWORD:");
        String oldPass = inputUtil.sc.nextLine();

        System.out.println("ENTER NEW PASSWORD:");
        String newPass = inputUtil.sc.nextLine();

        boolean success = userService.changePassword(userId, oldPass, newPass);

        if (success) {
            System.out.println("✅ Password changed successfully.");
        } else {
            System.out.println("❌ Old password is incorrect.");
        }

    }
}


