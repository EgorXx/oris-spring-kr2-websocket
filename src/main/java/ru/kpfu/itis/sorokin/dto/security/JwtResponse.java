package ru.kpfu.itis.sorokin.dto.security;

public record JwtResponse(
        String accessToken,
        String  refreshToken
) {}
