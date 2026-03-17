package com.hupt.littleneo.dto;

public class SubmitAnswerRequest {

    private Long profileResultId;
    private int questionId;
    private int answerValue; // 1-5

    public SubmitAnswerRequest() {
    }

    public Long getProfileResultId() {
        return profileResultId;
    }

    public void setProfileResultId(Long profileResultId) {
        this.profileResultId = profileResultId;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public int getAnswerValue() {
        return answerValue;
    }

    public void setAnswerValue(int answerValue) {
        this.answerValue = answerValue;
    }
}