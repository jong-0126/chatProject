package org.example.chatproject.domain.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.example.chatproject.common.entity.BaseEntity;
import org.example.chatproject.domain.user.repository.UserRepository;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;
    private String username;
    private String gender;

    private int age;

    @Enumerated(EnumType.STRING)
    private UserRole userRole;

    public User() {
    }

    public User(String email, String password, String username, String gender, int age, UserRole userRole) {
        this.email = email;
        this.password = password;
        this.username = username;
        this.gender = gender;
        this.age = age;
        this.userRole = userRole;
    }
}
