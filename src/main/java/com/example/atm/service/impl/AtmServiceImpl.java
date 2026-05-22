package com.example.atm.service.impl;

import com.example.atm.dto.BalanceRequest;
import com.example.atm.dto.BalanceResponse;
import com.example.atm.dto.ChangePinRequest;
import com.example.atm.dto.DepositRequest;
import com.example.atm.dto.PinChangeResponse;
import com.example.atm.dto.TransactionResponse;
import com.example.atm.dto.WithdrawRequest;
import com.example.atm.entity.Account;
import com.example.atm.entity.AtmTransaction;
import com.example.atm.entity.TransactionType;
import com.example.atm.exception.AccountNotFoundException;
import com.example.atm.exception.InsufficientFundsException;
import com.example.atm.exception.InvalidAmountException;
import com.example.atm.exception.InvalidPinException;
import com.example.atm.mapper.TransactionMapper;
import com.example.atm.repository.AccountRepository;
import com.example.atm.repository.TransactionRepository;
import com.example.atm.security.AccountAuthorizationService;
import com.example.atm.service.AtmService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AtmServiceImpl implements AtmService {

    private static final BigDecimal ZERO_AMOUNT = new BigDecimal("0.00");

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final PasswordEncoder passwordEncoder;
    private final AccountAuthorizationService accountAuthorizationService;

    public AtmServiceImpl(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            TransactionMapper transactionMapper,
            PasswordEncoder passwordEncoder,
            AccountAuthorizationService accountAuthorizationService
    ) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
        this.passwordEncoder = passwordEncoder;
        this.accountAuthorizationService = accountAuthorizationService;
    }

    @Override
    public TransactionResponse deposit(DepositRequest request) {
        Account account = getAccountForUpdate(request.accountNumber());
        accountAuthorizationService.verifyCanAccess(account);
        verifyPin(account, request.pin());

        BigDecimal amount = normalizeAmount(request.amount());
        account.deposit(amount);

        AtmTransaction transaction = saveTransaction(account, TransactionType.DEPOSIT, amount);
        return transactionMapper.toResponse(transaction);
    }

    @Override
    public TransactionResponse withdraw(WithdrawRequest request) {
        Account account = getAccountForUpdate(request.accountNumber());
        accountAuthorizationService.verifyCanAccess(account);
        verifyPin(account, request.pin());

        BigDecimal amount = normalizeAmount(request.amount());
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException();
        }

        account.withdraw(amount);

        AtmTransaction transaction = saveTransaction(account, TransactionType.WITHDRAWAL, amount);
        return transactionMapper.toResponse(transaction);
    }

    @Override
    public BalanceResponse checkBalance(BalanceRequest request) {
        Account account = getAccountForUpdate(request.accountNumber());
        accountAuthorizationService.verifyCanAccess(account);
        verifyPin(account, request.pin());

        saveTransaction(account, TransactionType.BALANCE_INQUIRY, ZERO_AMOUNT);
        return new BalanceResponse(
                account.getAccountNumber(),
                account.getHolderName(),
                account.getBalance(),
                LocalDateTime.now()
        );
    }

    @Override
    public PinChangeResponse changePin(ChangePinRequest request) {
        Account account = getAccountForUpdate(request.accountNumber());
        accountAuthorizationService.verifyCanAccess(account);
        verifyPin(account, request.oldPin());

        account.setPinHash(passwordEncoder.encode(request.newPin()));
        saveTransaction(account, TransactionType.PIN_CHANGE, ZERO_AMOUNT);

        return new PinChangeResponse(
                account.getAccountNumber(),
                "PIN changed successfully",
                LocalDateTime.now()
        );
    }

    private Account getAccountForUpdate(String accountNumber) {
        return accountRepository.findByAccountNumberForUpdate(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
    }

    private void verifyPin(Account account, String rawPin) {
        if (!passwordEncoder.matches(rawPin, account.getPinHash())) {
            throw new InvalidPinException();
        }
    }

    private BigDecimal normalizeAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException();
        }

        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    private AtmTransaction saveTransaction(Account account, TransactionType transactionType, BigDecimal amount) {
        AtmTransaction transaction = new AtmTransaction(
                account,
                transactionType,
                amount,
                account.getBalance()
        );
        return transactionRepository.save(transaction);
    }
}
