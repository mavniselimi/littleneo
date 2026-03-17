package com.hupt.littleneo.controller;

import com.hupt.littleneo.dto.SubmitAnswerRequest;
import com.hupt.littleneo.dto.TestSessionResponse;
import com.hupt.littleneo.model.User;
import com.hupt.littleneo.service.TestService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @PostMapping("/start")
    public TestSessionResponse startOrResume(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return testService.startOrResumeTest(user.getId());
    }

    @PostMapping("/answer")
    public TestSessionResponse submitAnswer(@RequestBody SubmitAnswerRequest request, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return testService.submitAnswer(user.getId(), request);
    }

    @GetMapping("/session/{profileResultId}")
    public TestSessionResponse getSession(@PathVariable Long profileResultId,Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return testService.getSessionState(profileResultId, user.getId());

    }
}