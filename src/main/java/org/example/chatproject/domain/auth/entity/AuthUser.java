package org.example.chatproject.domain.auth.entity;

import lombok.Getter;
import org.example.chatproject.domain.user.entity.User;
import org.example.chatproject.domain.user.entity.UserRole;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Getter
public class AuthUser implements UserDetails {

    private Long id;

    private String email;
    private String password;
    private String username;
    private String gender;

    private int age;

    private UserRole userRole;

    private LocalDateTime createdAt;

    public AuthUser(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.username = user.getUsername();
        this.gender = user.getGender();
        this.age = user.getAge();
        this.userRole = user.getUserRole();
        this.createdAt = user.getCreatedAt();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(userRole.toRoleName()));
    }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return username; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}
