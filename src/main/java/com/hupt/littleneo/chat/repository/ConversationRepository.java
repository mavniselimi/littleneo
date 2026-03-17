package com.hupt.littleneo.chat.repository;

import com.hupt.littleneo.chat.dto.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    Optional<Conversation> findByIdAndArchivedFalse(Long id);

    List<Conversation> findByUserIdAndArchivedFalseOrderByUpdatedAtDesc(Long userId);

    Optional<Conversation> findByUserIdAndProfileResultIdAndArchivedFalse(Long userId, Long profileResultId);

    boolean existsByUserIdAndProfileResultIdAndArchivedFalse(Long userId, Long profileResultId);
}