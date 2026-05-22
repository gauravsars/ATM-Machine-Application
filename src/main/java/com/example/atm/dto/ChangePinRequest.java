package com.example.atm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ChangePinRequest(
        @NotBlank(message = "Account number is required")
        String accountNumber,

        @NotBlank(message = "Old PIN is required")
        @Pattern(regexp = "\\d{4,6}", message = "Old PIN must contain 4 to 6 digits")
        String oldPin,

        @NotBlank(message = "New PIN is required")
        @Pattern(regexp = "\\d{4,6}", message = "New PIN must contain 4 to 6 digits")
        String newPin
) {
}
