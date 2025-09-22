package org.example.chatproject.domain.auth.controller;

import lombok.RequiredArgsConstructor;
import org.example.chatproject.domain.auth.dto.LoginRequestDto;
import org.example.chatproject.domain.auth.dto.SignUpRequestDto;
import org.example.chatproject.domain.auth.dto.SignUpResponseDto;
import org.example.chatproject.domain.auth.dto.Token;
import org.example.chatproject.domain.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDto> signup(@RequestBody SignUpRequestDto requestDto){

        return ResponseEntity.ok(authService.signup(requestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<Token> login(@RequestBody LoginRequestDto requestDto){

        return ResponseEntity.ok(authService.login(requestDto));
    }

}
