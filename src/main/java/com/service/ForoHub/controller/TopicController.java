package com.service.ForoHub.controller;

import com.service.ForoHub.domain.topic.TopicCreateRequest;
import com.service.ForoHub.domain.topic.TopicResponse;
import com.service.ForoHub.domain.topic.TopicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * REST endpoints for Topics.
 */
@RestController
@RequestMapping("/topics")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;

    /**
     * Registers a new topic.
     * Requires a valid JSON payload and (with your current security config) a JWT token.
     */
    @PostMapping
    public ResponseEntity<TopicResponse> create(@RequestBody @Valid TopicCreateRequest data,
                                                UriComponentsBuilder uriBuilder) {

        TopicResponse created = topicService.create(data);

        var uri = uriBuilder.path("/topics/{id}")
                .buildAndExpand(created.id())
                .toUri();

        return ResponseEntity.created(uri).body(created);
    }
}
