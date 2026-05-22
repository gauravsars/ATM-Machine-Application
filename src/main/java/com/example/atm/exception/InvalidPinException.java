package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class InvalidPinException extends AtmException {

    public InvalidPinException() {
        super("Invalid PIN", HttpStatus.UNAUTHORIZED);
    }
}
