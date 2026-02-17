package com.service.ForoHub.controller;

import com.service.ForoHub.domain.response.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * REST controller for responses.
 */
@RestController
@RequestMapping("/responses")
@RequiredArgsConstructor
public class ResponseController {

    private final ResponseService responseService;

    /**
     * POST /responses
     * Creates a new response.
     */
    @PostMapping
    @Transactional
    public ResponseEntity<ResponseCreatedResponse> create(
            @RequestBody @Valid ResponseCreateRequest data,
            UriComponentsBuilder uriBuilder
    ) {
        var created = responseService.create(data);

        var uri = uriBuilder.path("/responses/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(uri).body(created);
    }

    /**
     * GET /responses?topicId=1
     * Lists responses for a topic (paginated).
     */
    @GetMapping
    public ResponseEntity<Page<ResponseListResponse>> listByTopic(
            @RequestParam Long topicId,
            Pageable pageable
    ) {
        var page = responseService.listByTopic(topicId, pageable);
        return ResponseEntity.ok(page);
    }
}
