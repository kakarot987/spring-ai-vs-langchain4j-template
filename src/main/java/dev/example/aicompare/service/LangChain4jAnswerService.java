package dev.example.aicompare.service;

import org.springframework.stereotype.Service;

@Service("langchain4j")
public class LangChain4jAnswerService implements AiAnswerService {

    private final JavaAssistant assistant;

    public LangChain4jAnswerService(JavaAssistant assistant) {
        this.assistant = assistant;
    }

    @Override
    public String answer(String question) {
        return assistant.chat(question);
    }
}
