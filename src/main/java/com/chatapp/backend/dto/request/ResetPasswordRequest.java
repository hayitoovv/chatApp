package com.chatapp.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResetPasswordRequest {

    @NotBlank(message = "Email bosh bolmasin")
    @Email
    private String email;

    @NotBlank
    @Size(max = 6,min = 6)
    private String code;

    @NotBlank
    @Size(min = 6, message = "Parol kamida 6 ta belgi")
    private String newPassword;
}
