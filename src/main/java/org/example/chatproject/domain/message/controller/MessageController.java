package org.example.chatproject.domain.message.controller;

import lombok.RequiredArgsConstructor;
import org.example.chatproject.domain.auth.entity.AuthUser;
import org.example.chatproject.domain.message.dto.MessageRequestDto;
import org.example.chatproject.domain.message.dto.MessageResponseDto;
import org.example.chatproject.domain.message.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @PostMapping("/{roomId}")
    public ResponseEntity<MessageResponseDto> send(
            @PathVariable Long roomId,
            @RequestBody MessageRequestDto requestDto,
            @AuthenticationPrincipal AuthUser authUser){
        return ResponseEntity.ok(messageService
                .sendMessage(roomId, requestDto.getContent(), requestDto.getMessageType(), authUser.getId())
        );
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<List<MessageResponseDto>> getMessage(@PathVariable Long roomId){
        return ResponseEntity.ok(messageService.getMessage(roomId));
    }
}
