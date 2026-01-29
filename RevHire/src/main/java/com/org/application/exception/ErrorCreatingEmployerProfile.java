package com.org.application.exception;

public class ErrorCreatingEmployerProfile extends RuntimeException{
    public ErrorCreatingEmployerProfile(String s)
    {
        super(s);
    }
}
