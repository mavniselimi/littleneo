package com.hupt.littleneo.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hupt.littleneo.model.Question;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class QuestionService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private List<Question> questions = new ArrayList<>();

    @PostConstruct
    public void loadQuestions() {
        try {
            InputStream inputStream = new ClassPathResource("questions.json").getInputStream();
            this.questions = objectMapper.readValue(inputStream, new TypeReference<List<Question>>() {});
            this.questions.sort(Comparator.comparingInt(Question::getQid));
        } catch (Exception e) {
            throw new RuntimeException("questions.json okunamadı", e);
        }
    }

    public List<Question> getAllQuestions() {
        return questions;
    }

    public Question getQuestionById(int qid) {
        return questions.stream()
                .filter(q -> q.getQid() == qid)
                .findFirst()
                .orElse(null);
    }

    public int getTotalQuestionCount() {
        return questions.size();
    }

    public Question getQuestionByIndex(int index) {
        if (index < 0 || index >= questions.size()) {
            return null;
        }
        return questions.get(index);
    }
}