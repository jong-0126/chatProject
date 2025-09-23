package org.example.chatproject.domain.chat.controller;

import lombok.RequiredArgsConstructor;
import org.example.chatproject.domain.auth.entity.AuthUser;
import org.example.chatproject.domain.chat.dto.ChatRequestDto;
import org.example.chatproject.domain.chat.dto.ChatResponseDto;
import org.example.chatproject.domain.chat.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/create")
    public ResponseEntity<ChatResponseDto> createChat(@RequestBody ChatRequestDto chatRequestDto){

        return ResponseEntity.ok(chatService.createChat(chatRequestDto.getRoomName(), chatRequestDto.getRoomType()));
    }

    @PostMapping("/{roomId}/join")
    public void join(@PathVariable Long roomId, @AuthenticationPrincipal AuthUser authUser){
        chatService.joinRoom(roomId, authUser.getId());
    }
}
