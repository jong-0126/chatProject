package org.example.chatproject.domain.user.entity;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

public enum UserRole {
    USER, ADMIN;

    public String toRoleName(){
        return name();
    }

    public static UserRole forValue(String value){
        return Arrays.stream(UserRole.values())
                .filter(v -> v.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }
}
