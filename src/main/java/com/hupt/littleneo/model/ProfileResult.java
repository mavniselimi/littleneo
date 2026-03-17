package com.hupt.littleneo.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profile_results")
public class ProfileResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private boolean finished = false;

    @Column(nullable = false)
    private int currentQuestionIndex = 0;

    @Column(nullable = false)
    private LocalDateTime startedAt = LocalDateTime.now();

    private LocalDateTime finishedAt;

    @Column(columnDefinition = "TEXT")
    private String summaryText;

    @OneToMany(mappedBy = "profileResult", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Answer> answers = new ArrayList<>();

    @OneToMany(mappedBy = "profileResult", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TraitScore> traitScores = new ArrayList<>();

    public ProfileResult() {
    }

    public ProfileResult(User user) {
        this.user = user;
        this.finished = false;
        this.currentQuestionIndex = 0;
        this.startedAt = LocalDateTime.now();
        this.summaryText = "";
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public boolean isFinished() {
        return finished;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public List<TraitScore> getTraitScores() {
        return traitScores;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public void setCurrentQuestionIndex(int currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

    public void setTraitScores(List<TraitScore> traitScores) {
        this.traitScores = traitScores;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }
}