package dev.example.springaistarter.web;

import dev.example.springaistarter.service.ChatService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ChatControllerTest {

    @Test
    void delegatesMessageToService() {
        ChatService service = mock(ChatService.class);
        when(service.answer("What is RAG?")).thenReturn("Retrieval-augmented generation.");

        ChatResponse response = new ChatController(service)
                .chat(new ChatRequest("What is RAG?"));

        assertEquals("Retrieval-augmented generation.", response.answer());
        verify(service).answer("What is RAG?");
    }
}
