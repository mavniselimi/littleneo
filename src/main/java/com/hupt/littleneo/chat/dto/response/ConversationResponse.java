package com.hupt.littleneo.chat.dto.response;

import com.hupt.littleneo.chat.dto.Conversation;

import java.time.LocalDateTime;

public class ConversationResponse {

    private Long id;
    private Long profileResultId;
    private String title;
    private String baseSummary;
    private String memorySummary;
    private Integer messageCount;
    private Boolean archived;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ConversationResponse() {
    }

    public ConversationResponse(
            Long id,
            Long profileResultId,
            String title,
            String baseSummary,
            String memorySummary,
            Integer messageCount,
            Boolean archived,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.profileResultId = profileResultId;
        this.title = title;
        this.baseSummary = baseSummary;
        this.memorySummary = memorySummary;
        this.messageCount = messageCount;
        this.archived = archived;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static ConversationResponse from(Conversation conversation) {
        return new ConversationResponse(
                conversation.getId(),
                conversation.getProfileResultId(),
                conversation.getTitle(),
                conversation.getBaseSummary(),
                conversation.getMemorySummary(),
                conversation.getMessageCount(),
                conversation.getArchived(),
                conversation.getCreatedAt(),
                conversation.getUpdatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public Long getProfileResultId() {
        return profileResultId;
    }

    public String getTitle() {
        return title;
    }

    public String getBaseSummary() {
        return baseSummary;
    }

    public String getMemorySummary() {
        return memorySummary;
    }

    public Integer getMessageCount() {
        return messageCount;
    }

    public Boolean getArchived() {
        return archived;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileResultId(Long profileResultId) {
        this.profileResultId = profileResultId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBaseSummary(String baseSummary) {
        this.baseSummary = baseSummary;
    }

    public void setMemorySummary(String memorySummary) {
        this.memorySummary = memorySummary;
    }

    public void setMessageCount(Integer messageCount) {
        this.messageCount = messageCount;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}