package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public class AccountNotFoundException extends AtmException {

    public AccountNotFoundException(String accountNumber) {
        super("Account not found: " + accountNumber, HttpStatus.NOT_FOUND);
    }
}
