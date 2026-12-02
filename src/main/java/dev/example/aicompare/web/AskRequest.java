package dev.example.aicompare.web;

import jakarta.validation.constraints.NotBlank;

public record AskRequest(@NotBlank String question) { }
