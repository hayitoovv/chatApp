package com.chatapp.backend.service;

import com.chatapp.backend.exception.AppException;
import com.chatapp.backend.entity.OtpCode;
import com.chatapp.backend.entity.enums.OtpType;
import com.chatapp.backend.repository.OtpCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpCodeRepository otpCodeRepository;
    private final EmailService emailService;

    // OTP yaratish va yuborish
    @Transactional
    public void sendOtp(String email, OtpType type) {

        // Oldingi OTP larni o'chirish
        otpCodeRepository.deleteAllByEmailAndOtpType(email, type);

        // 6 xonali kod yaratish
        String code = generateCode();

        // DBga saqlash
        OtpCode otpCode = OtpCode.builder()
                .email(email)
                .code(code)
                .otpType(type)
                .expiresAt(LocalDateTime.now().plusMinutes(2))
                .used(false)
                .build();

        otpCodeRepository.save(otpCode);

        // Email yuborish
        emailService.sendOtp(email, code, type.name());
    }

    // OTP tekshirish
    @Transactional
    public void verifyOtp(String email, String code, OtpType type) {

        OtpCode otpCode = otpCodeRepository
                .findByEmailAndCodeAndOtpTypeAndUsedFalse(email, code, type)
                .orElseThrow(() ->
                        AppException.badRequest("Kod noto'g'ri yoki muddati tugagan"));

        // Muddat tekshirish
        if (otpCode.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw AppException.badRequest("Kod muddati tugagan");
        }

        // Ishlatilgan deb belgilash
        otpCode.setUsed(true);
        otpCodeRepository.save(otpCode);
    }

    // 6 xonali random kod
    private String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }
}