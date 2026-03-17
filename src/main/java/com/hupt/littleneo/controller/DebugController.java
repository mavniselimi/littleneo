package com.hupt.littleneo.controller;


import com.hupt.littleneo.analysis.Analysis;
import com.hupt.littleneo.analysis.AnalysisRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/debug")
public class DebugController {

    private final AnalysisRepository analysisRepository;

    public DebugController(AnalysisRepository analysisRepository) {
        this.analysisRepository = analysisRepository;
    }

    @GetMapping("/analyses")
    public List<Analysis> getAll() {
        return analysisRepository.findAll();
    }
}