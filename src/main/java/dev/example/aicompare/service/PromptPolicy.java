package dev.example.aicompare.service;

/** Shared system instruction used by both frameworks for a comparable starting point. */
public final class PromptPolicy {

    public static final String SYSTEM =
            "You are a helpful Java and Spring AI engineering assistant. "
            + "Answer clearly and concisely. If you are unsure, say so.";

    private PromptPolicy() { }
}
