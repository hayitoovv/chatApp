package com.chatapp.backend.entity;

import com.chatapp.backend.entity.enums.ChatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@SuperBuilder
@Table(name = "chats")
public class Chat extends BaseEntity {
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ChatType chatType;

    private String name;

    private String avatarUrl;


    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL)
    private List<ChatMember> members;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL)
    private List<Message> messages;
}
