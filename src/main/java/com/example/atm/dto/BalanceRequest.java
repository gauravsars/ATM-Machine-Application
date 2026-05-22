package com.example.atm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record BalanceRequest(
        @NotBlank(message = "Account number is required")
        String accountNumber,

        @NotBlank(message = "PIN is required")
        @Pattern(regexp = "\\d{4,6}", message = "PIN must contain 4 to 6 digits")
        String pin
) {
}
