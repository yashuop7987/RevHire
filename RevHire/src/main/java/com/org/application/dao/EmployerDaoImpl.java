package com.org.application.dao;

import com.org.application.controller.UserController;
import com.org.application.exception.ErrorCreatingEmployerProfile;
import com.org.application.exception.ProfileNotExistsForId;
import com.org.application.model.Employer;
import com.org.application.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployerDaoImpl implements EmployerDao {

    public String saveEmployer(Employer employer) {

        String checkSql = "SELECT id FROM employers WHERE user_id = ?";
        String insertSql =
                "INSERT INTO employers " +
                        "(user_id, email, company_name, address, description, industry, website, location) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DbConnection.getConnection()) {


            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setInt(1, employer.getUser_id());
                ResultSet rs = checkPs.executeQuery();
                if (rs.next()) {
                    throw new ErrorCreatingEmployerProfile("Company profile already exists");
                }
            }

            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setInt(1, employer.getUser_id());
                ps.setString(2, employer.getEmail());
                ps.setString(3, employer.getCompanyName());
                ps.setString(4, employer.getAddress());
                ps.setString(5, employer.getDescription());
                ps.setString(6, employer.getIndustry());
                ps.setString(7, employer.getWebsite());
                ps.setString(8, employer.getLocation());

                ps.executeUpdate();
            }

            return " ✅ Profile created for company";

        } catch (ErrorCreatingEmployerProfile e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ErrorCreatingEmployerProfile("Error in Creating Profile");
        }


    }

    public void updateEmployer(Employer employer,int id){

        String sql = "UPDATE employers SET company_name=?, address=?, description=?, industry=?, website=?, location=? " +
                "WHERE user_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employer.getCompanyName());
            ps.setString(2, employer.getAddress());
            ps.setString(3, employer.getDescription());
            ps.setString(4, employer.getIndustry());
            ps.setString(5, employer.getWebsite());
            ps.setString(6, employer.getLocation());
            ps.setInt(7, id);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error updating employer profile", e);
        }
    }


    public Employer viewProfile(int id) {
        String sql1 = "select * from employers where user_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql1)) {

            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {

                // 1. Check if a row exists
                if (rs.next()) {
                    Employer e = new Employer();

                    // 2. Map the data (The cursor is already at the first row)
                    e.setUser_id(rs.getInt("user_id"));
                    e.setEmail(rs.getString("email"));
                    e.setCompanyName(rs.getString("company_name"));
                    e.setAddress(rs.getString("address"));
                    e.setDescription(rs.getString("description"));
                    e.setIndustry(rs.getString("industry"));
                    e.setWebsite(rs.getString("website"));
                    e.setLocation(rs.getString("location"));

                    return e;
                } else {
                    // 3. If rs.next() was false immediately, no row was found
                    throw new ProfileNotExistsForId("Profile not found for ID: " + id);
                }
            }
        } catch (SQLException e) {
            // Log the specific SQL error for debugging
            System.err.println("SQL Error: " + e.getMessage());
            throw new ProfileNotExistsForId("Database error during profile retrieval");
        }
    }

    @Override
    public int getEmployerIdByUserId(int userId) {
        String sql = "SELECT id FROM employers WHERE user_id = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }
            throw new RuntimeException("Employer profile not created");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getUserIdByEmployerId(int employerId) {
        String sql = "SELECT user_id FROM employers WHERE id = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }
            throw new RuntimeException("Employer profile not created");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
