package dev.example.aicompare.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service("spring-ai")
public class SpringAiAnswerService implements AiAnswerService {

    private final ChatClient chatClient;

    public SpringAiAnswerService(ChatClient.Builder builder) {
        this.chatClient = builder.defaultSystem(PromptPolicy.SYSTEM).build();
    }

    @Override
    public String answer(String question) {
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
