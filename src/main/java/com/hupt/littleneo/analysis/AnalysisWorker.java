package com.hupt.littleneo.analysis;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hupt.littleneo.analysis.dto.AnalysisResult;
import com.hupt.littleneo.analysis.dto.GeminiProfileAnalysisRequest;
import com.hupt.littleneo.model.ProfileResult;
import com.hupt.littleneo.repository.ProfileResultRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AnalysisWorker {

    private final AnalysisRepository analysisRepository;
    private final ProfileResultRepository profileResultRepository;
    private final GeminiAnalysisService geminiAnalysisService;
    private final ObjectMapper objectMapper;

    public AnalysisWorker(
            AnalysisRepository analysisRepository,
            ProfileResultRepository profileResultRepository,
            GeminiAnalysisService geminiAnalysisService,
            ObjectMapper objectMapper
    ) {
        this.analysisRepository = analysisRepository;
        this.profileResultRepository = profileResultRepository;
        this.geminiAnalysisService = geminiAnalysisService;
        this.objectMapper = objectMapper;
    }

    @Async("analysisExecutor")
    public void process(Long analysisId) {
        Analysis analysis = analysisRepository.findById(analysisId)
                .orElseThrow(() -> new RuntimeException("Analysis not found"));

        try {
            analysis.setStatus(AnalysisStatus.PROCESSING);
            analysisRepository.save(analysis);

            ProfileResult profileResult = profileResultRepository.findById(analysis.getProfileResultId())
                    .orElseThrow(() -> new RuntimeException("ProfileResult not found"));

            GeminiProfileAnalysisRequest geminiRequest =
                    GeminiRequestMapper.toRequest(profileResult);

            String inputJson = objectMapper.writeValueAsString(geminiRequest);
            analysis.setInputJson(inputJson);
            analysisRepository.save(analysis);

            AnalysisResult result = geminiAnalysisService.analyze(inputJson);
            profileResult.setSummaryText(result.getSummary());
            String resultJson = objectMapper.writeValueAsString(result);

            analysis.setResultJson(resultJson);
            analysis.setStatus(AnalysisStatus.COMPLETED);
            analysisRepository.save(analysis);

        } catch (Exception e) {
            analysis.setStatus(AnalysisStatus.FAILED);
            analysis.setErrorMessage(e.getMessage());
            analysisRepository.save(analysis);
        }
    }
}