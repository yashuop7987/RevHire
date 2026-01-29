package com.org.application.dao;

import com.org.application.model.JobApplication;
import com.org.application.model.JobSeeker;
import com.org.application.model.Resume;
import com.org.application.util.DbConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class JobApplicationDaoImpl implements JobApplicationDao {

    @Override
    public void applyJob(JobApplication app) {
        String checkSql =
                "SELECT id FROM job_applications WHERE job_id=? AND job_seeker_id=?";

        String insertSql =
                "INSERT INTO job_applications (job_id, job_seeker_id, resume_id, cover_letter, status) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DbConnection.getConnection()) {

            // check duplicate apply
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, app.getJobId());
            checkPs.setInt(2, app.getJobSeekerId());
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                throw new RuntimeException("You already applied for this job");
            }

            PreparedStatement ps = con.prepareStatement(insertSql);
            ps.setInt(1, app.getJobId());
            ps.setInt(2, app.getJobSeekerId());
            ps.setInt(3, app.getResumeId());
            ps.setString(4, app.getCoverLetter());
            ps.setString(5, app.getStatus());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void withdrawJob(int applicationId, int jobSeekerId, String reason)
    {

        String checkSql =
                "SELECT status FROM job_applications WHERE id=? AND job_seeker_id=?";

        String updateSql =
                "UPDATE job_applications SET status='WITHDRAWN', comments=? WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkSql)) {

            checkPs.setInt(1, applicationId);
            checkPs.setInt(2, jobSeekerId);
            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                throw new RuntimeException("Application not found");
            }

            String status = rs.getString("status");
            if ("REJECTED".equalsIgnoreCase(status)) {
                throw new RuntimeException("Cannot withdraw rejected application");
            }

            try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
                updatePs.setString(1, reason);
                updatePs.setInt(2, applicationId);
                updatePs.executeUpdate();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error withdrawing application", e);
        }

    }

    public List<JobApplication> getApplicationsByJobSeeker(int jobSeekerId) {

        List<JobApplication> list = new ArrayList<>();

        String sql =
                "SELECT ja.id, ja.job_id, j.title, ja.status, ja.applied_date " +
                        "FROM job_applications ja " +
                        "JOIN jobs j ON ja.job_id = j.id " +
                        "WHERE ja.job_seeker_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobSeekerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                JobApplication ja = new JobApplication();
                ja.setId(rs.getInt("id"));
                ja.setJobId(rs.getInt("job_id"));
                ja.setStatus(rs.getString("status"));
                ja.setAppliedDate(rs.getString("applied_date"));
                ja.setJobTitle(rs.getString("title"));

                list.add(ja);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching applications", e);
        }
        return list;
    }

    @Override
    public void updateApplicationStatus(int applicationId, String status, String comments) {
        String sql = """
            UPDATE job_applications
            SET status = ?, comments = ?
            WHERE id = ?
            """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, comments);
            ps.setInt(3, applicationId);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.out.println("❌ Application not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void bulkUpdateStatus(List<Integer> applicationIds, String status, String comments) {
        String sql = """
            UPDATE job_applications
            SET status = ?, comments = ?
            WHERE id = ?
            """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (Integer appId : applicationIds) {
                ps.setString(1, status);
                ps.setString(2, comments);
                ps.setInt(3, appId);
                ps.addBatch();
            }

            ps.executeBatch();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<JobApplication> getApplicationsByJobId(int jobId) {
        List<JobApplication> list= new ArrayList<>();
        String sql = """
        SELECT 
            ja.id AS application_id,
            ja.applied_date,
            ja.status,
            ja.comments,

            js.id AS job_seeker_id,
            js.first_name,
            js.last_name,
            js.email,
            js.contact_number,

            r.resume_id,
            r.objective,
            r.education,
            r.experience,
            r.skills,
            r.projects
        FROM job_applications ja
        JOIN job_seekers js ON ja.job_seeker_id = js.id
        JOIN resumes r ON ja.resume_id = r.resume_id
        WHERE ja.job_id = ?
        ORDER BY ja.applied_date DESC
    """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                // Job Application
                JobApplication app = new JobApplication();
                app.setId(rs.getInt("application_id"));
                app.setAppliedDate(rs.getString("applied_date"));
                app.setStatus(rs.getString("status"));
                app.setComments(rs.getString("comments"));

                // Job Seeker
                JobSeeker js = new JobSeeker();
                js.setId(rs.getInt("job_seeker_id"));
                js.setFirst_Name(rs.getString("first_name"));
                js.setLast_Name(rs.getString("last_name"));
                js.setEmail(rs.getString("email"));
                js.setContact_Number(rs.getString("contact_number"));

                // Resume
                Resume resume = new Resume();
                resume.setResume_id(rs.getInt("resume_id"));
                resume.setObjective(rs.getString("objective"));
                resume.setEducation(rs.getString("education"));
                resume.setExperience(rs.getString("experience"));
                resume.setSkills(rs.getString("skills"));
                resume.setProjects(rs.getString("projects"));

                app.setJobSeeker(js);
                app.setResume(resume);

                list.add(app);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching applicants", e);
        }

        return list;

    }
    @Override
    public List<JobApplication> searchApplicants(Integer jobId, String skills, String education, Integer experience, String appliedDate) {
        List<JobApplication> list = new ArrayList<>();

        // Start with the base query
        StringBuilder sql = new StringBuilder("""
            SELECT ja.id, ja.job_id, ja.job_seeker_id,
                   ja.status, ja.applied_date,
                   r.skills, r.education, r.experience
            FROM job_applications ja
            JOIN resumes r ON ja.job_seeker_id = r.job_seeker_id
            WHERE 1=1
            """);
        if (jobId != null) sql.append(" AND ja.job_id = ?");
        if (skills != null && !skills.isEmpty()) sql.append(" AND r.skills LIKE ?");
        if (education != null && !education.isEmpty()) sql.append(" AND r.education LIKE ?");
        if (experience != null) sql.append(" AND r.experience >= ?");

        // FIX: Added TWO placeholders for the BETWEEN clause
        if (appliedDate != null && !appliedDate.isEmpty()) {
            sql.append(" AND ja.applied_date BETWEEN ? AND ?");
        }

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            int index = 1;

            if (jobId != null) ps.setInt(index++, jobId);

            if (skills != null && !skills.isEmpty())
                ps.setString(index++, "%" + skills + "%");

            if (education != null && !education.isEmpty())
                ps.setString(index++, "%" + education + "%");

            if (experience != null)
                ps.setInt(index++, experience);

            // FIX: Now setting two timestamps for the two '?' placeholders
            if (appliedDate != null && !appliedDate.isEmpty()) {
                LocalDate localDate = LocalDate.parse(appliedDate);

                // 00:00:00.0
                Timestamp start = Timestamp.valueOf(localDate.atStartOfDay());
                // 23:59:59.999999
                Timestamp end = Timestamp.valueOf(localDate.atTime(LocalTime.MAX));

                ps.setTimestamp(index++, start); // Maps to first '?' in BETWEEN
                ps.setTimestamp(index++, end);   // Maps to second '?' in BETWEEN
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                JobApplication app = new JobApplication();
                app.setId(rs.getInt("id"));
                app.setJobId(rs.getInt("job_id"));
                app.setJobSeekerId(rs.getInt("job_seeker_id"));
                app.setStatus(rs.getString("status"));
                app.setAppliedDate(rs.getString("applied_date"));

                // You can also map skills/education here if your model has those fields
                list.add(app);
            }

        } catch (SQLException e) {
            System.err.println("SQL Error in searchApplicants: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error parsing date: " + e.getMessage());
        }

        return list;
    }

    @Override
    public int getJobSeekerIdByApplicationId(int applicationId) {
        String sql = "SELECT job_seeker_id FROM job_applications WHERE id = ?";
        int jobSeekerId = -1; // Default to -1 to indicate 'not found'

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    jobSeekerId = rs.getInt("job_seeker_id");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching Job Seeker ID: " + e.getMessage());
        }
        return jobSeekerId;
    }

    @Override
    public boolean withdrawApplication(int applicationId) {

        String sql = """
        UPDATE job_applications
        SET status = 'WITHDRAWN'
        WHERE  id = ?
         AND status = 'APPLIED'
    """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error withdrawing application", e);
        }
    }

}

