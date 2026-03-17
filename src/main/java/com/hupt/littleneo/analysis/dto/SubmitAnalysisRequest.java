package com.hupt.littleneo.analysis.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record SubmitAnalysisRequest(
        @NotBlank String profileId,
        @NotNull Map<String, Integer> upperScores,
        @NotNull Map<String, Integer> facetScores,
        @NotNull Map<String, String> bands
) {
}