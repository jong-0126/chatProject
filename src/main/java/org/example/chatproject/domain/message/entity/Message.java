package org.example.chatproject.domain.message.entity;

import jakarta.persistence.*;
import org.example.chatproject.domain.chat.entity.ChatRoom;
import org.example.chatproject.domain.user.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private MessageType messageType;

    @ManyToOne
    private User user;

    @ManyToOne
    private ChatRoom chatRoom;
}
