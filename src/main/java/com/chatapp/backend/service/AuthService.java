package com.chatapp.backend.service;

import com.chatapp.backend.dto.request.*;
import com.chatapp.backend.dto.response.*;
import com.chatapp.backend.exception.AppException;
import com.chatapp.backend.entity.User;
import com.chatapp.backend.entity.enums.OtpType;
import com.chatapp.backend.repository.UserRepository;
import com.chatapp.backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final OtpService otpService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    // 1 — Ro'yxatdan o'tish (1-qadam: OTP yuborish)
    @Transactional
    public void register(RegisterRequest request) {

        // Email band emasmi?
        if (userRepository.existsByEmail(request.getEmail())) {
            throw AppException.badRequest("Bu email band");
        }

        // Username band emasmi?
        if (userRepository.existsByUsername(request.getUsername())) {
            throw AppException.badRequest("Bu username band");
        }

        // Phone band emasmi?
        if (userRepository.existsByPhone(request.getPhone())) {
            throw AppException.badRequest("Bu telefon raqam band");
        }

        // OTP yuborish
        otpService.sendOtp(request.getEmail(), OtpType.REGISTER);
    }

    // 2 — OTP tasdiqlash va user yaratish
    @Transactional
    public AuthResponse verifyRegister(RegisterRequest request, String code) {

        // OTP tekshirish
        otpService.verifyOtp(request.getEmail(), code, OtpType.REGISTER);

        // User yaratish
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .emailVerified(true)
                .online(false)
                .build();

        userRepository.save(user);

        // Token yaratish
        return buildAuthResponse(user);
    }

    // 3 — Login
    @Transactional
    public AuthResponse login(LoginRequest request) {

        // User topish
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        AppException.badRequest("Email yoki parol noto'g'ri"));

        // Parol tekshirish
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw AppException.badRequest("Email yoki parol noto'g'ri");
        }

        // Email tasdiqlanganmi?
        if (!user.isEmailVerified()) {
            throw AppException.badRequest("Email tasdiqlanmagan");
        }

        // Online qilish
        user.setOnline(true);
        userRepository.save(user);

        return buildAuthResponse(user);
    }

    // 4 — Parolni tiklash (1-qadam: OTP yuborish)
    public void forgotPassword(String email) {

        // User bormi?
        if (!userRepository.existsByEmail(email)) {
            throw AppException.notFound("Bu email bilan user topilmadi");
        }

        otpService.sendOtp(email, OtpType.RESET_PASSWORD);
    }

    // 5 — Parolni tiklash (2-qadam: yangi parol)
    @Transactional
    public void resetPassword(ResetPasswordRequest request) {

        // OTP tekshirish
        otpService.verifyOtp(
                request.getEmail(),
                request.getCode(),
                OtpType.RESET_PASSWORD
        );

        // User topish
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        AppException.notFound("User topilmadi"));

        // Yangi parol saqlash
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    // 6 — Logout
    @Transactional
    public void logout(String email) {
        userRepository.findByEmail(email).ifPresent(user -> {
            user.setOnline(false);
            userRepository.save(user);
        });
    }

    // Token yaratish yordamchi metod
    private AuthResponse buildAuthResponse(User user) {
        String token = jwtUtil.generateToken(user.getId(), user.getEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getId());

        return AuthResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(UserResponse.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .phone(user.getPhone())
                        .avatarUrl(user.getAvatarUrl())
                        .online(user.isOnline())
                        .build())
                .build();
    }
}
