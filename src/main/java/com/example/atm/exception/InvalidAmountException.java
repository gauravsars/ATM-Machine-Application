package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class InvalidAmountException extends AtmException {

    public InvalidAmountException() {
        super("Amount must be greater than zero", HttpStatus.BAD_REQUEST);
    }
}
