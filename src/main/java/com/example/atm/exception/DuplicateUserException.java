package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class DuplicateUserException extends AtmException {

    public DuplicateUserException(String username) {
        super("Username already exists: " + username, HttpStatus.CONFLICT);
    }
}
