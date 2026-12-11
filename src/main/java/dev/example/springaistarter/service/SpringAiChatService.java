package dev.example.springaistarter.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SpringAiChatService implements ChatService {

    private final ChatClient chatClient;

    public SpringAiChatService(
            ChatClient.Builder builder,
            @Value("${app.ai.system-prompt}") String systemPrompt) {
        this.chatClient = builder.defaultSystem(systemPrompt).build();
    }

    @Override
    public String answer(String message) {
        String content = chatClient.prompt()
                .user(message)
                .call()
                .content();
        return content == null ? "" : content;
    }
}
