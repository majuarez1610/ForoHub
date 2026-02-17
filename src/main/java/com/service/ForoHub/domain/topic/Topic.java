package com.service.ForoHub.domain.topic;

import com.service.ForoHub.domain.course.Course;
import com.service.ForoHub.domain.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Represents a forum topic posted by a user in a specific course.
 * Mapped to the "topics" table created by Flyway.
 */
@Entity
@Table(name = "topics")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Topic title (required).
     */
    @Column(nullable = false)
    private String title;

    /**
     * Topic message/body (required).
     * In DB this is TEXT.
     */
    @Lob
    @Column(nullable = false)
    private String message;

    /**
     * Topic creation timestamp (required).
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Topic status (required).
     * Stored as VARCHAR in DB.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TopicStatus status;

    /**
     * Author (required) -> FK topics.author_id -> users.id
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    /**
     * Course (required) -> FK topics.course_id -> courses.id
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    public Topic(String title, String message, User author, Course course) {
        this.title = title;
        this.message = message;
        this.author = author;
        this.course = course;
        this.createdAt = LocalDateTime.now();
        this.status = TopicStatus.OPEN; // default status for new topics
    }
}
