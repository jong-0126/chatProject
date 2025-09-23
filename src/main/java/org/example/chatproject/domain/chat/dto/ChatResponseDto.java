package org.example.chatproject.domain.chat.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import org.example.chatproject.domain.chat.entity.RoomType;

import java.time.LocalDateTime;

@Getter
public class ChatResponseDto {

    private final Long id;
    private final String roomName;
    private final RoomType roomType;

    public ChatResponseDto(Long id, String roomName, RoomType roomType) {
        this.id = id;
        this.roomName = roomName;
        this.roomType = roomType;
    }
}
