package com.service.ForoHub.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.service.ForoHub.domain.user.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * Generates and validates JWT tokens using Auth0 java-jwt.
 *
 * Important: Do NOT name any variable "JWT", otherwise it will shadow the JWT class.
 */
@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    private static final String ISSUER = "forohub";

    /**
     * Creates a signed JWT token for the authenticated user.
     */
    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);

        return JWT.create()
                .withIssuer(ISSUER)
                .withSubject(user.getEmail())
                .withExpiresAt(expirationTime())
                .sign(algorithm);
    }

    /**
     * Validates the token signature/issuer and returns the subject (email).
     */
    public String getSubject(String token) throws JWTVerificationException {
        Algorithm algorithm = Algorithm.HMAC256(secret);

        return JWT.require(algorithm)
                .withIssuer(ISSUER)
                .build()
                .verify(token)
                .getSubject();
    }

    private Instant expirationTime() {
        return LocalDateTime.now()
                .plusMinutes(50)
                .toInstant(ZoneOffset.of("-06:00"));
    }
}
