package com.example.atm.controller;

import com.example.atm.dto.BalanceRequest;
import com.example.atm.dto.BalanceResponse;
import com.example.atm.dto.ChangePinRequest;
import com.example.atm.dto.DepositRequest;
import com.example.atm.dto.PinChangeResponse;
import com.example.atm.dto.TransactionResponse;
import com.example.atm.dto.WithdrawRequest;
import com.example.atm.service.AtmService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/atm")
public class AtmController {

    private final AtmService atmService;

    public AtmController(AtmService atmService) {
        this.atmService = atmService;
    }

    @PostMapping("/deposit")
    public TransactionResponse deposit(@Valid @RequestBody DepositRequest request) {
        return atmService.deposit(request);
    }

    @PostMapping("/withdraw")
    public TransactionResponse withdraw(@Valid @RequestBody WithdrawRequest request) {
        return atmService.withdraw(request);
    }

    @PostMapping("/balance")
    public BalanceResponse checkBalance(@Valid @RequestBody BalanceRequest request) {
        return atmService.checkBalance(request);
    }

    @PutMapping("/pin")
    public PinChangeResponse changePin(@Valid @RequestBody ChangePinRequest request) {
        return atmService.changePin(request);
    }
}
