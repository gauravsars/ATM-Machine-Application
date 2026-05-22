package com.example.atm.service.impl;

import com.example.atm.dto.AuthResponse;
import com.example.atm.dto.LoginRequest;
import com.example.atm.dto.RegisterRequest;
import com.example.atm.entity.AppUser;
import com.example.atm.entity.UserRole;
import com.example.atm.exception.DuplicateUserException;
import com.example.atm.repository.AppUserRepository;
import com.example.atm.security.JwtService;
import com.example.atm.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthServiceImpl(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService
    ) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        String username = normalizeUsername(request.username());
        if (appUserRepository.existsByUsername(username)) {
            throw new DuplicateUserException(username);
        }

        AppUser appUser = new AppUser(
                username,
                request.fullName().trim(),
                passwordEncoder.encode(request.password()),
                UserRole.CUSTOMER
        );

        AppUser savedUser = appUserRepository.save(appUser);
        return buildAuthResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String username = normalizeUsername(request.username());
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                username,
                request.password()
        ));

        AppUser appUser = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Authenticated user was not found"));

        return buildAuthResponse(appUser);
    }

    private AuthResponse buildAuthResponse(AppUser appUser) {
        String token = jwtService.generateToken(appUser);
        return new AuthResponse(
                "Bearer",
                token,
                jwtService.getExpiresAt(token),
                appUser.getUsername(),
                appUser.getRole()
        );
    }

    private String normalizeUsername(String username) {
        return username.trim().toLowerCase();
    }
}
