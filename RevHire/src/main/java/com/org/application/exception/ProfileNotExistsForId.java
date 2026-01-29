package com.org.application.exception;

public class ProfileNotExistsForId extends  RuntimeException{
    public ProfileNotExistsForId(String s)
    {
        super(s);
    }
}
