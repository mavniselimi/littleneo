package com.hupt.littleneo.chat.service;

import com.hupt.littleneo.chat.dto.Message;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeminiChatService {

    private final Client client;

    @Value("${app.gemini.model}")
    private String model;

    public GeminiChatService(Client client) {
        this.client = client;
    }

    public String generateReply(
            String baseSummary,
            String memorySummary,
            List<Message> recentMessages
    ) {
        System.out.println("GeminiChatService-GenerateReply");
        String prompt = buildChatPrompt(baseSummary, memorySummary, recentMessages);
        System.out.println(prompt);
        try {
            GenerateContentResponse response =
                    client.models.generateContent(model, prompt, null);

            String text = response.text();
            return text == null || text.isBlank()
                    ? "Şu anda uygun bir cevap üretemedim."
                    : text.trim();

        } catch (Exception e) {
            System.err.println("GeminiChatService-GenerateReplyError");
            throw new RuntimeException("Gemini chat failed", e);
        }
    }

    private String buildChatPrompt(
            String baseSummary,
            String memorySummary,
            List<Message> recentMessages
    ) {
        StringBuilder sb = new StringBuilder();

        sb.append("""
                Sen kullanıcıyla Türkçe konuşan destekleyici bir sohbet asistanısın.
                Kurallar:
                - Klinik tanı koyma.
                - Kullanıcının test özetini bağlam olarak kullan ama her cevabı sadece teste indirgeme.
                - Doğal, sıcak ve net konuş.
                - Gereksiz uzun yazma.
                - JSON döndürme, düz metin cevap ver.

                SABİT TEST ÖZETİ:
                """);

        sb.append(baseSummary == null ? "" : baseSummary).append("\n\n");

        sb.append("KONUŞMA HAFIZASI:\n");
        sb.append(memorySummary == null ? "" : memorySummary).append("\n\n");

        sb.append("SON MESAJLAR:\n");
        for (Message message : recentMessages) {
            sb.append(message.getRole().name()).append(": ")
                    .append(message.getContent()).append("\n");
        }

        sb.append("\nŞimdi kullanıcıya uygun şekilde cevap ver.");

        return sb.toString();
    }
}