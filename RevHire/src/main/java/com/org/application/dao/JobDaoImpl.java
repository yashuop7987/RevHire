package com.org.application.dao;


import com.org.application.exception.ErrorCreatingJob;
import com.org.application.exception.ErrorInFetchingJobs;

import com.org.application.model.Job;
import com.org.application.util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class JobDaoImpl implements JobDao{
    @Override
    public void createJob(Job job, int employerId) {

        String query = """
        INSERT INTO jobs
        (employer_id, title, description, job_type, skills,
         location, salary, experience, deadline, status)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, employerId);
            pst.setString(2, job.getTitle());
            pst.setString(3, job.getDescription());
            pst.setString(4, job.getJobType());
            pst.setString(5, job.getSkills());
            pst.setString(6, job.getLocation());
            pst.setDouble(7, job.getSalary());
            pst.setInt(8, job.getExperience());
            pst.setDate(9, job.getDeadline()); // java.sql.Date
            pst.setString(10, "OPEN");

            pst.executeUpdate();
            System.out.println("✅ Job Posted Successfully.");

        } catch (SQLException e) {
            e.printStackTrace(); // IMPORTANT

            throw new ErrorCreatingJob("Error in creating job");


        }
    }

    @Override
    public List<Job> getJobs() {

        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setJobType(rs.getString("job_type"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setExperience(rs.getInt("experience"));
                job.setDeadline(rs.getDate("deadline"));
                job.setStatus(rs.getString("status"));
                job.setCompany_name(rs.getString("company_name"));
                jobs.add(job);
            }

        } catch (SQLException e) {

            throw new ErrorInFetchingJobs("Error fetching jobs");
        }
        return jobs;
    }

    @Override
    public List<Job> getJobsByEmployerId(int userId) {

        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs where employer_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setInt(1,userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setJobType(rs.getString("job_type"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setExperience(rs.getInt("experience"));
                job.setDeadline(rs.getDate("deadline"));
                job.setStatus(rs.getString("status"));
                job.setCompany_name(rs.getString("company_name"));
                jobs.add(job);
            }

        } catch (SQLException e) {

            throw new ErrorInFetchingJobs("Error fetching job");
        }
        return jobs;
    }


    @Override
    public void updateJob(Job job) {

        String sql = "UPDATE jobs SET title=?, description=?, job_type=?, skills=?, " +
                "location=?, salary=?, experience=?, deadline=? , company_name=? WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getDescription());
            ps.setString(3, job.getJobType());
            ps.setString(4, job.getSkills());
            ps.setString(5, job.getLocation());
            ps.setDouble(6, job.getSalary());
            ps.setInt(7, job.getExperience());
            ps.setDate(8, job.getDeadline());
            ps.setInt(10, job.getId());
            ps.setString(9,job.getCompany_name());

            ps.executeUpdate();
            System.out.println("updated successfully");
        } catch (SQLException e) {
            throw new RuntimeException("Error updating job", e);
        }
    }


    @Override
    public void closeOpenJob(int jobId,String status) {

        String sql = "UPDATE jobs SET status='?' WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ps.setString(2,status);
           int rows= ps.executeUpdate();
           if(rows>0)
           {
               System.out.println("Status updated for the job.");
           }

        } catch (SQLException e) {
            throw new RuntimeException("Error closing job", e);
        }
    }

    @Override
    public void deleteJobByJobId(int jobId) {
        String sql = "DELETE from jobs WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
           int i=ps.executeUpdate();
          if(i>0)
          {
              System.out.println("Deleted Successfully");
          }
        } catch (SQLException e) {
            throw new RuntimeException("Error closing job", e);
        }
    }


    @Override
    public Job getJobById(int employerId) {

        String sql = "SELECT * FROM jobs WHERE employer_id=?";
        Job job = null;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setJobType(rs.getString("job_type"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setExperience(rs.getInt("experience"));
                job.setDeadline(rs.getDate("deadline"));
                job.setStatus(rs.getString("status"));
                job.setDeadline(rs.getDate("deadline"));
                return job;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching job", e);
        }
        return null;
    }
    @Override
    public List<Job> getJobsByName(String jobName) {

        List<Job> jobList = new ArrayList<>();

        String sql = "SELECT * FROM jobs WHERE title LIKE ? AND status = 'OPEN'";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + jobName + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setSkills(rs.getString("skills"));
                job.setExperience(rs.getInt("experience"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobType(rs.getString("job_type"));
                job.setStatus(rs.getString("status"));
                job.setDeadline(rs.getDate("deadline"));

                jobList.add(job);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching jobs by name", e);
        }

        return jobList;
    }
    @Override
    public List<Job> searchJobsByLocation(String location) {

        List<Job> jobs = new ArrayList<>();

        String sql = """
        SELECT * FROM jobs
        WHERE status = 'OPEN'
        AND location LIKE ?
        """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + location + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobType(rs.getString("job_type"));
                job.setStatus(rs.getString("status"));
                job.setCompany_name(rs.getString("company_name"));
                job.setDeadline(rs.getDate("deadline"));
                jobs.add(job);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error searching jobs by location", e);
        }

        return jobs;
    }

    @Override
    public List<Job> searchJobsByExperience(int experience) {

        List<Job> jobs = new ArrayList<>();

        String sql = """
        SELECT * FROM jobs
        WHERE status = 'OPEN'
        AND experience LIKE ?
        """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + experience + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobType(rs.getString("job_type"));
                job.setStatus(rs.getString("status"));
                job.setCompany_name(rs.getString("company_name"));
                job.setExperience(rs.getInt("experience"));
                job.setDeadline(rs.getDate("deadline"));
                jobs.add(job);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error searching jobs by Experience", e);
        }

        return jobs;
    }

    @Override
    public List<Job> searchJobsByCompanyName(String name) {

        List<Job> jobs = new ArrayList<>();

        String sql = """
        SELECT * FROM jobs
        WHERE status = 'OPEN'
        AND company_name LIKE ?
        """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setJobType(rs.getString("job_type"));
                job.setStatus(rs.getString("status"));
                job.setCompany_name(rs.getString("company_name"));
                job.setExperience(rs.getInt("experience"));
                job.setDeadline(rs.getDate("deadline"));
                jobs.add(job);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error searching jobs by Company Name", e);
        }

        return jobs;
    }

    @Override
    public Job getJobByJobId(int jobId) {
        String sql = "SELECT * FROM jobs WHERE id=?";
        Job job = null;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                job = new Job();
                job.setId(rs.getInt("id"));
                job.setEmployerId(rs.getInt("employer_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setJobType(rs.getString("job_type"));
                job.setSkills(rs.getString("skills"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getDouble("salary"));
                job.setExperience(rs.getInt("experience"));
                job.setDeadline(rs.getDate("deadline"));
                job.setStatus(rs.getString("status"));
                job.setCompany_name(rs.getString("company_name"));
                return job;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching job", e);
        }
        return null;
    }

    @Override
    public int getEmployerIdByJobId(int jobId) {
        String sql = "SELECT employer_id FROM jobs WHERE id=?";
        Job job = null;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id= rs.getInt("employer_id");
                return id;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching job", e);
        }

        return 0;
    }
}
