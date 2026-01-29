package com.org.application.dao;

import com.org.application.model.Resume;

import java.util.List;

public interface ResumeDao {
    public void createResume(Resume resume,int id);
    public Resume viewResume(int userId);
    public void updateResume(Resume resume);
      List<Resume> getResumesByJobSeekerId(int jobSeekerId);
}
