package com.example.atm.service.impl;

import com.example.atm.dto.AccountResponse;
import com.example.atm.dto.CreateAccountRequest;
import com.example.atm.dto.TransactionResponse;
import com.example.atm.entity.Account;
import com.example.atm.entity.AppUser;
import com.example.atm.exception.AccountNotFoundException;
import com.example.atm.exception.DuplicateAccountException;
import com.example.atm.mapper.AccountMapper;
import com.example.atm.mapper.TransactionMapper;
import com.example.atm.repository.AccountRepository;
import com.example.atm.repository.TransactionRepository;
import com.example.atm.security.AccountAuthorizationService;
import com.example.atm.security.CurrentUserService;
import com.example.atm.service.AccountService;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AccountMapper accountMapper;
    private final TransactionMapper transactionMapper;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserService currentUserService;
    private final AccountAuthorizationService accountAuthorizationService;

    public AccountServiceImpl(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            AccountMapper accountMapper,
            TransactionMapper transactionMapper,
            PasswordEncoder passwordEncoder,
            CurrentUserService currentUserService,
            AccountAuthorizationService accountAuthorizationService
    ) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.accountMapper = accountMapper;
        this.transactionMapper = transactionMapper;
        this.passwordEncoder = passwordEncoder;
        this.currentUserService = currentUserService;
        this.accountAuthorizationService = accountAuthorizationService;
    }

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {
        if (accountRepository.existsByAccountNumber(request.accountNumber())) {
            throw new DuplicateAccountException(request.accountNumber());
        }

        AppUser owner = currentUserService.getCurrentUser();
        Account account = new Account(
                request.accountNumber(),
                request.holderName().trim(),
                request.openingBalance().setScale(2, RoundingMode.HALF_UP),
                passwordEncoder.encode(request.pin()),
                owner
        );

        return accountMapper.toResponse(accountRepository.save(account));
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
        accountAuthorizationService.verifyCanAccess(account);

        return accountMapper.toResponse(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactions(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
        accountAuthorizationService.verifyCanAccess(account);

        return transactionRepository.findByAccountAccountNumberOrderByCreatedAtDesc(accountNumber)
                .stream()
                .map(transactionMapper::toResponse)
                .toList();
    }
}
