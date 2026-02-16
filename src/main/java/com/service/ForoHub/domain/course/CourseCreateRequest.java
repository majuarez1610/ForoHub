package com.service.ForoHub.domain.course;

import jakarta.validation.constraints.NotBlank;

public record CourseCreateRequest(
        @NotBlank String name,
        @NotBlank String category
) {
}
