package com.asrin.todolist.core.utilities.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    // Bu bizim gizli imzamız. Sektörde bu bilgi application.properties içinde tutulur.
    // Minimum 256-bit (32 karakter) uzunluğunda karmaşık bir anahtar olmalı.
    private static final String SECRET_KEY = "AsrinTodoUygulamasiIcinCokGizliVeKarmaSikBirAnahtarKelimesi12345";

    public String generateToken(String email, int userId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", userId); // Token'ın içine kullanıcının ID'sini saklıyoruz!

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email) // Token'ın sahibi
                .setIssuedAt(new Date(System.currentTimeMillis())) // Üretiliş tarihi
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24 saat geçerli
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Token'ın içinden kullanıcı ID'sini çıkaran metot
    public int getUserIdFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return (int) claims.get("id");
    }
}