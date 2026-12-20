package com.petsalud.backendpetsalud.security;

import java.sql.Date;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final String issuer;
    private final long expirationMinutes;

    public JwtService(
        @Value("${demo.jwt.secret}") String base64Secret,
        @Value("${demo.jwt.issuer}") String issuer,
        @Value("${demo.jwt.expiration-minutes}") long expirationMinutes
    ){
        byte[] decoded = Base64.getDecoder().decode(base64Secret);
        if(decoded.length < 32) throw new IllegalArgumentException("JWT_SECRET_BASE64 requiere al menos 32 bytes.");
        this.secretKey = Keys.hmacShaKeyFor(decoded);
        this.issuer = issuer;
        this.expirationMinutes = expirationMinutes;
    }

    public String generateToken(UserDetails user){
        Instant now = Instant.now();
        List<String> roles = user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
        return Jwts.builder().issuer(issuer).subject(user.getUsername())
            .claim("roles", roles)
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plus(expirationMinutes, ChronoUnit.MINUTES)))
            .signWith(secretKey, Jwts.SIG.HS256).compact();
    }

    public Claims validateToken(String token){
        Claims claims = Jwts.parser().verifyWith(secretKey).requireIssuer(issuer)
                        .build().parseSignedClaims(token).getPayload();

        if(claims.getSubject() == null ||claims.getSubject().isBlank()) {
            throw new IllegalArgumentException("Token viene sin subject.");
        }

        return claims;
    }
}
