package org.example.chatproject.domain.chatParticipant.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.example.chatproject.common.entity.BaseEntity;
import org.example.chatproject.domain.chat.entity.ChatRoom;
import org.example.chatproject.domain.user.entity.User;

@Entity
@Table(name = "chatParticipant")
@Getter
public class ChatParticipant extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chatRoom_id", nullable = false)
    private ChatRoom chatRoom;

    public ChatParticipant() {
    }

    public ChatParticipant(User user, ChatRoom chatRoom) {
        this.user = user;
        this.chatRoom = chatRoom;
    }
}
