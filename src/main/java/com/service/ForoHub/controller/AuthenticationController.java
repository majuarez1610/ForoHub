package com.service.ForoHub.controller;

import com.service.ForoHub.domain.user.LoginRequest;
import com.service.ForoHub.domain.user.User;
import com.service.ForoHub.infra.security.JwtTokenResponse;
import com.service.ForoHub.infra.security.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

/**
 * Login endpoint:
 * - Validates credentials using AuthenticationManager
 * - Returns a JWT token if authentication succeeds
 */
@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest data) {

        var authToken = new UsernamePasswordAuthenticationToken(
                data.email(),
                data.password()
        );

        var authentication = authenticationManager.authenticate(authToken);

        var user = (User) authentication.getPrincipal();
        var jwtToken = tokenService.generateToken(user);

        return ResponseEntity.ok(new JwtTokenResponse(jwtToken));
    }
}
