package com.admin.service;

import com.admin.entity.RefreshToken;
import com.admin.entity.User;
import com.admin.repository.RefreshTokenRepository;
import com.admin.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    private final UserRepository userRepository;

    private final JwtService jwtService;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository,
                               UserRepository userRepository,
                               JwtService jwtService) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public RefreshToken createRefreshToken(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();

        RefreshToken refreshToken = new RefreshToken();
//        refreshToken.setId(UUID.randomUUID());
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setUser(user);
        refreshToken.setExpiredDate(LocalDateTime.now().plusDays(7));
        refreshToken.setIsRevoked(false);

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyToken(String token) {

        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid Refresh Token"));

        if (refreshToken.getIsRevoked()) {
            throw new RuntimeException("Token revoked");
        }

        if (refreshToken.getExpiredDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expired");
        }

        return refreshToken;
    }

    public RefreshToken logout(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token).orElseThrow();
        refreshToken.setIsRevoked(true);
        return refreshTokenRepository.save(refreshToken);
    }

}
