package com.chatapp.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    // OTP yuborish
    public void sendOtp(String toEmail, String code, String type) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);

            if (type.equals("REGISTER")) {
                message.setSubject("ChatApp — Ro'yxatdan o'tish kodi");
                message.setText(
                        "Salom!\n\n" +
                                "Ro'yxatdan o'tish kodingiz: " + code + "\n\n" +
                                "Kod 2 daqiqa davomida amal qiladi.\n\n" +
                                "Agar siz ro'yxatdan o'tmagan bo'lsangiz, " +
                                "bu xabarni e'tiborsiz qoldiring."
                );
            } else {
                message.setSubject("ChatApp — Parolni tiklash kodi");
                message.setText(
                        "Salom!\n\n" +
                                "Parolni tiklash kodingiz: " + code + "\n\n" +
                                "Kod 2 daqiqa davomida amal qiladi.\n\n" +
                                "Agar siz parolni tiklamoqchi bo'lmagan bo'lsangiz, " +
                                "bu xabarni e'tiborsiz qoldiring."
                );
            }

            mailSender.send(message);
            log.info("OTP yuborildi: {}", toEmail);

        } catch (Exception e) {
            log.error("Email yuborishda xato: {}", e.getMessage());
            throw new RuntimeException("Email yuborishda xato");
        }
    }
}