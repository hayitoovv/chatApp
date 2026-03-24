package com.chatapp.backend.repository;

import com.chatapp.backend.entity.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface ChatRepository extends JpaRepository<Chat, UUID> {

    @Query("""
        SELECT c FROM Chat c
        JOIN c.members m
        WHERE m.user.id = :userId
        ORDER BY c.createdAt DESC
    """)
    List<Chat> findAllByUserId(UUID userId);

    @Query("""
        SELECT c FROM Chat c
        JOIN c.members m1 ON m1.user.id = :userId1
        JOIN c.members m2 ON m2.user.id = :userId2
        WHERE c.chatType = 'PRIVATE'
    """)
    java.util.Optional<Chat> findPrivateChat(UUID userId1, UUID userId2);
}