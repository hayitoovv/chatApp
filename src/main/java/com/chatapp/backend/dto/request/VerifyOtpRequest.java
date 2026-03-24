package com.chatapp.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class VerifyOtpRequest {

    @NotBlank(message = "email bosh bolmasin")
    @Email
    private String email;

    @NotBlank
    @Size(min = 6, max = 6, message = "Kod 6 ta raqam")
    private String code;
}
