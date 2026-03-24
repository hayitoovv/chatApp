package com.chatapp.backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {

    @Value("${spring.jwt.secret}")
    private String secret;

    @Value("${spring.jwt.expiration}")
    private Long expiration;

    @Value("${spring.jwt.refresh-expiration}")
    private Long refreshExpiration;

    private Key getSecretKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    //Token yaratish

    public String generateToken(UUID userId,String email) {
        return Jwts.builder()
                .subject(userId.toString())
                .claim("email",email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(getSecretKey())
                .compact();
    }

    //Refresh token yaratish

    public String generateRefreshToken(UUID userId) {
        return Jwts.builder()
                .subject(userId.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+refreshExpiration))
                .signWith(getSecretKey())
                .compact();
    }


    //Tokendan userid olish

    public UUID extractUserId(String token) {
        return UUID.fromString(getClaims(token).getSubject());
    }

    //Tokendan email olish

    public String extractEmail(String token) {
        return getClaims(token).get("email", String.class);
    }

    //Token valid ekanligini tekshirish

    public boolean isValidToken(String token) {

       try{
           getClaims(token);
           return true;
       }catch (JwtException |IllegalArgumentException e){
           return false;
       }
    }


    //Tokendan claims olish

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith((javax.crypto.SecretKey) getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
