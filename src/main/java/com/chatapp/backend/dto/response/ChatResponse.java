package com.chatapp.backend.dto.response;

import com.chatapp.backend.entity.enums.ChatType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class ChatResponse {
    private UUID id;
    private ChatType type;
    private String name;
    private String avatarUrl;
    private String lastMessage;
    private int unreadCount;
    private List<UserResponse> members;
    private LocalDateTime createdAt;

}
