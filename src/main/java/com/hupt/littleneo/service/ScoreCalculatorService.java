package com.hupt.littleneo.service;

import com.hupt.littleneo.model.ProfileResult;
import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.model.TraitType;
import com.hupt.littleneo.repository.TraitScoreRepository;
import org.springframework.stereotype.Service;

@Service
public class ScoreCalculatorService {

    private final TraitScoreRepository traitScoreRepository;

    public ScoreCalculatorService(TraitScoreRepository traitScoreRepository) {
        this.traitScoreRepository = traitScoreRepository;
    }

    public int calculateEffectiveScore(int answerValue, boolean reverseScored) {
        if (answerValue < 1 || answerValue > 5) {
            throw new IllegalArgumentException("Likert değeri 1 ile 5 arasında olmalı");
        }

        return reverseScored ? 6 - answerValue : answerValue;
    }

    public void updateScores(ProfileResult profileResult,
                             String subCode,
                             String subName,
                             String upperCode,
                             String upperName,
                             int effectiveScore) {

        TraitScore subScore = traitScoreRepository
                .findByProfileResultIdAndTraitTypeAndTraitCode(profileResult.getId(), TraitType.SUB, subCode)
                .orElseGet(() -> new TraitScore(profileResult, TraitType.SUB, subCode, subName));

        subScore.addScore(effectiveScore);
        traitScoreRepository.save(subScore);

        TraitScore upperScore = traitScoreRepository
                .findByProfileResultIdAndTraitTypeAndTraitCode(profileResult.getId(), TraitType.UPPER, upperCode)
                .orElseGet(() -> new TraitScore(profileResult, TraitType.UPPER, upperCode, upperName));

        upperScore.addScore(effectiveScore);
        traitScoreRepository.save(upperScore);
    }
}