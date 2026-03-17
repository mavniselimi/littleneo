package com.hupt.littleneo.chat.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conversations")
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "profile_result_id", nullable = false)
    private Long profileResultId;

    @Column(name = "title")
    private String title;

    @Column(name = "base_summary", columnDefinition = "TEXT", nullable = false)
    private String baseSummary;

    @Column(name = "memory_summary", columnDefinition = "TEXT")
    private String memorySummary;

    @Column(name = "message_count", nullable = false)
    private Integer messageCount = 0;

    @Column(name = "is_archived", nullable = false)
    private Boolean archived = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @JsonIgnore
    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, orphanRemoval = false)
    @OrderBy("sequenceNo ASC")
    private List<Message> messages = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;

        if (this.messageCount == null) {
            this.messageCount = 0;
        }
        if (this.archived == null) {
            this.archived = false;
        }
        if (this.memorySummary == null) {
            this.memorySummary = "";
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void increaseMessageCount() {
        if (this.messageCount == null) {
            this.messageCount = 0;
        }
        this.messageCount++;
    }

    public void appendToMemorySummary(String extraSummary) {
        if (extraSummary == null || extraSummary.isBlank()) {
            return;
        }

        if (this.memorySummary == null || this.memorySummary.isBlank()) {
            this.memorySummary = extraSummary.trim();
        } else {
            this.memorySummary = this.memorySummary + "\n" + extraSummary.trim();
        }
    }

    public void replaceMemorySummary(String newSummary) {
        this.memorySummary = (newSummary == null) ? "" : newSummary.trim();
    }

    public void archive() {
        this.archived = true;
    }



    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getProfileResultId() {
        return profileResultId;
    }

    public void setProfileResultId(Long profileResultId) {
        this.profileResultId = profileResultId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBaseSummary() {
        return baseSummary;
    }

    public void setBaseSummary(String baseSummary) {
        this.baseSummary = baseSummary;
    }

    public String getMemorySummary() {
        return memorySummary;
    }

    public void setMemorySummary(String memorySummary) {
        this.memorySummary = memorySummary;
    }

    public Integer getMessageCount() {
        return messageCount;
    }

    public void setMessageCount(Integer messageCount) {
        this.messageCount = messageCount;
    }

    public Boolean getArchived() {
        return archived;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}