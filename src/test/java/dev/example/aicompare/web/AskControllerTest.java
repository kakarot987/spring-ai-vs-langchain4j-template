package dev.example.aicompare.web;

import dev.example.aicompare.service.AiAnswerService;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/** Pure unit tests: no OpenAI API key and no network calls are needed. */
class AskControllerTest {

    private final AiAnswerService springAi = mock(AiAnswerService.class);
    private final AiAnswerService langChain4j = mock(AiAnswerService.class);
    private final AskController controller = new AskController(springAi, langChain4j);

    @Test
    void routesToSpringAi() {
        when(springAi.answer("What is a record?")).thenReturn("An immutable data carrier.");

        AskResponse response = controller.ask("spring-ai", new AskRequest("What is a record?"));

        assertEquals("spring-ai", response.framework());
        assertEquals("An immutable data carrier.", response.answer());
        verify(springAi).answer("What is a record?");
        verifyNoInteractions(langChain4j);
    }

    @Test
    void routesToLangChain4j() {
        when(langChain4j.answer("Explain RAG")).thenReturn("Retrieve then generate.");

        AskResponse response = controller.ask("langchain4j", new AskRequest("Explain RAG"));

        assertEquals("langchain4j", response.framework());
        assertEquals("Retrieve then generate.", response.answer());
        verify(langChain4j).answer("Explain RAG");
        verifyNoInteractions(springAi);
    }

    @Test
    void rejectsUnknownFramework() {
        assertThrows(ResponseStatusException.class,
                () -> controller.ask("other", new AskRequest("Hello")));
        verifyNoInteractions(springAi, langChain4j);
    }
}
