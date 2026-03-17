package com.hupt.littleneo.analysis.dto;

import java.util.List;

public record AnalysisResult(
        String summary,
        List<String> strengths,
        List<String> risks,
        String socialStyle,
        String workStyle,
        List<String> developmentTips,
        String confidenceNote
) {
    public String getSummary(){
        return summary;
    }
}