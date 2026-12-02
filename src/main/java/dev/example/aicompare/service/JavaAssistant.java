package dev.example.aicompare.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/** LangChain4j's declarative AI Service interface. */
public interface JavaAssistant {

    @SystemMessage(PromptPolicy.SYSTEM)
    String chat(@UserMessage String question);
}
