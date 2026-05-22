package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class InsufficientFundsException extends AtmException {

    public InsufficientFundsException() {
        super("Insufficient funds for this withdrawal", HttpStatus.BAD_REQUEST);
    }
}
