package com.cms.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.PasswordResetToken;
import com.cms.repository.PasswordResetTokenRepository;

@Service
public class PasswordResetService {

    private final PasswordResetTokenRepository passwordResetTokenRepository;


    public PasswordResetService(PasswordResetTokenRepository passwordResetTokenRepository) {
        this.passwordResetTokenRepository = passwordResetTokenRepository;
    }


    public Optional<PasswordResetToken> getToken(String token) {
        return passwordResetTokenRepository.findByToken(token);
    }


    public Optional<PasswordResetToken> getTokenByUser(Long userId) {
        return passwordResetTokenRepository.findByUserId(userId);
    }


    public PasswordResetToken saveToken(PasswordResetToken resetToken) {
        return passwordResetTokenRepository.save(resetToken);
    }


    public void deleteTokenByUser(Long userId) {
        passwordResetTokenRepository.deleteByUserId(userId);
    }


    public void deleteToken(Long id) {
        passwordResetTokenRepository.deleteById(id);
    }

}