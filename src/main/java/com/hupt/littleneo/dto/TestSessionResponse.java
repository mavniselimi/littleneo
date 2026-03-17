package com.hupt.littleneo.dto;

import com.hupt.littleneo.model.Question;

import java.util.List;

public class TestSessionResponse {

    private Long profileResultId;
    private boolean finished;
    private int currentQuestionIndex;
    private int totalQuestions;
    private Question currentQuestion;
    private List<TraitScoreDto> scores;

    public TestSessionResponse() {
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

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void setCurrentQuestionIndex(int currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public Question getCurrentQuestion() {
        return currentQuestion;
    }

    public void setCurrentQuestion(Question currentQuestion) {
        this.currentQuestion = currentQuestion;
    }

    public List<TraitScoreDto> getScores() {
        return scores;
    }

    public void setScores(List<TraitScoreDto> scores) {
        this.scores = scores;
    }
}