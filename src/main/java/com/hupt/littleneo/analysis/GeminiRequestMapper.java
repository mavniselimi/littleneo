package com.hupt.littleneo.analysis;

import com.hupt.littleneo.analysis.dto.GeminiProfileAnalysisRequest;
import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.model.TraitType;
import com.hupt.littleneo.model.ProfileResult;

import java.util.List;

public class GeminiRequestMapper {

    private GeminiRequestMapper() {
    }

    public static GeminiProfileAnalysisRequest toRequest(ProfileResult profileResult) {
        List<GeminiProfileAnalysisRequest.TraitItem> upperTraits =
                profileResult.getTraitScores().stream()
                        .filter(t -> t.getTraitType() == TraitType.UPPER)
                        .map(GeminiRequestMapper::toTraitItem)
                        .toList();

        List<GeminiProfileAnalysisRequest.TraitItem> subTraits =
                profileResult.getTraitScores().stream()
                        .filter(t -> t.getTraitType() == TraitType.SUB)
                        .map(GeminiRequestMapper::toTraitItem)
                        .toList();

        return new GeminiProfileAnalysisRequest(
                profileResult.getId(),
                upperTraits,
                subTraits
        );
    }

    private static GeminiProfileAnalysisRequest.TraitItem toTraitItem(TraitScore t) {
        return new GeminiProfileAnalysisRequest.TraitItem(
                t.getTraitCode(),
                t.getTraitName(),
                t.getAverageScore()
        );
    }
}