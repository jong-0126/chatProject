package org.example.chatproject.domain.chat.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "chatRoom")
public class ChatRoom {
    @Id
    private Long id;

    private String roomName;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    private LocalDateTime createdAt;
}
