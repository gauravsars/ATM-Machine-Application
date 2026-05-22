package com.example.atm.service;

import com.example.atm.dto.AuthResponse;
import com.example.atm.dto.LoginRequest;
import com.example.atm.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
