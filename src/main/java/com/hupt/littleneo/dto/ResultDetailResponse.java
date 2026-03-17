package com.hupt.littleneo.dto;

import com.hupt.littleneo.analysis.dto.AnalysisResult;

import java.time.LocalDateTime;
import java.util.List;

public class ResultDetailResponse {
    private Long profileResultId;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private boolean finished;
    private int answerCount;
    private String summaryText;
    private List<TraitScoreDto> scores;

    private String analysisStatus;
    private AnalysisResult analysis;

    public Long getProfileResultId() {
        return profileResultId;
    }

    public void setProfileResultId(Long profileResultId) {
        this.profileResultId = profileResultId;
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

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public int getAnswerCount() {
        return answerCount;
    }

    public void setAnswerCount(int answerCount) {
        this.answerCount = answerCount;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }

    public List<TraitScoreDto> getScores() {
        return scores;
    }

    public void setScores(List<TraitScoreDto> scores) {
        this.scores = scores;
    }

    public String getAnalysisStatus() {
        return analysisStatus;
    }

    public void setAnalysisStatus(String analysisStatus) {
        this.analysisStatus = analysisStatus;
    }

    public AnalysisResult getAnalysis() {
        return analysis;
    }

    public void setAnalysis(AnalysisResult analysis) {
        this.analysis = analysis;
    }
}