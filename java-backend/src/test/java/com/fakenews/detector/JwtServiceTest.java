package com.fakenews.detector;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JwtServiceTest {

    private static final String SECRET = "test-secret-key-that-is-at-least-32-characters-long";

    private final JwtService service = new JwtService(SECRET, 60000);

    @Test
    void tokenContainsTheUsername() {
        String token = service.generateToken("bhavana");
        assertEquals("bhavana", service.extractUsername(token));
    }

    @Test
    void freshTokenIsValid() {
        assertTrue(service.isValid(service.generateToken("bhavana")));
    }

    @Test
    void garbageTextIsNotValid() {
        assertFalse(service.isValid("this-is-not-a-token"));
    }

    @Test
    void tamperedTokenIsNotValid() {
        String token = service.generateToken("bhavana");
        String tampered = token.substring(0, token.length() - 2) + "xx";
        assertFalse(service.isValid(tampered));
    }

    @Test
    void expiredTokenIsNotValid() {
        JwtService shortLived = new JwtService(SECRET, -1000);
        assertFalse(shortLived.isValid(shortLived.generateToken("bhavana")));
    }
}