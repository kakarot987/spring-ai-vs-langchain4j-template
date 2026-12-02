package dev.example.aicompare.config;

import dev.example.aicompare.service.JavaAssistant;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Manually wires stable LangChain4j core into the Spring container. */
@Configuration
public class LangChain4jConfiguration {

    @Bean
    JavaAssistant javaAssistant(
            @Value("${spring.ai.openai.api-key}") String apiKey,
            @Value("${demo.model}") String modelName) {
        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .build();
        return AiServices.create(JavaAssistant.class, model);
    }
}
