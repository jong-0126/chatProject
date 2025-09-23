package org.example.chatproject.domain.chat.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.example.chatproject.common.entity.BaseEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = "chatRoom")
@Getter
public class ChatRoom extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String roomName;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    public ChatRoom() {
    }

    public ChatRoom(String roomName, RoomType roomType) {
        this.roomName = roomName;
        this.roomType = roomType;
    }
}
