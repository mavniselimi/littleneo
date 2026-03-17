/*package com.hupt.littleneo.service;

import com.hupt.littleneo.dto.ProfileResultResponse;
import com.hupt.littleneo.dto.TraitScoreDto;
import com.hupt.littleneo.model.ProfileResult;
import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.repository.ProfileResultRepository;
import com.hupt.littleneo.repository.TraitScoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResultsService {

    private final ProfileResultRepository profileResultRepository;
    private final TraitScoreRepository traitScoreRepository;

    public ResultsService(ProfileResultRepository profileResultRepository,
                          TraitScoreRepository traitScoreRepository) {
        this.profileResultRepository = profileResultRepository;
        this.traitScoreRepository = traitScoreRepository;
    }

    @Transactional(readOnly = true)
    public List<ProfileResultResponse> getFinishedResults(Long currentUserId) {
        List<ProfileResult> finishedResults =
                profileResultRepository.findAllByUserIdAndFinishedTrueOrderByFinishedAtDesc(currentUserId);

        return finishedResults.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProfileResultResponse getFinishedResultDetail(Long currentUserId, Long profileResultId) {
        ProfileResult profileResult = profileResultRepository.findById(profileResultId)
                .orElseThrow(() -> new RuntimeException("ProfileResult not found"));

        if (!profileResult.getUser().getId().equals(currentUserId)) {
            throw new RuntimeException("This profile result does not belong to this user");
        }

        if (!profileResult.isFinished()) {
            throw new RuntimeException("This profile result is not finished yet");
        }

        return mapToResponse(profileResult);
    }

    private ProfileResultResponse mapToResponse(ProfileResult profileResult) {
        ProfileResultResponse response = new ProfileResultResponse();

        response.setProfileResultId(profileResult.getId());
        response.setFinished(profileResult.isFinished());
        response.setStartedAt(profileResult.getStartedAt());
        response.setFinishedAt(profileResult.getFinishedAt());
        response.setSummaryText(profileResult.getSummaryText() == null ? "" : profileResult.getSummaryText());
        response.setAnswerCount(profileResult.getAnswers() == null ? 0 : profileResult.getAnswers().size());

        List<TraitScoreDto> scoreDtos = traitScoreRepository.findAllByProfileResultId(profileResult.getId())
                .stream()
                .map(TraitScoreDto::new)
                .toList();

        response.setScores(scoreDtos);

        return response;
    }
}*/
package com.hupt.littleneo.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hupt.littleneo.analysis.Analysis;
import com.hupt.littleneo.analysis.AnalysisRepository;
import com.hupt.littleneo.analysis.dto.AnalysisResult;
import com.hupt.littleneo.dto.ProfileResultResponse;
import com.hupt.littleneo.dto.ResultDetailResponse;
import com.hupt.littleneo.dto.TraitScoreDto;
import com.hupt.littleneo.model.ProfileResult;
import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.repository.ProfileResultRepository;
import com.hupt.littleneo.repository.TraitScoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class ResultsService {

    private final ProfileResultRepository profileResultRepository;
    private final TraitScoreRepository traitScoreRepository;
    private final AnalysisRepository analysisRepository;
    private final ObjectMapper objectMapper;

    public ResultsService(ProfileResultRepository profileResultRepository,
                          TraitScoreRepository traitScoreRepository,
                          AnalysisRepository analysisRepository,
                          ObjectMapper objectMapper) {
        this.profileResultRepository = profileResultRepository;
        this.traitScoreRepository = traitScoreRepository;
        this.analysisRepository = analysisRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional(readOnly = true)
    public List<ProfileResultResponse> getFinishedResults(Long currentUserId) {
        List<ProfileResult> finishedResults =
                profileResultRepository.findAllByUserIdAndFinishedTrueOrderByFinishedAtDesc(currentUserId);

        return finishedResults.stream()
                .map(this::mapToListResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResultDetailResponse getFinishedResultDetail(Long currentUserId, Long profileResultId) {
        ProfileResult profileResult = profileResultRepository.findById(profileResultId)
                .orElseThrow(() -> new RuntimeException("ProfileResult not found"));

        if (!profileResult.getUser().getId().equals(currentUserId)) {
            throw new RuntimeException("This profile result does not belong to this user");
        }

        if (!profileResult.isFinished()) {
            throw new RuntimeException("This profile result is not finished yet");
        }

        return mapToDetailResponse(profileResult);
    }

    private ProfileResultResponse mapToListResponse(ProfileResult profileResult) {
        ProfileResultResponse response = new ProfileResultResponse();
        response.setProfileResultId(profileResult.getId());
        response.setFinished(profileResult.isFinished());
        response.setStartedAt(profileResult.getStartedAt());
        response.setFinishedAt(profileResult.getFinishedAt());
        response.setSummaryText(profileResult.getSummaryText() == null ? "" : profileResult.getSummaryText());
        response.setAnswerCount(profileResult.getAnswers() == null ? 0 : profileResult.getAnswers().size());
        response.setScores(List.of()); // list ekranında gerek yok
        return response;
    }

    private ResultDetailResponse mapToDetailResponse(ProfileResult profileResult) {
        ResultDetailResponse response = new ResultDetailResponse();

        response.setProfileResultId(profileResult.getId());
        response.setFinished(profileResult.isFinished());
        response.setStartedAt(profileResult.getStartedAt());
        response.setFinishedAt(profileResult.getFinishedAt());
        response.setSummaryText(profileResult.getSummaryText() == null ? "" : profileResult.getSummaryText());
        response.setAnswerCount(profileResult.getAnswers() == null ? 0 : profileResult.getAnswers().size());

        List<TraitScoreDto> scoreDtos = traitScoreRepository.findAllByProfileResultId(profileResult.getId())
                .stream()
                .sorted(Comparator.comparing(TraitScore::getTraitCode))
                .map(TraitScoreDto::new)
                .toList();

        response.setScores(scoreDtos);

        analysisRepository.findTopByProfileResultIdOrderByIdDesc(profileResult.getId())
                .ifPresentOrElse(
                        analysis -> fillAnalysis(response, analysis),
                        () -> response.setAnalysisStatus("NOT_CREATED")
                );

        return response;
    }

    private void fillAnalysis(ResultDetailResponse response, Analysis analysis) {
        response.setAnalysisStatus(analysis.getStatus().name());

        if (analysis.getResultJson() != null && !analysis.getResultJson().isBlank()) {
            try {
                AnalysisResult analysisResult = objectMapper.readValue(
                        analysis.getResultJson(),
                        AnalysisResult.class
                );
                response.setAnalysis(analysisResult);
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse analysis result", e);
            }
        }
    }
}