package com.chatapp.backend.dto.request;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "user name bo'sh bo'lmasin")
    @Size(min=3,max = 30)
    private String username;

    @NotBlank(message = "Email bo'sh bo'lmasin")
    @Email
    private String Email;

    @NotBlank(message = "Telefon bo'sh bo'lmasin")
    private String phone;

    @NotBlank(message = "parol bo'sh bo'lmasin")
    @Size(min = 6 , message = "parol kamida 6 ta belgi")
    private String password;

}
