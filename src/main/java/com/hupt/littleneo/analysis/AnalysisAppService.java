package com.hupt.littleneo.analysis;

import com.hupt.littleneo.analysis.dto.AnalysisStatusResponse;
import com.hupt.littleneo.analysis.dto.SubmitAnalysisRequest;
import com.hupt.littleneo.analysis.dto.SubmitAnalysisResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hupt.littleneo.model.ProfileResult;
import com.hupt.littleneo.repository.ProfileResultRepository;
import org.springframework.stereotype.Service;

@Service
public class AnalysisAppService {

    private final AnalysisRepository analysisRepository;
    private final AnalysisWorker analysisWorker;
    //private final ObjectMapper objectMapper;
    private final ProfileResultRepository profileResultRepository;

    public AnalysisAppService(
            AnalysisRepository analysisRepository,
            AnalysisWorker analysisWorker,
            //ObjectMapper objectMapper,
            ProfileResultRepository profileResultRepository
    ) {
        this.analysisRepository = analysisRepository;
        this.analysisWorker = analysisWorker;
        //this.objectMapper = objectMapper;
        this.profileResultRepository = profileResultRepository;
    }

   /* public SubmitAnalysisResponse submit(SubmitAnalysisRequest request) {
        try {
            String inputJson = objectMapper.writeValueAsString(request);

            Analysis analysis = new Analysis();
            analysis.setProfileId(request.profileId());
            analysis.setInputJson(inputJson);
            analysis.setStatus(AnalysisStatus.PENDING);

            analysis = analysisRepository.save(analysis);

            analysisWorker.process(analysis.getId());

            return new SubmitAnalysisResponse(
                    analysis.getId(),
                    analysis.getStatus().name(),
                    "Analiz kuyruğa alındı"
            );
        } catch (Exception e) {
            throw new RuntimeException("Submit failed", e);
        }
    }

    public AnalysisStatusResponse getById(Long id) {
        Analysis analysis = analysisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Analysis not found"));

        return new AnalysisStatusResponse(
                analysis.getId(),
                analysis.getProfileId(),
                analysis.getStatus().name(),
                analysis.getResultJson(),
                analysis.getErrorMessage()
        );
    }*/
    public void createForProfileResult(Long profileResultId) {
        ProfileResult profileResult = profileResultRepository.findById(profileResultId)
                .orElseThrow(() -> new RuntimeException("ProfileResult not found"));

        Analysis analysis = new Analysis();
        analysis.setProfileResultId(profileResult.getId());
        analysis.setStatus(AnalysisStatus.PENDING);

        analysis = analysisRepository.save(analysis);

        analysisWorker.process(analysis.getId());
    }

}