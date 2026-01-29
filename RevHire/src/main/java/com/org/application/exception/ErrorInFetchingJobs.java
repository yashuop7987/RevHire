package com.org.application.exception;

public class ErrorInFetchingJobs extends  RuntimeException{
    public ErrorInFetchingJobs(String s)
    {
        super(s);
    }
}
