package org.example.chatproject.domain.auth.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class SignUpRequestDto {

    private final String email;
    private final String password;
    private final String username;
    private final String gender;

    private final int age;

    private final String userRole;

    private final LocalDateTime createdAt;

    public SignUpRequestDto(String email, String password, String username, String gender, int age, String userRole) {
        this.email = email;
        this.password = password;
        this.username = username;
        this.gender = gender;
        this.age = age;
        this.userRole = userRole;
        this.createdAt = LocalDateTime.now();
    }
}
