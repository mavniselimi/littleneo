package com.hupt.littleneo.dto;

import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.model.TraitType;

public class TraitScoreDto {

    private TraitType traitType;
    private String traitCode;
    private String traitName;
    private double totalScore;
    private int answeredCount;
    private double averageScore;

    public TraitScoreDto() {
    }

    public TraitScoreDto(TraitScore traitScore) {
        this.traitType = traitScore.getTraitType();
        this.traitCode = traitScore.getTraitCode();
        this.traitName = traitScore.getTraitName();
        this.totalScore = traitScore.getTotalScore();
        this.answeredCount = traitScore.getAnsweredCount();
        this.averageScore = traitScore.getAverageScore();
    }

    public TraitType getTraitType() {
        return traitType;
    }

    public String getTraitCode() {
        return traitCode;
    }

    public String getTraitName() {
        return traitName;
    }

    public double getTotalScore() {
        return totalScore;
    }

    public int getAnsweredCount() {
        return answeredCount;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setTraitType(TraitType traitType) {
        this.traitType = traitType;
    }

    public void setTraitCode(String traitCode) {
        this.traitCode = traitCode;
    }

    public void setTraitName(String traitName) {
        this.traitName = traitName;
    }

    public void setTotalScore(double totalScore) {
        this.totalScore = totalScore;
    }

    public void setAnsweredCount(int answeredCount) {
        this.answeredCount = answeredCount;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }
}