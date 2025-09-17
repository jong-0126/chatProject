package org.example.chatproject.domain.chat.entity;

import jakarta.persistence.*;
import org.example.chatproject.domain.user.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "chatParticipant")
public class ChatParticipant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private ChatRoom chatRoom;

    private LocalDateTime joinedAt;
}
