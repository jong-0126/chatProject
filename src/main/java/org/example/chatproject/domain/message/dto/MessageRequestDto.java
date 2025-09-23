package org.example.chatproject.domain.message.dto;

import lombok.Getter;

@Getter
public class MessageRequestDto {

    private final String content;
    private final String messageType;

    public MessageRequestDto(String content, String messageType) {
        this.content = content;
        this.messageType = messageType;
    }
}
