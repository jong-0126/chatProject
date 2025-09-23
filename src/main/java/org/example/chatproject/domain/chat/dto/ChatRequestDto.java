package org.example.chatproject.domain.chat.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ChatRequestDto {

    private final String roomName;
    private final String roomType;

    public ChatRequestDto(String roomName, String roomType) {
        this.roomName = roomName;
        this.roomType = roomType;
    }
}
