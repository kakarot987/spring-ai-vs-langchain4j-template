package dev.example.springaistarter.web;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RequestValidationAdvice {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ApiError> invalidRequest(MethodArgumentNotValidException ignored) {
        return ResponseEntity.badRequest()
                .body(new ApiError("INVALID_REQUEST", "message must contain 1 to 4000 characters"));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<ApiError> unreadableRequest(HttpMessageNotReadableException ignored) {
        return ResponseEntity.badRequest()
                .body(new ApiError("INVALID_JSON", "Provide a JSON object containing message"));
    }

    public record ApiError(String code, String message) {
    }
}
