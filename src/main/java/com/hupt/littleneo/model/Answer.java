package com.hupt.littleneo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "answers")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_result_id")
    private ProfileResult profileResult;

    @Column(nullable = false)
    private int questionId;

    @Column(nullable = false)
    private int answerValue;

    @Column(nullable = false)
    private int effectiveScore;

    @Column(nullable = false)
    private String subCoding;

    @Column(nullable = false)
    private String subParameterName;

    @Column(nullable = false)
    private String upCoding;

    @Column(nullable = false)
    private String upParameterName;

    @Column(nullable = false)
    private boolean reverseScored;

    public Answer() {
    }

    public Long getId() {
        return id;
    }

    public ProfileResult getProfileResult() {
        return profileResult;
    }

    public int getQuestionId() {
        return questionId;
    }

    public int getAnswerValue() {
        return answerValue;
    }

    public int getEffectiveScore() {
        return effectiveScore;
    }

    public String getSubCoding() {
        return subCoding;
    }

    public String getSubParameterName() {
        return subParameterName;
    }

    public String getUpCoding() {
        return upCoding;
    }

    public String getUpParameterName() {
        return upParameterName;
    }

    public boolean isReverseScored() {
        return reverseScored;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileResult(ProfileResult profileResult) {
        this.profileResult = profileResult;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public void setAnswerValue(int answerValue) {
        this.answerValue = answerValue;
    }

    public void setEffectiveScore(int effectiveScore) {
        this.effectiveScore = effectiveScore;
    }

    public void setSubCoding(String subCoding) {
        this.subCoding = subCoding;
    }

    public void setSubParameterName(String subParameterName) {
        this.subParameterName = subParameterName;
    }

    public void setUpCoding(String upCoding) {
        this.upCoding = upCoding;
    }

    public void setUpParameterName(String upParameterName) {
        this.upParameterName = upParameterName;
    }

    public void setReverseScored(boolean reverseScored) {
        this.reverseScored = reverseScored;
    }
}