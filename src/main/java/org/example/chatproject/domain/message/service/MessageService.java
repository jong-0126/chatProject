package org.example.chatproject.domain.message.service;

import lombok.RequiredArgsConstructor;
import org.example.chatproject.domain.chat.entity.ChatRoom;
import org.example.chatproject.domain.chat.repository.ChatRoomRepository;
import org.example.chatproject.domain.chatParticipant.repository.ChatParticipantRepository;
import org.example.chatproject.domain.message.dto.MessageResponseDto;
import org.example.chatproject.domain.message.entity.Message;
import org.example.chatproject.domain.message.entity.MessageType;
import org.example.chatproject.domain.message.repository.MessageRepository;
import org.example.chatproject.domain.user.entity.User;
import org.example.chatproject.domain.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final ChatParticipantRepository chatParticipantRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;

    public MessageResponseDto sendMessage(Long roomId, String content, String messageType, Long userId) {
        if(!chatParticipantRepository.existsByUserIdAndChatRoomId(userId, roomId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        ChatRoom chatRoom = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Message message = new Message(content, MessageType.forValue(messageType), user, chatRoom);

        messageRepository.save(message);

        return new MessageResponseDto(
                message.getId(),
                message.getContent(),
                message.getMessageType(),
                user.getUsername(),
                chatRoom.getId()
        );
    }


    public List<MessageResponseDto> getMessage(Long roomId) {

        ChatRoom chatRoom = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        List<Message> messages = messageRepository.findAllByChatRoomOrderByCreatedAtAsc(chatRoom);
        return messages.stream()
                .map(m -> new MessageResponseDto(
                        m.getId(),
                        m.getContent(),
                        m.getMessageType(),
                        m.getUser().getUsername(),
                        m.getChatRoom().getId()
                ))
                .toList();
    }
}
