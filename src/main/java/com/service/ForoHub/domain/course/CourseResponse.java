package com.service.ForoHub.domain.course;


public record CourseResponse(
        Long id,
        String name,
        String category
) {
    public CourseResponse(Course course){
        this(
                course.getId(),
                course.getName(),
                course.getCategory()
        );
    }
}
