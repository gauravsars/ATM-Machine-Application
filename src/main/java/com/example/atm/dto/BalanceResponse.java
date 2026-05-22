package com.example.atm.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BalanceResponse(
        String accountNumber,
        String holderName,
        BigDecimal balance,
        LocalDateTime checkedAt
) {
}
