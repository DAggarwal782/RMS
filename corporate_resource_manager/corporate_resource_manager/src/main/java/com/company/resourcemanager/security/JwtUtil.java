package com.company.resourcemanager.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Component
public class JwtUtil {
    
    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);
    
    private final SecretKey secretKey;
    private final long jwtExpirationTime = 86400000; // 24 hours in milliseconds
    
    // Store invalidated tokens (in production, use Redis or database)
    private final Set<String> invalidatedTokens = new HashSet<>();
    
    public JwtUtil() {
        this.secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS512);
    }
    
    public String generateToken(String email) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationTime);
        
        return Jwts.builder()
            .setSubject(email)
            .setIssuedAt(now)
            .setExpiration(expiryDate)
            .signWith(secretKey)
            .compact();
    }
    
    public boolean validateToken(String token) {
        try {
            if (token != null && token.startsWith("Bearer ")) {
                String jwtToken = token.substring(7);
                return validateJwtToken(jwtToken);
            }
            return validateJwtToken(token);
        } catch (Exception e) {
            logger.error("Error validating token: {}", e.getMessage());
            return false;
        }
    }
    
    public boolean validateJwtToken(String jwtToken) {
        try {
            // Check if token is invalidated
            if (invalidatedTokens.contains(jwtToken)) {
                return false;
            }
            
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(jwtToken)
                .getBody();
            
            // Check if token is expired
            return claims.getExpiration().after(new Date());
        } catch (Exception e) {
            logger.error("Error validating JWT token: {}", e.getMessage());
            return false;
        }
    }
    
    public String extractEmailFromToken(String token) {
        try {
            if (token != null && token.startsWith("Bearer ")) {
                String jwtToken = token.substring(7);
                return extractEmailFromJwtToken(jwtToken);
            }
            return extractEmailFromJwtToken(token);
        } catch (Exception e) {
            logger.error("Error extracting email from token: {}", e.getMessage());
            return null;
        }
    }
    
    public String extractEmailFromJwtToken(String jwtToken) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(jwtToken)
                .getBody();
            
            return claims.getSubject();
        } catch (Exception e) {
            logger.error("Error extracting email from JWT token: {}", e.getMessage());
            return null;
        }
    }
    
    public void invalidateToken(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            String jwtToken = token.substring(7);
            invalidatedTokens.add(jwtToken);
            logger.info("Token invalidated successfully");
        }
    }
    
    public long getExpirationTime() {
        return jwtExpirationTime;
    }
}