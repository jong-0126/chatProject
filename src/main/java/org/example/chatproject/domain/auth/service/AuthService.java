package org.example.chatproject.domain.auth.service;

import lombok.RequiredArgsConstructor;
import org.example.chatproject.common.jwt.JwtUtil;
import org.example.chatproject.domain.auth.dto.LoginRequestDto;
import org.example.chatproject.domain.auth.dto.SignUpRequestDto;
import org.example.chatproject.domain.auth.dto.SignUpResponseDto;
import org.example.chatproject.domain.auth.dto.Token;
import org.example.chatproject.domain.user.entity.User;
import org.example.chatproject.domain.user.entity.UserRole;
import org.example.chatproject.domain.user.repository.UserRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final RedisTemplate<String, String> redisTemplate;

    public SignUpResponseDto signup(SignUpRequestDto requestDto) {

        if(userRepository.existsByEmail(requestDto.getEmail())){
           throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이미 존재하는 이메일 입니다.");
        }

        User user = new User(
                requestDto.getEmail(),
                requestDto.getPassword(),
                requestDto.getUsername(),
                requestDto.getGender(),
                requestDto.getAge(),
                UserRole.forValue(requestDto.getUserRole())
        );

        userRepository.save(user);

        return new SignUpResponseDto(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.getGender(),
                user.getAge(),
                user.getUserRole()
        );
    }


    @Transactional
    public Token login(LoginRequestDto requestDto) {

        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if(!user.getPassword().equals(requestDto.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "비밀번호가 틀립니다.");
        }

        String accessToken = jwtUtil.createToken(user.getUsername(), user.getUserRole().toRoleName());
        String refreshToken = jwtUtil.createRefreshToken(user.getUsername());

        redisTemplate.opsForValue().set("refresh:" + user.getUsername(), refreshToken, 7, TimeUnit.DAYS);

        return new Token(accessToken, refreshToken);
    }
}
