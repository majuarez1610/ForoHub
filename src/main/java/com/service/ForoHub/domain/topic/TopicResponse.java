package com.service.ForoHub.domain.topic;

import java.time.LocalDateTime;

/**
 * DTO returned after creating a topic.
 * Avoids returning full entities directly.
 */
public record TopicResponse(
        Long id,
        String title,
        String message,
        LocalDateTime createdAt,
        String status,
        Long authorId,
        Long courseId
) {
    public TopicResponse(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreatedAt(),
                topic.getStatus().name(),
                topic.getAuthor().getId(),
                topic.getCourse().getId()
        );
    }
}
