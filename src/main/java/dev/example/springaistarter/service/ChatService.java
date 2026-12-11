package dev.example.springaistarter.service;

/** Replace or mock this boundary without coupling HTTP endpoints to a provider. */
public interface ChatService {
    String answer(String message);
}
