package com.hamdeen.expensetrackerapi.services;

import com.hamdeen.expensetrackerapi.configs.JwtConfiguration;
import com.hamdeen.expensetrackerapi.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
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

    public boolean isValidToken(String token) {
        var claims = getClaims(token);

        return claims.getExpiration().after(new Date());
    }

    // TODO - add refresh token endpoint

    public String getUserIdFromToken(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
            .verifyWith((SecretKey) getSecretKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    public Key getSecretKey() {
        return Keys.hmacShaKeyFor(jwtConfiguration.getSecret().getBytes());
    }
}
