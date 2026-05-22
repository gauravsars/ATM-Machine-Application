package com.example.atm.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotBlank(message = "Account number is required")
        @Pattern(regexp = "\\d{10,18}", message = "Account number must contain 10 to 18 digits")
        String accountNumber,

        @NotBlank(message = "Account holder name is required")
        @Size(max = 100, message = "Account holder name cannot exceed 100 characters")
        String holderName,

        @NotBlank(message = "PIN is required")
        @Pattern(regexp = "\\d{4,6}", message = "PIN must contain 4 to 6 digits")
        String pin,

        @NotNull(message = "Opening balance is required")
        @DecimalMin(value = "0.00", message = "Opening balance cannot be negative")
        @Digits(integer = 17, fraction = 2, message = "Opening balance can have up to 17 digits and 2 decimal places")
        BigDecimal openingBalance
) {
}
