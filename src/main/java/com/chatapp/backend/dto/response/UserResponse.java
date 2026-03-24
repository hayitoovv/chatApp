package com.chatapp.backend.dto.response;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UserResponse {
    private UUID id;
    private String username;
    private String email;
    private String phone;
    private String avatarUrl;
    private boolean online;
    private LocalDateTime lastSeen;
}