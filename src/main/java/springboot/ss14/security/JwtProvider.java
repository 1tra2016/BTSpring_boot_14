package springboot.ss14.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtProvider {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private int jwtExpiration;

    Key key = Keys.secretKeyFor(SignatureAlgorithm.HS512);

    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    // Tạo token
//    public String generateToken(String username, String role) {
//        return Jwts.builder()
//                .setSubject(username) // sub
//                .claim("role", role)  // custom claim
//                .setIssuedAt(new Date()) // iat
//                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration)) // exp
//                .signWith(SignatureAlgorithm.HS512, jwtSecret)
//                .compact();
//    }

    // Lấy username từ token
    public String getUsernameFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Validate token
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

//    @PostConstruct
//    public void init() {
//        key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
//    }


}