package com.chatapp.backend.entity;

import com.chatapp.backend.entity.enums.MessageType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Message extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "chat_id", nullable = false)
    private Chat chat;

    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;

    @Column(columnDefinition ="TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private MessageType type=MessageType.TEXT;

    private String fileUrl;
    private String fileName;
    private Long fileSize;

    @ManyToOne
    @JoinColumn(name = "replay_to_id")
    private Message replayTo;

    private LocalDateTime deliveredAt;
    private LocalDateTime readAt;



}
