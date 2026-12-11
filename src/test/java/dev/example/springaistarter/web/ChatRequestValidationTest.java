package dev.example.springaistarter.web;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChatRequestValidationTest {

    @Test
    void rejectsEmptyAndOversizedMessages() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

            assertFalse(validator.validate(new ChatRequest("   ")).isEmpty());
            assertFalse(validator.validate(new ChatRequest("x".repeat(4001))).isEmpty());
            assertTrue(validator.validate(new ChatRequest("Explain Spring AI")).isEmpty());
        }
    }
}
