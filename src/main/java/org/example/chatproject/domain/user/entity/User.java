package org.example.chatproject.domain.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.example.chatproject.domain.user.repository.UserRepository;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String password;
    private String username;
    private String gender;

    private int age;

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    private LocalDateTime createdAt;

    public User() {
    }

    public User(String email, String password, String username, String gender, int age, UserRole userRole, LocalDateTime createdAt) {
        this.email = email;
        this.password = password;
        this.username = username;
        this.gender = gender;
        this.age = age;
        this.userRole = userRole;
        this.createdAt = createdAt;
    }
}
