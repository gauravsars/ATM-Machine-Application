package com.example.atm.service;

import com.example.atm.dto.AccountResponse;
import com.example.atm.dto.CreateAccountRequest;
import com.example.atm.dto.TransactionResponse;
import java.util.List;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);

    AccountResponse getAccount(String accountNumber);

    List<TransactionResponse> getTransactions(String accountNumber);
}
