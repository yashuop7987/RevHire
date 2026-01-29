package com.org.application.service;

import com.org.application.dao.ResumeDaoImpl;
import com.org.application.model.Resume;

import java.util.List;

public class ResumeService {
    private ResumeDaoImpl resumeDao = new ResumeDaoImpl();
    public List<Resume> getResumesByJobSeekerId(int jobSeekerId){
       return resumeDao.getResumesByJobSeekerId(jobSeekerId);
    }
    public void addResume(Resume resume, int id) {
        resumeDao.createResume(resume, id);
    }
    public Resume viewResume(int resumeId) {
        return resumeDao.viewResume(resumeId);
    }
    public void updateResume(Resume resume) {
        resumeDao.updateResume(resume);
    }
}
