package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenOperationException extends AtmException {

    public ForbiddenOperationException() {
        super("You are not allowed to access this account", HttpStatus.FORBIDDEN);
    }
}
