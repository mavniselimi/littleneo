package com.hupt.littleneo.analysis;

import com.hupt.littleneo.analysis.dto.AnalysisResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.HttpOptions;
import com.google.genai.types.HttpRetryOptions;
import com.google.genai.types.Schema;
import com.google.genai.types.Type;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class GeminiAnalysisService {

    private final Client client;
    private final ObjectMapper objectMapper;

    @Value("${app.gemini.model}")
    private String model;

    public GeminiAnalysisService(Client client, ObjectMapper objectMapper) {
        this.client = client;
        this.objectMapper = objectMapper;
    }

    public AnalysisResult analyze(String inputJson) {
        try {
            String prompt = PromptBuilder.build(inputJson);

            Schema schema = Schema.builder()
                    .type(Type.Known.OBJECT)
                    .properties(Map.of(
                            "summary", Schema.builder().type(Type.Known.STRING).build(),
                            "strengths", Schema.builder()
                                    .type(Type.Known.ARRAY)
                                    .items(Schema.builder().type(Type.Known.STRING))
                                    .build(),
                            "risks", Schema.builder()
                                    .type(Type.Known.ARRAY)
                                    .items(Schema.builder().type(Type.Known.STRING))
                                    .build(),
                            "socialStyle", Schema.builder().type(Type.Known.STRING).build(),
                            "workStyle", Schema.builder().type(Type.Known.STRING).build(),
                            "developmentTips", Schema.builder()
                                    .type(Type.Known.ARRAY)
                                    .items(Schema.builder().type(Type.Known.STRING))
                                    .build(),
                            "confidenceNote", Schema.builder().type(Type.Known.STRING).build()
                    ))
                    .required(
                            "summary",
                            "strengths",
                            "risks",
                            "socialStyle",
                            "workStyle",
                            "developmentTips",
                            "confidenceNote"
                    )
                    .build();

            GenerateContentConfig config = GenerateContentConfig.builder()
                    .responseMimeType("application/json")
                    .responseSchema(schema)
                    .candidateCount(1)
                    .httpOptions(
                            HttpOptions.builder()
                                    .retryOptions(
                                            HttpRetryOptions.builder()
                                                    .attempts(3)
                                                    .httpStatusCodes(408, 429)
                                    )
                    )
                    .build();

            GenerateContentResponse response =
                    client.models.generateContent(model, prompt, config);

            String json = response.text();
            return objectMapper.readValue(json, AnalysisResult.class);

        } catch (Exception e) {
            throw new RuntimeException("Gemini analysis failed", e);
        }
    }
}