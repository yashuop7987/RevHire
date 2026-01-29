package com.org.application.dao;

import com.org.application.model.Employer;

public interface EmployerDao {

    String saveEmployer(Employer employer);
    void updateEmployer(Employer employer,int id);
    Employer viewProfile(int id);
    int getEmployerIdByUserId(int userId);
    int getUserIdByEmployerId(int employerId);

}
