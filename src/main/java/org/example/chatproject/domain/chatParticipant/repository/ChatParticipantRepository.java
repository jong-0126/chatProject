package org.example.chatproject.domain.chatParticipant.repository;

import org.example.chatproject.domain.chatParticipant.entity.ChatParticipant;
import org.example.chatproject.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatParticipantRepository extends JpaRepository<ChatParticipant, Long> {
    List<ChatParticipant> user(User user);

    boolean existsByUserIdAndChatRoomId(Long userId, Long roomId);
}
