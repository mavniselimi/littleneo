package com.hupt.littleneo.controller;

import com.hupt.littleneo.dto.ProfileResultResponse;
import com.hupt.littleneo.dto.ResultDetailResponse;
import com.hupt.littleneo.model.User;
import com.hupt.littleneo.service.ResultsService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
public class ResultsController {

    private final ResultsService resultsService;

    public ResultsController(ResultsService resultsService) {
        this.resultsService = resultsService;
    }

    @GetMapping
    public List<ProfileResultResponse> getFinishedResults(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return resultsService.getFinishedResults(user.getId());
    }

    @GetMapping("/{profileResultId}")
    public ResultDetailResponse getFinishedResultDetail(@PathVariable Long profileResultId,
                                                        Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return resultsService.getFinishedResultDetail(user.getId(), profileResultId);
    }
}