package com.hupt.littleneo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trait_scores")
public class TraitScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_result_id")
    private ProfileResult profileResult;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TraitType traitType;

    @Column(nullable = false)
    private String traitCode;

    @Column(nullable = false)
    private String traitName;

    @Column(nullable = false)
    private double totalScore = 0.0;

    @Column(nullable = false)
    private int answeredCount = 0;

    @Column(nullable = false)
    private double averageScore = 0.0;

    public TraitScore() {
    }

    public TraitScore(ProfileResult profileResult, TraitType traitType, String traitCode, String traitName) {
        this.profileResult = profileResult;
        this.traitType = traitType;
        this.traitCode = traitCode;
        this.traitName = traitName;
    }

    public void addScore(double score) {
        this.totalScore += score;
        this.answeredCount += 1;
        this.averageScore = this.totalScore / this.answeredCount;
    }

    public Long getId() {
        return id;
    }

    public ProfileResult getProfileResult() {
        return profileResult;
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileResult(ProfileResult profileResult) {
        this.profileResult = profileResult;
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