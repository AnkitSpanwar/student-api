package com.ankit.student_api.service;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import io.jsonwebtoken.Jwts;

import java.util.Date;

import io.jsonwebtoken.Claims;

import org.springframework.beans.factory.annotation.*;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getSecretKey(){
        byte[] keyBytes=Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateJwtToken(String username)
    {
        Date now = new Date();
        return Jwts.builder()
        .subject(username)
        .issuedAt(now)
        .expiration(new Date(now.getTime()+expiration))
        .signWith(getSecretKey(),Jwts.SIG.HS256)
        .compact();
    }

    private Claims extractAllClaims(String token)
    {
        return Jwts.parser()
        .verifyWith(getSecretKey())
        .build()
        .parseSignedClaims(token)
        .getPayload();
    }

    public String extractUsername(String token)
    {
        return extractAllClaims(token).getSubject();
    }

    public boolean isValidToken(String token,UserDetails userDetails)
    {
        String username = extractUsername(token);
        return username!=null &&
                username.equals(userDetails.getUsername());
    }
}
