package com.service.ForoHub.domain.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO used to receive the JSON payload for creating topics.
 */
public record TopicCreateRequest(
        @NotBlank String title,
        @NotBlank String message,
        @NotNull Long authorId,
        @NotNull Long courseId
) {}
