package com.service.ForoHub.domain.topic;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    /**
     * Business rule: do not allow duplicate topics with the same title and message.
     * Case-insensitive comparison.
     */
    boolean existsByTitleIgnoreCaseAndMessage(String title, String message);
}
