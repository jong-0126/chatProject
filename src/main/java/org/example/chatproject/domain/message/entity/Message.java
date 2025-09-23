package org.example.chatproject.domain.message.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.example.chatproject.common.entity.BaseEntity;
import org.example.chatproject.domain.chat.entity.ChatRoom;
import org.example.chatproject.domain.user.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
@Getter
public class Message extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    @Enumerated(EnumType.STRING)
    private MessageType messageType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chatRoom_id")
    private ChatRoom chatRoom;

    public Message() {
    }

    public Message(String content, MessageType messageType, User user, ChatRoom chatRoom) {
        this.content = content;
        this.messageType = messageType;
        this.user = user;
        this.chatRoom = chatRoom;
    }
}
