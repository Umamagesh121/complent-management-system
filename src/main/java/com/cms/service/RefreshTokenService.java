package com.cms.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.RefreshToken;
import com.cms.repository.RefreshTokenRepository;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;


    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }


    public Optional<RefreshToken> getToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }


    public Optional<RefreshToken> getTokenByUser(Long userId) {
        return refreshTokenRepository.findByUserId(userId);
    }


    public RefreshToken saveToken(RefreshToken refreshToken) {
        return refreshTokenRepository.save(refreshToken);
    }


    public void deleteTokenByUser(Long userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }


    public void deleteToken(Long id) {
        refreshTokenRepository.deleteById(id);
    }

}   