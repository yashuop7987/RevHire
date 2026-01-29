package com.org.application.exception;

public class ProfileAlreadyExists extends RuntimeException{

    public ProfileAlreadyExists(String s)
    {
        super(s);
    }

}
