package com.chatapp.backend.dto.request;

import com.chatapp.backend.entity.enums.MessageType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class SendMessageRequest {
    @NotNull
    private UUID chatId;

    private String content;

    @NotNull
    private MessageType type;

    private String fileUrl;
    private String fileName;
    private Long fileSize;
    private UUID replyToId;
}
