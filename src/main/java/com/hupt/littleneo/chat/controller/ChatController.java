package com.hupt.littleneo.chat.controller;

import com.hupt.littleneo.chat.dto.Conversation;
import com.hupt.littleneo.chat.dto.Message;
import com.hupt.littleneo.chat.dto.response.ChatReplyResponse;
import com.hupt.littleneo.chat.dto.response.ConversationResponse;
import com.hupt.littleneo.chat.dto.response.MessageResponse;
import com.hupt.littleneo.chat.service.ChatService;
import com.hupt.littleneo.chat.service.ConversationBootstrapService;
import com.hupt.littleneo.chat.service.ConversationService;
import com.hupt.littleneo.model.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ConversationBootstrapService conversationBootstrapService;
    private final ConversationService conversationService;
    private final ChatService chatService;

    public ChatController(
            ConversationBootstrapService conversationBootstrapService,
            ConversationService conversationService,
            ChatService chatService
    ) {
        this.conversationBootstrapService = conversationBootstrapService;
        this.conversationService = conversationService;
        this.chatService = chatService;
    }

    @PostMapping("/conversations/from-result/{profileResultId}")
    public ConversationResponse createConversationFromResult(
            @PathVariable Long profileResultId,
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();

        Conversation conversation =
                conversationBootstrapService.createOrGetFromProfileResult(user.getId(), profileResultId);

        return ConversationResponse.from(conversation);
    }

    @GetMapping("/conversations")
    public List<ConversationResponse> getMyConversations(Authentication authentication) {
        User user = (User) authentication.getPrincipal();

        return conversationService.getUserConversations(user.getId())
                .stream()
                .map(ConversationResponse::from)
                .toList();
    }

    @GetMapping("/conversations/{conversationId}/messages")
    public List<MessageResponse> getMessages(
            @PathVariable Long conversationId,
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();
        return chatService.getMessages(user.getId(), conversationId);
    }

    @PostMapping("/conversations/{conversationId}/messages")
    public ChatReplyResponse sendMessage(
            @PathVariable Long conversationId,
            @RequestBody SendMessageRequest request,
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();
        return chatService.sendMessage(user.getId(), conversationId, request.getContent());
    }

    public static class SendMessageRequest {
        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}
