package com.org.application.exception;

public class ErrorCreatingJob extends RuntimeException{
   public ErrorCreatingJob(String  s)
    {
        super(s);
    }
}
