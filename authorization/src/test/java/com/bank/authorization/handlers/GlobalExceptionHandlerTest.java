package com.bank.authorization.handlers;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.bank.authorization.dtos.errors.AuthError;
import com.bank.authorization.exceptions.CustomSignatureVerificationException;
import com.bank.authorization.handlers.GlobalExceptionHandler;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTest {
    private GlobalExceptionHandler exceptionHandler;

    @BeforeEach
    void setUp() {
        exceptionHandler = new GlobalExceptionHandler();
    }

    @Test
    void handleBadCredentials() {
        ResponseEntity<AuthError> response = exceptionHandler.handleBadCredentials(
                new BadCredentialsException("bad credentials")
        );

        assertError(response, "bad credentials", HttpStatus.UNAUTHORIZED);
    }

    @Test
    void handleEntityNotFoundException() {
        ResponseEntity<AuthError> response = exceptionHandler.handleEntityNotFoundException(
                new EntityNotFoundException("entity not found")
        );

        assertError(response, "entity not found", HttpStatus.NOT_FOUND);
    }

    @Test
    void handleJWTVerificationException() {
        ResponseEntity<AuthError> response = exceptionHandler.handleJWTVerificationException(
                new JWTVerificationException("jwt error")
        );

        assertError(response, "jwt error", HttpStatus.UNAUTHORIZED);
    }

    @Test
    void handleTokenExpiredException() {
        ResponseEntity<AuthError> response = exceptionHandler.handleTokenExpiredException(
                new TokenExpiredException("token expired", Instant.parse("2025-11-18T10:30:00Z"))
        );

        assertError(response, "token expired 2025-11-18T10:30:00Z", HttpStatus.UNAUTHORIZED);
    }

    @Test
    void handleCustomSignatureVerificationException() {
        ResponseEntity<AuthError> response = exceptionHandler.handleCustomSignatureVerificationException(
                new CustomSignatureVerificationException("verification error")
        );

        assertError(response, "verification error", HttpStatus.UNAUTHORIZED);
    }

    private void assertError(ResponseEntity<AuthError> response, String message, HttpStatus status) {
        assertThat(response.getStatusCode()).isEqualTo(status);
        Assertions.assertNotNull(response.getBody());
        assertThat(response.getBody().getMessage()).isEqualTo(message);
    }

}