package com.shopperreview.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${app.jwtSecret}") private String jwtSecret;
    @Value("${app.jwtExpirationMs}") private long jwtExpirationMs;
    private Key key(){ return Keys.hmacShaKeyFor(jwtSecret.getBytes()); }

    public String generateToken(String username){
        Date now = new Date(); Date exp = new Date(now.getTime() + jwtExpirationMs);
        return Jwts.builder().setSubject(username).setIssuedAt(now).setExpiration(exp).signWith(key(), SignatureAlgorithm.HS256).compact();
    }

    public String getUsernameFromToken(String token){
        Claims claims = Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }

    public boolean validate(String token){
        try { Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token); return true; } catch(Exception e){ return false; }
    }
}
