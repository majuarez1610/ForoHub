package com.service.ForoHub.domain.response;

import lombok.*;

import java.time.LocalDateTime;

/**
 * Response DTO returned after creating a new response.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseCreatedResponse {

    private Long id;
    private String message;
    private LocalDateTime createdAt;
    private Boolean solution;
    private Long topicId;
    private Long authorId;

    /**
     * Maps entity -> DTO.
     */
    public static ResponseCreatedResponse fromEntity(ForumResponse entity) {
        return ResponseCreatedResponse.builder()
                .id(entity.getId())
                .message(entity.getMessage())
                .createdAt(entity.getCreatedAt())
                .solution(entity.getSolution())
                .topicId(entity.getTopic().getId())
                .authorId(entity.getAuthor().getId())
                .build();
    }
}
