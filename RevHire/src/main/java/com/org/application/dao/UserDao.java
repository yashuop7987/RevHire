package com.org.application.dao;

import com.org.application.model.User;

public interface UserDao {
    public int register(User user);
    public User login(String username, String password);
         // boolean isPasswordExists(String pass);
          boolean isUsernameExists(String username);
    public boolean verifySecurityAnswer(String username, String answer);
    public void resetPassword(String username, String newPassword);
    public boolean verifyOldPassword(int userId, String oldPassword);
    public void changePassword(int userId, String newPassword);
}
