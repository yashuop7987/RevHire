package com.org.application.exception;

public class UserNameAlreadyExists extends RuntimeException {

    public UserNameAlreadyExists(String s)
    {
        super(s);
    }

}
