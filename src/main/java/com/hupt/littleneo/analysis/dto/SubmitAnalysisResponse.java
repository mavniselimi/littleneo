package com.hupt.littleneo.analysis.dto;


public record SubmitAnalysisResponse(
        Long analysisId,
        String status,
        String message
) {
}