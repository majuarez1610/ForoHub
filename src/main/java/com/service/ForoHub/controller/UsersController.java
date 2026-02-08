package com.service.ForoHub.controller;


import com.service.ForoHub.domain.user.AuthenticationService;
import com.service.ForoHub.domain.user.UserRegistrationRequest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Public endpoint to register new users.
 * The raw password received from Insomnia is hashed with BCrypt before saving.
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsersController {

    private final AuthenticationService authenticationService;

    @PostMapping
    public ResponseEntity<?> register(@RequestBody @Valid UserRegistrationRequest data) {
        authenticationService.registerUser(data);
        return ResponseEntity.ok().build();
    }
}
