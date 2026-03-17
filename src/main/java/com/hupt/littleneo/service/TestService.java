package com.hupt.littleneo.service;

import com.hupt.littleneo.analysis.AnalysisAppService;
import com.hupt.littleneo.dto.SubmitAnswerRequest;
import com.hupt.littleneo.dto.TestSessionResponse;
import com.hupt.littleneo.dto.TraitScoreDto;
import com.hupt.littleneo.model.Answer;
import com.hupt.littleneo.model.ProfileResult;
import com.hupt.littleneo.model.Question;
import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.model.User;
import com.hupt.littleneo.repository.AnswerRepository;
import com.hupt.littleneo.repository.ProfileResultRepository;
import com.hupt.littleneo.repository.TraitScoreRepository;
import com.hupt.littleneo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class TestService {

    private final UserRepository userRepository;
    private final ProfileResultRepository profileResultRepository;
    private final AnswerRepository answerRepository;
    private final QuestionService questionService;
    private final ScoreCalculatorService scoreCalculatorService;
    private final TraitScoreRepository traitScoreRepository;
    private final AnalysisAppService analysisAppService;

    public TestService(UserRepository userRepository,
                       ProfileResultRepository profileResultRepository,
                       AnswerRepository answerRepository,
                       QuestionService questionService,
                       ScoreCalculatorService scoreCalculatorService,
                       TraitScoreRepository traitScoreRepository,
                       AnalysisAppService analysisAppService) {
        this.userRepository = userRepository;
        this.profileResultRepository = profileResultRepository;
        this.answerRepository = answerRepository;
        this.questionService = questionService;
        this.scoreCalculatorService = scoreCalculatorService;
        this.traitScoreRepository = traitScoreRepository;
        this.analysisAppService = analysisAppService;
    }

    @Transactional
    public TestSessionResponse startOrResumeTest(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ProfileResult profileResult = profileResultRepository
                .findFirstByUserIdAndFinishedFalseOrderByStartedAtDesc(userId)
                .orElseGet(() -> {
                    ProfileResult newResult = new ProfileResult(user);
                    return profileResultRepository.save(newResult);
                });

        return buildSessionResponse(profileResult);
    }

    @Transactional
    public TestSessionResponse submitAnswer(Long currentUserId,SubmitAnswerRequest request) {
        ProfileResult profileResult = profileResultRepository.findById(request.getProfileResultId())
                .orElseThrow(() -> new RuntimeException("ProfileResult not found"));

        if (!profileResult.getUser().getId().equals(currentUserId)) {
            throw new RuntimeException("This profile result does not belong to this user");
        }

        if (profileResult.isFinished()) {
            throw new RuntimeException("This test session is already finished");
        }

        Question currentQuestion = questionService.getQuestionByIndex(profileResult.getCurrentQuestionIndex());

        if (currentQuestion == null) {
            throw new RuntimeException("No current question found");
        }

        if (currentQuestion.getQid() != request.getQuestionId()) {
            throw new RuntimeException("Question order mismatch");
        }

        int rawAnswer = request.getAnswerValue();
        int effectiveScore = scoreCalculatorService.calculateEffectiveScore(
                rawAnswer,
                currentQuestion.isReverseScored()
        );

        Answer answer = new Answer();
        answer.setProfileResult(profileResult);
        answer.setQuestionId(currentQuestion.getQid());
        answer.setAnswerValue(rawAnswer);
        answer.setEffectiveScore(effectiveScore);
        answer.setSubCoding(currentQuestion.getSubCoding());
        answer.setSubParameterName(currentQuestion.getSubparameter());
        answer.setUpCoding(currentQuestion.getUpCoding());
        answer.setUpParameterName(currentQuestion.getUpparameter());
        answer.setReverseScored(currentQuestion.isReverseScored());

        answerRepository.save(answer);

        scoreCalculatorService.updateScores(
                profileResult,
                currentQuestion.getSubCoding(),
                currentQuestion.getSubparameter(),
                currentQuestion.getUpCoding(),
                currentQuestion.getUpparameter(),
                effectiveScore
        );

        profileResult.setCurrentQuestionIndex(profileResult.getCurrentQuestionIndex() + 1);
        boolean justFinished = false;

        if (profileResult.getCurrentQuestionIndex() >= questionService.getTotalQuestionCount()) {
            profileResult.setFinished(true);
            profileResult.setFinishedAt(java.time.LocalDateTime.now());
            profileResult.setSummaryText("");
            justFinished=true;
        }
        profileResultRepository.save(profileResult);
        if (justFinished) {
            analysisAppService.createForProfileResult(profileResult.getId());
        }


        return buildSessionResponse(profileResult);

    }

    @Transactional(readOnly = true)
    public TestSessionResponse getSessionState(Long profileResultId, Long currentUserId) {
        ProfileResult profileResult = profileResultRepository.findById(profileResultId)
                .orElseThrow(() -> new RuntimeException("ProfileResult not found"));

        if (!profileResult.getUser().getId().equals(currentUserId)) {
            throw new RuntimeException("This profile result does not belong to this user");
        }

        return buildSessionResponse(profileResult);
    }

    private TestSessionResponse buildSessionResponse(ProfileResult profileResult) {
        TestSessionResponse response = new TestSessionResponse();
        response.setProfileResultId(profileResult.getId());
        response.setFinished(profileResult.isFinished());
        response.setCurrentQuestionIndex(profileResult.getCurrentQuestionIndex());
        response.setTotalQuestions(questionService.getTotalQuestionCount());

        if (!profileResult.isFinished()) {
            response.setCurrentQuestion(questionService.getQuestionByIndex(profileResult.getCurrentQuestionIndex()));
        } else {
            response.setCurrentQuestion(null);
        }

        List<TraitScoreDto> scoreDtos = traitScoreRepository.findAllByProfileResultId(profileResult.getId())
                .stream()
                .sorted(Comparator.comparing(TraitScore::getTraitCode))
                .map(TraitScoreDto::new)
                .toList();

        response.setScores(scoreDtos);

        return response;
    }
}