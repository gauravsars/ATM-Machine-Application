package com.example.atm.mapper;

import com.example.atm.dto.TransactionResponse;
import com.example.atm.entity.AtmTransaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionResponse toResponse(AtmTransaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAccount().getAccountNumber(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getBalanceAfterTransaction(),
                transaction.getCreatedAt()
        );
    }
}
