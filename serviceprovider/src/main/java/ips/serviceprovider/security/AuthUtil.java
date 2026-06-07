package ips.serviceprovider.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthUtil {

    @Value("${jwt.secret}")           // ← "secretKey" → "secret" rename kiya
    private String jwtSecret;

    private static final long EXPIRATION = 86400000L; // 24 hrs (10 min bahut kam hai prod ke liye)

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String email, String role) {  // ← User object nahi, email+role lo
        return Jwts.builder()
                .subject(email)                    // ← setSubject() → subject()
                .claim("role", role)               // ← role claim add kiya
                .issuedAt(new Date())              // ← setIssuedAt() → issuedAt()
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSecretKey())
                .compact();
    }

    public String extractEmail(String token) {     // ← extractUsername → extractEmail
        return extractAllClaims(token).getSubject();
    }

    public String extractRole(String token) {      // ← naya method
        return extractAllClaims(token).get("role", String.class);
    }

    public boolean isTokenValid(String token) {
        try {
            return !extractAllClaims(token).getExpiration().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()                       // ← parserBuilder() → parser()
                .verifyWith(getSecretKey())        // ← setSigningKey() → verifyWith()
                .build()
                .parseSignedClaims(token)          // ← parseClaimsJws() → parseSignedClaims()
                .getPayload();                     // ← getBody() → getPayload()
    }
}
