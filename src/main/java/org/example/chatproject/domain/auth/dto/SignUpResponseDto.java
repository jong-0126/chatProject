package org.example.chatproject.domain.auth.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import org.example.chatproject.domain.user.entity.UserRole;

import java.time.LocalDateTime;

@Getter
public class SignUpResponseDto {
    private final Long id;
    private final String email;
    private final String username;
    private final String gender;

    private final int age;

    @Enumerated(EnumType.STRING)
    private final UserRole userRole;

    private final LocalDateTime createdAt;

    public SignUpResponseDto(Long id, String email, String username, String gender, int age, UserRole userRole, LocalDateTime createdAt) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.gender = gender;
        this.age = age;
        this.userRole = userRole;
        this.createdAt = createdAt;
    }
}
