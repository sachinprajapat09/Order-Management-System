package com.sachin.userservice.exception;

public class DuplicatEmailException  extends  RuntimeException{
    public DuplicatEmailException(String message){
        super(message);
    }
}
