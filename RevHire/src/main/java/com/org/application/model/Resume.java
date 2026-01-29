package com.org.application.model;

public class Resume{
     private int resume_id;
     private int jobSeeker_id;
     private String objective;
     private String education;
     private String experience;
     private String skills;
     private String projects;

    public int getResume_id() {
        return resume_id;
    }

    public void setResume_id(int resume_id) {
        this.resume_id = resume_id;
    }

    public int getJobSeeker_id() {
        return jobSeeker_id;
    }

    public void setJobSeeker_id(int jobSeeker_id) {
        this.jobSeeker_id = jobSeeker_id;
    }

    public String getObjective() {
        return objective;
    }

    public void setObjective(String objective) {
        this.objective = objective;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getProjects() {
        return projects;
    }

    public void setProjects(String projects) {
        this.projects = projects;
    }
}
