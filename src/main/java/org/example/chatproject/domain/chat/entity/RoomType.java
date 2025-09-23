package org.example.chatproject.domain.chat.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

public enum RoomType {
    PRIVATE, GROUP;

    @JsonProperty
    public static RoomType forValue(String value){
        return Arrays.stream(RoomType.values())
                .filter(v -> v.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }
}
