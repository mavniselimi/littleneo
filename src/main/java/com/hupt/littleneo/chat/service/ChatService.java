package com.hupt.littleneo.chat.service;

import com.hupt.littleneo.chat.dto.Conversation;
import com.hupt.littleneo.chat.dto.Message;
import com.hupt.littleneo.chat.dto.MessageRole;
import com.hupt.littleneo.chat.dto.response.ChatMessageResponse;
import com.hupt.littleneo.chat.dto.response.ChatReplyResponse;
import com.hupt.littleneo.chat.dto.response.MessageResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ChatService {

    private final ConversationService conversationService;
    private final MessageService messageService;
    private final GeminiChatService geminiChatService;

    public ChatService(
            ConversationService conversationService,
            MessageService messageService,
            GeminiChatService geminiChatService
    ) {
        this.conversationService = conversationService;
        this.messageService = messageService;
        this.geminiChatService = geminiChatService;
    }

    public ChatReplyResponse sendMessage(Long currentUserId, Long conversationId, String userText) {

        System.out.println("ChatService-sendMessage");
        Conversation conversation = conversationService.getUserConversation(conversationId, currentUserId);

        Message userMessage = messageService.addMessage(
                conversation,
                MessageRole.USER,
                userText,
                null,
                null
        );

        List<Message> recentMessages = messageService.getRecentMessagesAscending(conversation, 10);

        String assistantText = geminiChatService.generateReply(
                conversation.getBaseSummary(),
                conversation.getMemorySummary(),
                recentMessages
        );

        Message assistantMessage = messageService.addMessage(
                conversation,
                MessageRole.ASSISTANT,
                assistantText,
                null,
                null
        );

        conversationService.save(conversation);

        return new ChatReplyResponse(toResponse(userMessage), toResponse(assistantMessage));
    }

    @Transactional(readOnly = true)
    public List<MessageResponse> getMessages(Long currentUserId, Long conversationId) {
        Conversation conversation = conversationService.getUserConversation(conversationId, currentUserId);

        return messageService.getAllMessagesAscending(conversation)
                .stream()
                .map(this::toResponseFrontend)
                .toList();
    }

    private MessageResponse toResponseFrontend(Message message) {
        return new MessageResponse(
                message.getId(),
                message.getRole().name(),
                message.getContent(),
                message.getSequenceNo(),
                message.getCreatedAt()
        );
    }

    private ChatMessageResponse toResponse(Message message) {
        return new ChatMessageResponse(
                message.getId(),
                message.getRole(),
                message.getContent(),
                message.getSequenceNo(),
                message.getCreatedAt()
        );
    }
}