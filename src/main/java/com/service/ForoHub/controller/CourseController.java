package com.service.ForoHub.controller;

import com.service.ForoHub.domain.course.CourseCreateRequest;
import com.service.ForoHub.domain.course.CourseResponse;
import com.service.ForoHub.domain.course.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    /***
     * Register a new course
     */
    @PostMapping
    public ResponseEntity<CourseResponse> create(@Valid @RequestBody CourseCreateRequest courseCreateReques,
                                                 UriComponentsBuilder uriComponentsBuilder) {
        CourseResponse created = courseService.create(courseCreateReques);

        var uri = uriComponentsBuilder.path("/courses/{id}")
                .buildAndExpand(created.id())
                .toUri();

        return ResponseEntity.created(uri).body(created);

    }
}
