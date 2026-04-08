package com.sb.task.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    //Clave secreta
    private final String SECRET_KEY = "my-super-secret-key-my-super-secret-key";
    //Duracion de 1 dia en segundos
    private final long EXPIRATION_TIME = 86400000;
    //Generar clave segura
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    //1. Generar el token
    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username) // quién es el usuario
                .setIssuedAt(new Date()) // cuando se creo
                .setExpiration(new Date(System.currentTimeMillis()+ EXPIRATION_TIME)) // expiración
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // firma
                .compact();
    }

    //2. Extraer username
    public String getUsernameFromToken(String token) {

        return getClaims(token).getSubject();
    }

    //3. Obtener claims (datos internos del token)
    private Claims getClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    //4. Validar token
    public boolean validateToken(String token) {

        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);

            return true;

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
