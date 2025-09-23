package org.example.chatproject.domain.message.dto;

import lombok.Getter;
import org.example.chatproject.domain.message.entity.MessageType;

@Getter
public class MessageResponseDto {

    private final Long id;
    private final String content;
    private final MessageType messageType;
    private final String username;
    private final Long roomId;

    public MessageResponseDto(Long id, String content, MessageType messageType, String username, Long roomId) {
        this.id = id;
        this.content = content;
        this.messageType = messageType;
        this.username = username;
        this.roomId = roomId;
    }
}
