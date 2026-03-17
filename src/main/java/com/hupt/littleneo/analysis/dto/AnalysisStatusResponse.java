package com.hupt.littleneo.analysis.dto;

public record AnalysisStatusResponse(
        Long analysisId,
        String profileId,
        String status,
        String resultJson,
        String errorMessage
) {
}