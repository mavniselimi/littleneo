package com.hupt.littleneo.chat.service;

import com.hupt.littleneo.chat.dto.Conversation;
import com.hupt.littleneo.chat.dto.Message;
import com.hupt.littleneo.chat.dto.MessageRole;
import com.hupt.littleneo.chat.repository.MessageRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message addMessage(
            Conversation conversation,
            MessageRole role,
            String content,
            String shortSummary,
            Integer tokenCount
    ) {
        long nextSequenceNo = messageRepository
                .findTopByConversationAndDeletedFalseOrderBySequenceNoDesc(conversation)
                .map(message -> message.getSequenceNo() + 1)
                .orElse(1L);

        Message message = new Message();
        message.setConversation(conversation);
        message.setRole(role);
        message.setContent(content);
        message.setShortSummary(shortSummary);
        message.setSequenceNo(nextSequenceNo);
        message.setTokenCount(tokenCount);
        message.setDeleted(false);

        Message saved = messageRepository.save(message);

        conversation.increaseMessageCount();

        return saved;
    }

    @Transactional(readOnly = true)
    public List<Message> getAllMessagesAscending(Conversation conversation) {
        return messageRepository.findByConversationAndDeletedFalseOrderBySequenceNoAsc(conversation);
    }

    @Transactional(readOnly = true)
    public List<Message> getRecentMessagesAscending(Conversation conversation, int limit) {
        List<Message> recent = messageRepository.findRecentMessages(conversation, PageRequest.of(0, limit));
        Collections.sort(recent, Comparator.comparingLong(Message::getSequenceNo));
        return recent;
    }

    @Transactional(readOnly = true)
    public Message getLastMessageOrNull(Conversation conversation) {
        return messageRepository
                .findTopByConversationAndDeletedFalseOrderBySequenceNoDesc(conversation)
                .orElse(null);
    }
}