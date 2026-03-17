package com.hupt.littleneo.chat.service;

import com.hupt.littleneo.chat.dto.Conversation;
import com.hupt.littleneo.chat.dto.Message;
import com.hupt.littleneo.chat.dto.MessageRole;
import com.hupt.littleneo.service.ResultsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ConversationBootstrapService {

    private final ConversationService conversationService;
    private final MessageService messageService;
    private final ResultsService resultsService;

    public ConversationBootstrapService(
            ConversationService conversationService,
            MessageService messageService,
            ResultsService resultsService
    ) {
        this.conversationService = conversationService;
        this.messageService = messageService;
        this.resultsService = resultsService;
    }

    public Conversation createOrGetFromProfileResult(Long userId, Long profileResultId) {
        String baseSummary = buildBaseSummary(userId, profileResultId);
        String title = "Test Sonucu Sohbeti";

        Conversation conversation = conversationService.getOrCreateConversation(
                userId,
                profileResultId,
                title,
                baseSummary
        );

        List<Message> existingMessages = messageService.getAllMessagesAscending(conversation);
        if (existingMessages.isEmpty()) {
            messageService.addMessage(
                    conversation,
                    MessageRole.SYSTEM,
                    baseSummary,
                    "Initial test-based conversation summary",
                    null
            );
        }

        return conversationService.save(conversation);
    }

    private String buildBaseSummary(Long userId, Long profileResultId) {
        // Burada senin ResultsService detay DTO'ndan veri çekebilirsin.
        // Bu kısmı mevcut DTO yapına göre uyarlayacaksın.
        var resultDetail = resultsService.getFinishedResultDetail(userId, profileResultId);

        String summaryText = resultDetail.getSummaryText();
        //String analysisText = resultDetail.getLatestAnalysis() != null ? resultDetail.getLatestAnalysis().getAnalysisText() : null;

        StringBuilder sb = new StringBuilder();
        sb.append("Yapılan teste göre kullanıcı için başlangıç analizi şöyledir:\n\n");

        if (summaryText != null && !summaryText.isBlank()) {
            sb.append(summaryText.trim()).append("\n\n");
        }

       /* if (analysisText != null && !analysisText.isBlank()) {
            sb.append("Ek analiz:\n").append(analysisText.trim());
        }*/

        return sb.toString().trim();
    }
}