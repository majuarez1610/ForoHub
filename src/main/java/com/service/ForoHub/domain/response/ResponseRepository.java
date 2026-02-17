package com.service.ForoHub.domain.response;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for ForumResponse persistence operations.
 */
public interface ResponseRepository extends JpaRepository<ForumResponse, Long> {

    /**
     * Lists responses by topic id (paginated).
     */
    Page<ForumResponse> findByTopicId(Long topicId, Pageable pageable);

    /**
     * Prevents duplicates for the same topic, same author and same message.
     *
     * IMPORTANT:
     * We do NOT use IgnoreCase here because message is TEXT (CLOB),
     * and Hibernate may fail when applying UPPER() to it.
     */
    boolean existsByTopicIdAndAuthorIdAndMessage(Long topicId, Long authorId, String message);
}
