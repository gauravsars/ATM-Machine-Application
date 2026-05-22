package com.example.atm.dto;

import com.example.atm.entity.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        String accountNumber,
        TransactionType transactionType,
        BigDecimal amount,
        BigDecimal balanceAfterTransaction,
        LocalDateTime createdAt
) {
}
