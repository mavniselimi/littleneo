package com.hupt.littleneo.chat.repository;

import com.hupt.littleneo.chat.dto.Conversation;
import com.hupt.littleneo.chat.dto.Message;
import com.hupt.littleneo.chat.dto.MessageRole;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MessageRepository extends JpaRepository<Message, Long> {

    Optional<Message> findTopByConversationAndDeletedFalseOrderBySequenceNoDesc(Conversation conversation);

    List<Message> findByConversationAndDeletedFalseOrderBySequenceNoAsc(Conversation conversation);

    long countByConversationAndDeletedFalse(Conversation conversation);

    @Query("""
        select m
        from Message m
        where m.conversation = :conversation
          and m.deleted = false
        order by m.sequenceNo desc
    """)
    List<Message> findRecentMessages(Conversation conversation, Pageable pageable);

    List<Message> findByConversationAndRoleAndDeletedFalseOrderBySequenceNoAsc(
            Conversation conversation,
            MessageRole role
    );
}