package com.example.resumeRoast.utils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration; // in milliseconds

    public String generateToken(String username) {
        return Jwts.builder()
                .claims()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .and()
                .signWith(getSignKey())
                .compact();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean validateToken(String token, String expectedUsername) {
        String username = extractUsername(token);
        Date expirationDate = extractAllClaims(token).getExpiration();
        return username.equals(expectedUsername) && expirationDate.after(new Date());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser() // Correct: starts the builder
                .verifyWith((SecretKey) getSignKey()) // <-- CHANGE: Use verifyWith
                .build()
                .parseSignedClaims(token) // <-- CHANGE: Use parseSignedClaims
                .getPayload();
    }

    private Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

