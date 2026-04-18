package com.predin.config;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.*;
import java.util.function.Function;

@Component
public class JwtUtil {
    @Value("${app.jwt.secret}") private String secret;
    @Value("${app.jwt.expiration}") private long expiration;

    private Key key() { return Keys.hmacShaKeyFor(secret.getBytes()); }

    public String generateToken(UserDetails ud, String role, Long userId) {
        Map<String,Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("userId", userId);
        return Jwts.builder().setClaims(claims).setSubject(ud.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + expiration))
            .signWith(key(), SignatureAlgorithm.HS256).compact();
    }

    public String extractEmail(String token) { return extract(token, Claims::getSubject); }
    public String extractRole(String token)  { return extract(token, c -> c.get("role", String.class)); }
    public Long   extractUserId(String token){ return extract(token, c -> c.get("userId", Long.class)); }

    public boolean validateToken(String token, UserDetails ud) {
        return extractEmail(token).equals(ud.getUsername()) && !isExpired(token);
    }
    private boolean isExpired(String t) { return extract(t, Claims::getExpiration).before(new Date()); }
    private <T> T extract(String t, Function<Claims,T> fn) {
        return fn.apply(Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(t).getBody());
    }
}
