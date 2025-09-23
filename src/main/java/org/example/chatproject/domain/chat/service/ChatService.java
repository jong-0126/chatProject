package org.example.chatproject.domain.chat.service;

import lombok.RequiredArgsConstructor;
import org.example.chatproject.domain.chat.dto.ChatResponseDto;
import org.example.chatproject.domain.chatParticipant.entity.ChatParticipant;
import org.example.chatproject.domain.chat.entity.ChatRoom;
import org.example.chatproject.domain.chat.entity.RoomType;
import org.example.chatproject.domain.chat.repository.ChatRoomRepository;
import org.example.chatproject.domain.chatParticipant.repository.ChatParticipantRepository;
import org.example.chatproject.domain.user.entity.User;
import org.example.chatproject.domain.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatRoomRepository chatRoomRepository;
    private final ChatParticipantRepository chatParticipantRepository;
    private final UserRepository userRepository;

    public ChatResponseDto createChat(String roomName, String roomType) {

        ChatRoom chatRoom = new ChatRoom(roomName, RoomType.forValue(roomType));
        chatRoomRepository.save(chatRoom);

        return new ChatResponseDto(
                chatRoom.getId(),
                chatRoom.getRoomName(),
                chatRoom.getRoomType()
        );
    }

    public void joinRoom(Long roomId, Long userId) {

        ChatRoom chatRoom = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        ChatParticipant chatParticipant = new ChatParticipant(user, chatRoom);

        chatParticipantRepository.save(chatParticipant);
    }
}
