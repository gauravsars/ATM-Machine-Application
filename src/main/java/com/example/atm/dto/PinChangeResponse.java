package com.example.atm.dto;

import java.time.LocalDateTime;

public record PinChangeResponse(
        String accountNumber,
        String message,
        LocalDateTime changedAt
) {
}
