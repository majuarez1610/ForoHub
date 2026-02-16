package com.service.ForoHub.domain.course;


import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Encapsulates course business rules and persistence
 */
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    /**
     * Creates a new course and persists it
     */

    @Transactional
    public CourseResponse create(CourseCreateRequest data) {
        //Prevent duplicates by (name + category)
        if (courseRepository.existsByNameIgnoreCaseAndCategoryIgnoreCase(
                data.name(),
                data.category()
        )) {
            throw new ValidationException("A course with the same name and category already exists");
        }

        Course course = new Course(data.name(), data.category());
        courseRepository.save(course);

        return new CourseResponse(course);
    }
}
