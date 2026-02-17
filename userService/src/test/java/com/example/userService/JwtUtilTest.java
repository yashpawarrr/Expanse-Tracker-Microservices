package com.example.userService;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

class JwtUtilTest {

    private JwtUtil jwtUtil = new JwtUtil();

    @Test
    void shouldGenerateValidToken() {
        String token = jwtUtil.generateToken("test@test.com");

        assertNotNull(token);
        assertEquals("test@test.com", jwtUtil.extractUsername(token));
        assertTrue(jwtUtil.validateToken(token));
    }

    @Test
    void shouldInvalidateExpiredToken() {
        String expiredToken = "someInvalidOrExpiredToken";
        assertFalse(jwtUtil.validateToken(expiredToken));
    }
}
