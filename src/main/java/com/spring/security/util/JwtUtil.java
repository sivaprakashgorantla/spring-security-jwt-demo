package com.spring.security.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private SecretKey secretKey = Keys.hmacShaKeyFor(SECRET.getBytes());
    private static final String SECRET = "sivaprakash9393872078sivaprakash9393872078"; // Must be at least 256 bits for HS256
    private Long EXPIRATION_TIME = 1000 * 60 * 60L; // 1 hour

    public String generateToken(String username) {

        Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}