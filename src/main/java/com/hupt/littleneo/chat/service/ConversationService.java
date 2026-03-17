package com.hupt.littleneo.chat.service;

import com.hupt.littleneo.chat.dto.Conversation;
import com.hupt.littleneo.chat.repository.ConversationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ConversationService {

    private final ConversationRepository conversationRepository;

    public ConversationService(ConversationRepository conversationRepository) {
        this.conversationRepository = conversationRepository;
    }

    public Conversation createConversation(
            Long userId,
            Long profileResultId,
            String title,
            String baseSummary
    ) {
        Conversation conversation = new Conversation();
        conversation.setUserId(userId);
        conversation.setProfileResultId(profileResultId);
        conversation.setTitle(title);
        conversation.setBaseSummary(baseSummary);
        conversation.setMemorySummary("");
        conversation.setMessageCount(0);
        conversation.setArchived(false);

        return conversationRepository.save(conversation);
    }

    @Transactional(readOnly = true)
    public Conversation getActiveConversation(Long conversationId) {
        return conversationRepository.findByIdAndArchivedFalse(conversationId)
                .orElseThrow(() -> new IllegalArgumentException("Conversation not found: " + conversationId));
    }

    @Transactional(readOnly = true)
    public Conversation getUserConversation(Long conversationId, Long userId) {
        Conversation conversation = getActiveConversation(conversationId);

        if (!conversation.getUserId().equals(userId)) {
            throw new IllegalArgumentException("Conversation does not belong to this user.");
        }

        return conversation;
    }

    @Transactional(readOnly = true)
    public List<Conversation> getUserConversations(Long userId) {
        return conversationRepository.findByUserIdAndArchivedFalseOrderByUpdatedAtDesc(userId);
    }

    @Transactional(readOnly = true)
    public Conversation getByUserAndProfileResultOrNull(Long userId, Long profileResultId) {
        return conversationRepository
                .findByUserIdAndProfileResultIdAndArchivedFalse(userId, profileResultId)
                .orElse(null);
    }

    public Conversation getOrCreateConversation(
            Long userId,
            Long profileResultId,
            String title,
            String baseSummary
    ) {
        Conversation existing = getByUserAndProfileResultOrNull(userId, profileResultId);
        if (existing != null) {
            return existing;
        }

        return createConversation(userId, profileResultId, title, baseSummary);
    }

    public Conversation updateBaseSummary(Long conversationId, Long userId, String newBaseSummary) {
        Conversation conversation = getUserConversation(conversationId, userId);
        conversation.setBaseSummary(newBaseSummary);
        return conversationRepository.save(conversation);
    }

    public Conversation appendMemorySummary(Long conversationId, Long userId, String extraSummary) {
        Conversation conversation = getUserConversation(conversationId, userId);
        conversation.appendToMemorySummary(extraSummary);
        return conversationRepository.save(conversation);
    }

    public Conversation replaceMemorySummary(Long conversationId, Long userId, String newSummary) {
        Conversation conversation = getUserConversation(conversationId, userId);
        conversation.replaceMemorySummary(newSummary);
        return conversationRepository.save(conversation);
    }

    public void archiveConversation(Long conversationId, Long userId) {
        Conversation conversation = getUserConversation(conversationId, userId);
        conversation.archive();
        conversationRepository.save(conversation);
    }

    public Conversation save(Conversation conversation) {
        return conversationRepository.save(conversation);
    }
}