package com.service.ForoHub.domain.course;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByNameIgnoreCaseAndCategoryIgnoreCase(String name, String category);
}
