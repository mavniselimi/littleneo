package com.hupt.littleneo.analysis.dto;

import java.util.List;

public record GeminiProfileAnalysisRequest(
        Long profileResultId,
        List<TraitItem> upperTraits,
        List<TraitItem> subTraits
) {
    public record TraitItem(
            String code,
            String name,
            double score
    ) {}
}