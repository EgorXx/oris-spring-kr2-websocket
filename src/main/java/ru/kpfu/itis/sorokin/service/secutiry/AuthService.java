package ru.kpfu.itis.sorokin.service.secutiry;

import jakarta.security.auth.message.AuthException;
import ru.kpfu.itis.sorokin.dto.security.JwtRefreshRequest;
import ru.kpfu.itis.sorokin.dto.security.JwtRequest;
import ru.kpfu.itis.sorokin.dto.security.JwtResponse;

public interface AuthService {
    JwtResponse login(JwtRequest jwtRequest);
    JwtResponse refreshToken(JwtRefreshRequest jwtRefreshRequest) throws AuthException;
    JwtResponse token(JwtRefreshRequest jwtRefreshRequest);
}
