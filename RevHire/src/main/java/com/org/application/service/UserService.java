package com.org.application.service;

import com.org.application.dao.UserDao;
import com.org.application.dao.UserDaoImpl;
import com.org.application.exception.InvalidPassword;
import com.org.application.exception.UserNameAlreadyExists;
import com.org.application.model.User;

public class UserService {

    private UserDaoImpl userDAO = new UserDaoImpl();

    // REGISTER
    public int register(String email,String username, String password, String role,String securityQuestion,String securityAnswer) {

        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(password);
        user.setUserRole(role);
        user.setSecurityAnswer(securityAnswer);
        user.setSecurityQuestion(securityQuestion);
        if (userDAO.isUsernameExists(user.getUsername())) {
            throw new UserNameAlreadyExists("UserName Already Exists");
        }

        return userDAO.register(user);

    }

    // LOGIN
    public User login(String username, String password) {
        return userDAO.login(username, password);
    }


    public boolean resetPasswordUsingSecurityQuestion(
            String username,
            String answer,
            String newPassword) {

        if (!userDAO.verifySecurityAnswer(username, answer)) {
            return false;
        }
        userDAO.resetPassword(username, newPassword);
        return true;
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {

        if (!userDAO.verifyOldPassword(userId, oldPassword)) {
            return false;
        }
        userDAO.changePassword(userId, newPassword);
        return true;
    }


}
