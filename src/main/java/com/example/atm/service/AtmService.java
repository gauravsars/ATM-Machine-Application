package com.example.atm.service;

import com.example.atm.dto.BalanceRequest;
import com.example.atm.dto.BalanceResponse;
import com.example.atm.dto.ChangePinRequest;
import com.example.atm.dto.DepositRequest;
import com.example.atm.dto.PinChangeResponse;
import com.example.atm.dto.TransactionResponse;
import com.example.atm.dto.WithdrawRequest;

public interface AtmService {

    TransactionResponse deposit(DepositRequest request);

    TransactionResponse withdraw(WithdrawRequest request);

    BalanceResponse checkBalance(BalanceRequest request);

    PinChangeResponse changePin(ChangePinRequest request);
}
