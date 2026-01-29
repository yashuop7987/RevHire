package com.org.application.dao;

import com.org.application.exception.ProfileAlreadyExists;
import com.org.application.exception.ProfileNotExistsForId;
import com.org.application.model.Job;
import com.org.application.model.JobSeeker;
import com.org.application.model.Resume;
import com.org.application.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JobSeekerDaoImpl implements JobSeekerDao{

    @Override
    public void createProfile(JobSeeker jobSeeker,int userId) {
        String query = "select * from job_seekers where user_id=?";
        String query1 = "Insert into job_seekers (user_id,email,first_name,last_name,contact_number,address) values(?,?,?,?,?,?)";
        try(Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1,userId);
            ResultSet rs = pst.executeQuery();
            if(rs.next())
            {
                throw new ProfileAlreadyExists("profile already exists");
            }

            try(PreparedStatement pst1 = con.prepareStatement(query1)) {
                pst1.setInt(1,userId);
                pst1.setString(2,jobSeeker.getEmail());
                pst1.setString(3,jobSeeker.getFirst_Name());
                pst1.setString(4,jobSeeker.getLast_Name());
                pst1.setString(5,jobSeeker.getContact_Number());
                pst1.setString(6,jobSeeker.getAddress());
                pst1.executeUpdate();
                System.out.println("profile added successfully");
            }
        }catch (SQLException e)
        {
            System.out.println(e);
        }
    }


    public void updateProfile(JobSeeker js)
    {
        String sql = "UPDATE job_seekers SET " +
                "email=?, first_name=?, last_name=?, contact_number=?, address=? " +
                "WHERE user_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, js.getEmail());
            ps.setString(2, js.getFirst_Name());
            ps.setString(3, js.getLast_Name());
            ps.setString(4, js.getContact_Number());
            ps.setString(5, js.getAddress());
            ps.setInt(6, js.getUser_id());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Update failed", e);
        }
    }

    @Override
    public JobSeeker getProfile(int userId) {
        String sql = "SELECT * FROM job_seekers WHERE user_id = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JobSeeker js = new JobSeeker();
                js.setUser_id(userId);
                js.setEmail(rs.getString("email"));
                js.setFirst_Name(rs.getString("first_name"));
                js.setLast_Name(rs.getString("last_name"));
                js.setContact_Number(rs.getString("contact_number"));
                js.setAddress(rs.getString("address"));
                return js;
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public int getJobSeekerIdByUserId(int userId) {

        String sql = "SELECT id FROM job_seekers WHERE user_id = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }
            throw new RuntimeException("Job seeker profile not created");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getUserIdByJobseekerID(int jobSeekerId) {
        String sql = "SELECT user_Id FROM job_seekers WHERE id = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobSeekerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }
            throw new RuntimeException("Job seeker profile not created");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

