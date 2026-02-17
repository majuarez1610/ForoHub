package com.service.ForoHub.domain.topic;

import com.service.ForoHub.domain.course.CourseRepository;
import com.service.ForoHub.domain.user.UserRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Encapsulates topic business rules and persistence logic.
 */
@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    /**
     * Creates a new topic enforcing:
     * - required fields validation (@Valid in controller)
     * - no duplicates (same title + message)
     * - author and course must exist
     */
    @Transactional
    public TopicResponse create(TopicCreateRequest data) {

        // 1) Duplicate check (same title + message)
        if (topicRepository.existsByTitleIgnoreCaseAndMessage(data.title(), data.message())) {
            throw new ValidationException("A topic with the same title and message already exists.");
        }

        // 2) Author must exist
        var author = userRepository.findById(data.authorId())
                .orElseThrow(() -> new ValidationException("Author not found: " + data.authorId()));

        // 3) Course must exist
        var course = courseRepository.findById(data.courseId())
                .orElseThrow(() -> new ValidationException("Course not found: " + data.courseId()));

        // 4) Persist
        var topic = new Topic(data.title(), data.message(), author, course);
        topicRepository.save(topic);

        return new TopicResponse(topic);
    }
}
