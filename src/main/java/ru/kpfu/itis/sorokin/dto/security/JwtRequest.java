package ru.kpfu.itis.sorokin.dto.security;

public record JwtRequest(
        String login,
        String password
) {}
