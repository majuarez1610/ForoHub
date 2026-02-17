package com.service.ForoHub.domain.response;

import lombok.*;

import java.time.LocalDateTime;

/**
 * Lightweight DTO used when listing responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseListResponse {

    private Long id;
    private String message;
    private LocalDateTime createdAt;
    private Boolean solution;
    private Long authorId;

    public static ResponseListResponse fromEntity(ForumResponse entity) {
        return ResponseListResponse.builder()
                .id(entity.getId())
                .message(entity.getMessage())
                .createdAt(entity.getCreatedAt())
                .solution(entity.getSolution())
                .authorId(entity.getAuthor().getId())
                .build();
    }
}
