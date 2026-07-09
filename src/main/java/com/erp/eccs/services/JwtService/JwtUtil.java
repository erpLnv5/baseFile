package com.erp.eccs.services.JwtService;

import com.erp.eccs.config.JwtProperties;
import com.erp.eccs.entities.Roles;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Instant;
import java.util.Arrays;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class JwtUtil {
    private final String secretKey;
    private final long expiration;

    // Autowiring JwtProperties to access the secretKey and expiration properties
    @Autowired
    public JwtUtil(JwtProperties jwtProperties) {
        this.secretKey = jwtProperties.getSecret();
        this.expiration = jwtProperties.getExpiration();
    }
    public String generateToken(String username, Set<Roles> roles) {
        Instant now = Instant.now(); // Current time in UTC

        Key key = Keys.hmacShaKeyFor(secretKey.getBytes()); // Secure key generation

        // Extract role names from the Role objects
        String rolesString = roles.stream()
                .map(Roles::getRoleName) // Extract the role name
                .collect(Collectors.joining(",")); // Join into a comma-separated string

        return Jwts.builder()
                .setSubject(username) // Set subject using the fluent-style method
                .claim("roles", rolesString) // Set role as a claim
                .setIssuedAt(new Date()) // Set issued time
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // Set expiration
                .signWith(key, SignatureAlgorithm.HS256) // Use HMAC SHA-256 for signing
                .compact();
    }
    public Claims extractAllClaims(String token) {
        Key key = Keys.hmacShaKeyFor(secretKey.getBytes()); // Generate the key
        JwtParser parser = Jwts.parser()
                .setSigningKey(key)
                .build(); // Build the parser with the signing key
        return parser.parseClaimsJws(token).getBody(); // Extract the claims
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject(); // Extract subject from claims
    }

    public Set<String> extractRoles(String token) {
        // Get the roles as a comma-separated string from the token
        String rolesString = extractAllClaims(token).get("roles", String.class);

        // Convert the string back to a Set<String>
        return Arrays.stream(rolesString.split(","))
                .collect(Collectors.toSet());
    }

    public boolean validateToken(String token, String username) {
        return username.equals(extractUsername(token)) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        Date expiration = extractAllClaims(token).getExpiration();
        return expiration.before(new Date());
    }
    public Date getTokenExpiry(String token) {
        return extractAllClaims(token).getExpiration();
    }

}
