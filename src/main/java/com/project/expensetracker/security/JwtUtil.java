package com.project.expensetracker.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final SecretKey key =
            Keys.hmacShaKeyFor(
            "mysecretkeymysecretkeymysecretkey12"
            .getBytes());

    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                        System.currentTimeMillis()
                        + 86400000))
                .signWith(key)
                .compact();
    }
    public String extractUsername(String token) {

        return Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
        }
        public boolean validateToken(
        String token,
        String username) {

        String extractedUsername =
            extractUsername(token);

        return extractedUsername
            .equals(username);
        }
}