package com.chatapp.backend.dto.request;

import com.chatapp.backend.entity.enums.ChatType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.*;

@Data
public class CreatChatRequest {
    @NotNull
    private ChatType chatType;

    private String name;

    @NotEmpty(message = "kamida 1 ta member bo'lsin")
    private List<UUID> memberIds;
}
