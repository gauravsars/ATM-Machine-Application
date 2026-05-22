package com.example.atm.exception;

import org.springframework.http.HttpStatus;

public abstract class AtmException extends RuntimeException {

    private final HttpStatus status;

    protected AtmException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
