package org.example.chatproject.domain.message.entity;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

public enum MessageType {
    TEXT, IMAGE, FILE;

    public static MessageType forValue(String value){
        return Arrays.stream(MessageType.values())
                .filter(v -> v.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }
}
