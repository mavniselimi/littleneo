package com.hupt.littleneo.chat.dto.response;

public class ChatReplyResponse {

    private ChatMessageResponse userMessage;
    private ChatMessageResponse assistantMessage;

    public ChatReplyResponse() {
    }

    public ChatReplyResponse(ChatMessageResponse userMessage, ChatMessageResponse assistantMessage) {
        this.userMessage = userMessage;
        this.assistantMessage = assistantMessage;
    }

    public ChatMessageResponse getUserMessage() {
        return userMessage;
    }

    public void setUserMessage(ChatMessageResponse userMessage) {
        this.userMessage = userMessage;
    }

    public ChatMessageResponse getAssistantMessage() {
        return assistantMessage;
    }

    public void setAssistantMessage(ChatMessageResponse assistantMessage) {
        this.assistantMessage = assistantMessage;
    }
}