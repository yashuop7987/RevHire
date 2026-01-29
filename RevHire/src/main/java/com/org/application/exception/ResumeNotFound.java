package com.org.application.exception;

import com.org.application.model.Resume;

public class ResumeNotFound  extends RuntimeException{
    public ResumeNotFound(String s)
    {
        super(s);
    }
}
