package com.service.ForoHub.infra.exceptions;

import jakarta.validation.ValidationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Standardizes validation errors in API responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    public record FieldValidationError(String field, String message) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<FieldValidationError>> handle400(MethodArgumentNotValidException ex) {
        var errors = ex.getFieldErrors().stream()
                .map(e -> new FieldValidationError(e.getField(), e.getDefaultMessage()))
                .toList();
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleBusinessValidation(ValidationException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
