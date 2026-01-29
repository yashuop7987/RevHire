package com.org.application.exception;

public class InvalidUsername extends RuntimeException{

    public InvalidUsername(String s)
    {
        super(s);
    }
}
