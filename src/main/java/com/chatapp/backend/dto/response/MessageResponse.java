
package com.chatapp.backend.dto.response;

import com.chatapp.backend.entity.enums.MessageType;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class MessageResponse {
    private UUID id;
    private UUID chatId;
    private UserResponse sender;
    private String content;
    private MessageType type;
    private String fileUrl;
    private String fileName;
    private Long fileSize;
    private MessageResponse replyTo;
    private LocalDateTime createdAt;
    private LocalDateTime deliveredAt;
    private LocalDateTime readAt;
}