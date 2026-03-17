package com.hupt.littleneo.chat.dto.response;

import com.hupt.littleneo.chat.dto.MessageRole;

import java.time.LocalDateTime;

public class ChatMessageResponse {

    private Long id;
    private MessageRole role;
    private String content;
    private Long sequenceNo;
    private LocalDateTime createdAt;

    public ChatMessageResponse() {
    }

    public ChatMessageResponse(Long id, MessageRole role, String content, Long sequenceNo, LocalDateTime createdAt) {
        this.id = id;
        this.role = role;
        this.content = content;
        this.sequenceNo = sequenceNo;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MessageRole getRole() {
        return role;
    }

    public void setRole(MessageRole role) {
        this.role = role;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(Long sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
