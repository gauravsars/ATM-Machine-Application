package com.example.atm.config;

import com.example.atm.entity.Account;
import com.example.atm.entity.AppUser;
import com.example.atm.entity.UserRole;
import com.example.atm.repository.AccountRepository;
import com.example.atm.repository.AppUserRepository;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(
            AccountRepository accountRepository,
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.accountRepository = accountRepository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        AppUser demoUser = appUserRepository.findByUsername("demo")
                .orElseGet(() -> appUserRepository.save(new AppUser(
                        "demo",
                        "Demo User",
                        passwordEncoder.encode("password123"),
                        UserRole.CUSTOMER
                )));

        if (!accountRepository.existsByAccountNumber("1001001001")) {
            Account demoAccount = new Account(
                    "1001001001",
                    "Demo User",
                    new BigDecimal("10000.00"),
                    passwordEncoder.encode("1234"),
                    demoUser
            );

            accountRepository.save(demoAccount);
        }
    }
}
