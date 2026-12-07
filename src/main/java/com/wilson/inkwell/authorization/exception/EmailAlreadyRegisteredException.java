package com.wilson.inkwell.authorization.exception;

public class EmailAlreadyRegisteredException extends RuntimeException{

    public EmailAlreadyRegisteredException(String email) {
        super("The email " + email + " is already registered.");
    }
    
}
