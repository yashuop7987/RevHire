package com.org.application.dao;

import com.org.application.exception.InvalidPassword;
import com.org.application.exception.UserNameAlreadyExists;
import com.org.application.model.User;
import com.org.application.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDaoImpl implements UserDao{

    public int register(User user) {

        String sql = "INSERT INTO users(email,username,password,role,security_question,security_answer) VALUES(?,?,?,?,?,?)";

        try (Connection con = DbConnection.getConnection()) {
            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, user.getEmail());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getUserRole());
            ps.setString(5,user.getSecurityQuestion());
            ps.setString(6,user.getSecurityAnswer());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("User registration failed", e);
        }
        return 0;
    }


    public User login(String username, String password) {

        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setUserRole(rs.getString("role"));
                user.setUserId(rs.getInt("user_id"));
                return user;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Login failed", e);
        }
        return null;
    }

    public boolean isUsernameExists(String username) {

        String sql = "SELECT user_id FROM users WHERE username = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                throw new UserNameAlreadyExists("Username already exists");
            }
            return false;

        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }

   /* public boolean isPasswordExists(String pass)
    {
        String sql = "SELECT user_id FROM users WHERE password = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                throw new InvalidPassword("Invalid Password");
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }*/
    @Override
    public boolean verifySecurityAnswer(String username, String answer) {

        String sql = "SELECT security_answer FROM users WHERE username=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("security_answer").equalsIgnoreCase(answer);
            }
            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Error verifying answer", e);
        }
    }

    @Override
    public void resetPassword(String username, String newPassword) {

        String sql = "UPDATE users SET password=? WHERE username=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setString(2, username);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error resetting password", e);
        }
    }

    @Override
    public boolean verifyOldPassword(int userId, String oldPassword) {

        String sql = "SELECT password FROM users WHERE user_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("password").equals(oldPassword);
            }
            return false;

        } catch (SQLException e) {
            throw new RuntimeException("Error verifying password", e);
        }
    }

    @Override
    public void changePassword(int userId, String newPassword) {

        String sql = "UPDATE users SET password=? WHERE user_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error changing password", e);
        }
    }



}


