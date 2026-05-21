package com.hamdeen.expensetrackerapi.services;

import com.hamdeen.expensetrackerapi.configs.JwtConfiguration;
import com.hamdeen.expensetrackerapi.entities.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
@AllArgsConstructor
public class JwtService {
    private final JwtConfiguration jwtConfiguration;

    public String generateAccessToken(User user) {
        return generateToken(user, jwtConfiguration.getAccessTokenExpiration());
    }

    public String generateRefreshToken(User user) {
        return generateToken(user, jwtConfiguration.getRefreshTokenExpiration());
    }

    public String generateToken(User user, int tokenExpiration) {
        return Jwts.builder()
            .subject(user.getId().toString())
            .claim("email", user.getEmail())
            .signWith(getSecretKey())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 1000L * tokenExpiration))
            .compact();
    }

    public Key getSecretKey() {
        return Keys.hmacShaKeyFor(jwtConfiguration.getSecret().getBytes());
    }
}
