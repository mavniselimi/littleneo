package com.hupt.littleneo.controller;

import com.hupt.littleneo.model.Question;
import com.hupt.littleneo.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/{qid}")
    public Question getQuestionById(@PathVariable int qid) {
        return questionService.getQuestionById(qid);
    }
}