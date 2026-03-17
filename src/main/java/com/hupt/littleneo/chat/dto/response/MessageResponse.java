package com.hupt.littleneo.chat.dto.response;

import java.time.LocalDateTime;

public class MessageResponse {
    private Long id;
    private String role;
    private String content;
    private Long sequenceNo;
    private LocalDateTime createdAt;

    public MessageResponse() {}

    public MessageResponse(Long id, String role, String content, Long sequenceNo, LocalDateTime createdAt) {
        this.id = id;
        this.role = role;
        this.content = content;
        this.sequenceNo = sequenceNo;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getRole() { return role; }
    public String getContent() { return content; }
    public Long getSequenceNo() { return sequenceNo; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setRole(String role) { this.role = role; }
    public void setContent(String content) { this.content = content; }
    public void setSequenceNo(Long sequenceNo) { this.sequenceNo = sequenceNo; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}