package com.example.atm.dto;

import com.example.atm.entity.UserRole;
import java.time.Instant;

public record AuthResponse(
        String tokenType,
        String accessToken,
        Instant expiresAt,
        String username,
        UserRole role
) {
}
