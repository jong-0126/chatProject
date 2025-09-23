package org.example.chatproject.domain.message.repository;

import org.example.chatproject.domain.chat.entity.ChatRoom;
import org.example.chatproject.domain.message.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findAllByChatRoomOrderByCreatedAtAsc(ChatRoom chatRoom);
}
