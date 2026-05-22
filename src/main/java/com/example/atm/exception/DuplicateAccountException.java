package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class DuplicateAccountException extends AtmException {

    public DuplicateAccountException(String accountNumber) {
        super("Account already exists: " + accountNumber, HttpStatus.CONFLICT);
    }
}
