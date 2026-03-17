package com.hupt.littleneo.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ProfileResultResponse {

    private Long profileResultId;
    private boolean finished;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private String summaryText;
    private int answerCount;
    private List<TraitScoreDto> scores;

    public ProfileResultResponse() {
    }

    public Long getProfileResultId() {
        return profileResultId;
    }

    public void setProfileResultId(Long profileResultId) {
        this.profileResultId = profileResultId;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }

    public int getAnswerCount() {
        return answerCount;
    }

    public void setAnswerCount(int answerCount) {
        this.answerCount = answerCount;
    }

    public List<TraitScoreDto> getScores() {
        return scores;
    }

    public void setScores(List<TraitScoreDto> scores) {
        this.scores = scores;
    }
}