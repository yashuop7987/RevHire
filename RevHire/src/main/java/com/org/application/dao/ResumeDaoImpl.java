package com.org.application.dao;

import com.org.application.exception.ResumeAlreadyExists;
import com.org.application.exception.ResumeNotFound;
import com.org.application.model.Resume;
import com.org.application.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResumeDaoImpl implements ResumeDao{
    @Override
    public void createResume(Resume resume,int id) {

        String query = "Insert into resumes (job_seeker_id,objective,education,experience,skills,projects) values(?,?,?,?,?,?)";

        try(Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(query)){
            pst.setInt(1,id);
            pst.setString(2,resume.getObjective());
            pst.setString(3,resume.getEducation());
            pst.setString(4,resume.getExperience());
            pst.setString(5,resume.getSkills());
            pst.setString(6,resume.getProjects());
            pst.executeUpdate();
        }catch (SQLException e)
        {
            System.out.println(e);
        }
        System.out.println("resume created successfully.");
    }

    @Override
    public Resume viewResume(int resumeId) {
         String q = "select * from resumes where resume_id=?";
         Resume resume = new Resume();
         try(Connection con = DbConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(q))
         {   pst.setInt(1,resumeId);
             ResultSet rs = pst.executeQuery();
             if(!rs.next())
             {
                 throw new ResumeNotFound("Resume not found");
             }
                 resume.setProjects(rs.getString("projects"));
                 resume.setSkills(rs.getString("skills"));
                 resume.setEducation(rs.getString("education"));
                 resume.setExperience(rs.getString("experience"));
                 resume.setObjective(rs.getString("objective"));
                 resume.setResume_id(rs.getInt("resume_id"));


         }catch (SQLException e)
         {
             System.out.println(e);
         }
         return resume;
    }

    @Override
    public void updateResume(Resume resume) {
        String sql = "UPDATE resumes SET objective=?, education=?, experience=?, skills=?, projects=? " +
                "WHERE job_seeker_id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, resume.getObjective());
            ps.setString(2, resume.getEducation());
            ps.setString(3, resume.getExperience());
            ps.setString(4, resume.getSkills());
            ps.setString(5, resume.getProjects());
            ps.setInt(6, resume.getJobSeeker_id());

            int rows = ps.executeUpdate();


            if (rows == 0) {
                throw new ResumeNotFound("Resume does not exist to update");
            }
            System.out.println("resume updated successfully");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Resume> getResumesByJobSeekerId(int jobSeekerId) {
        String query = "select * from resumes where job_seeker_id=?";

        try(Connection con = DbConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1,jobSeekerId);
            ResultSet rs = pst.executeQuery();
            List<Resume> resumes = new ArrayList<>();

            while (rs.next())
            {Resume res = new Resume();
                res.setResume_id(rs.getInt("resume_id"));
                res.setSkills(rs.getString("skills"));
                res.setObjective(rs.getString("objective"));
                res.setExperience(rs.getString("experience"));
                res.setProjects(rs.getString("projects"));
                res.setEducation(rs.getString("education"));
                resumes.add(res);

            }
            return resumes;
        }catch (SQLException e)
        {
            System.out.println(e);
        }
        return null;
    }
}
