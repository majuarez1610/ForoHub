package com.service.ForoHub.domain.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * Request DTO used to create a new response.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseCreateRequest {

    /**
     * Response message body (required).
     */
    @NotBlank
    private String message;

    /**
     * The topic this response belongs to (required).
     */
    @NotNull
    private Long topicId;

    /**
     * The user who wrote the response (required).
     */
    @NotNull
    private Long authorId;
}
