package com.chatapp.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Email bo'sh bo'lmasin")
    @Email
    private String email;

    @NotBlank(message = "Parol bo'sh bo'lmasin")
    private String password;
}
