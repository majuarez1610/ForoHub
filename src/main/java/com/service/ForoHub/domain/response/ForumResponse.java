package com.service.ForoHub.domain.response;

import com.service.ForoHub.domain.topic.Topic;
import com.service.ForoHub.domain.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entity that represents a forum response (reply) to a topic.
 *
 * Table: responses
 * Columns:
 *  - id (PK)
 *  - message (TEXT)
 *  - created_at (DATETIME)
 *  - solution (BOOLEAN)
 *  - topic_id (FK -> topics.id)
 *  - author_id (FK -> users.id)
 */
@Table(name = "responses")
@Entity(name = "ForumResponse")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class ForumResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The response body.
     * MySQL column is TEXT, so we map it as LOB.
     */
    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    /**
     * Creation date/time.
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Indicates if this response is the accepted solution for the topic.
     */
    @Column(nullable = false)
    private Boolean solution = false;

    /**
     * Many responses belong to one topic.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topic_id", nullable = false)
    private Topic topic;

    /**
     * Many responses belong to one author (user).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    /**
     * Convenience constructor for creating a new response.
     */
    public ForumResponse(String message, Topic topic, User author) {
        this.message = message;
        this.topic = topic;
        this.author = author;
        this.solution = false;
    }

    /**
     * Automatically sets createdAt before inserting into database.
     */
    @PrePersist
    private void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.solution == null) {
            this.solution = false;
        }
    }
}
