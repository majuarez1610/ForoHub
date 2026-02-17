package com.service.ForoHub.domain.response;

import com.service.ForoHub.domain.topic.TopicRepository;
import com.service.ForoHub.domain.user.UserRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service that contains business rules for creating and listing responses.
 */
@Service
@RequiredArgsConstructor
public class ResponseService {

    private final ResponseRepository responseRepository;
    private final TopicRepository topicRepository;
    private final UserRepository userRepository;

    /**
     * Creates a new response.
     *
     * Business rules:
     *  - All fields are required (handled by @Valid + manual FK existence checks).
     *  - No duplicate response for the same topic + author + message.
     */
    @Transactional
    public ResponseCreatedResponse create(ResponseCreateRequest data) {

        // 1) FK existence checks
        if (!topicRepository.existsById(data.getTopicId())) {
            throw new ValidationException("Topic does not exist: " + data.getTopicId());
        }

        if (!userRepository.existsById(data.getAuthorId())) {
            throw new ValidationException("Author does not exist: " + data.getAuthorId());
        }

        // 2) Duplicate rule (topic + author + same message)
        if (responseRepository.existsByTopicIdAndAuthorIdAndMessage(
                data.getTopicId(),
                data.getAuthorId(),
                data.getMessage()
        )) {
            throw new ValidationException("Duplicate response: same topic, author and message already exists.");
        }

        // 3) Create and persist
        var topic = topicRepository.getReferenceById(data.getTopicId());
        var author = userRepository.getReferenceById(data.getAuthorId());

        var response = new ForumResponse(data.getMessage(), topic, author);
        responseRepository.save(response);

        return ResponseCreatedResponse.fromEntity(response);
    }

    /**
     * Lists responses of a topic (paginated).
     */
    @Transactional(readOnly = true)
    public Page<ResponseListResponse> listByTopic(Long topicId, Pageable pageable) {
        if (!topicRepository.existsById(topicId)) {
            throw new ValidationException("Topic does not exist: " + topicId);
        }

        return responseRepository.findByTopicId(topicId, pageable)
                .map(ResponseListResponse::fromEntity);
    }
}
