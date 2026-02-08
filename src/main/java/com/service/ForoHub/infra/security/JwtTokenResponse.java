package com.service.ForoHub.infra.security;

/**
 * Response body returned after a successful login
 */
public record JwtTokenResponse(String token) {
}
