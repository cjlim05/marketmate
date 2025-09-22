package org.example.marketmate.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.annotation.PostConstruct;
import org.example.marketmate.entity.Stores;
import org.example.marketmate.repository.StoreRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${springboot.jwt.secret}")
    private String secret;

    @Value("${springboot.jwt.expiration-ms}")
    private long expirationMs;

    private String encodedSecret;

    @PostConstruct
    public void init() {
        // HS256용 secret를 Base64 인코딩
        encodedSecret = Base64.getEncoder().encodeToString(secret.getBytes());
    }

    // JWT 생성
    public String generateToken(String userId) {
        System.out.println("아싸 성공");
        return Jwts.builder()
                .setSubject(userId) // payload의 sub에 userId 저장
                .setIssuedAt(new Date()) // 발급 시간
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs)) // 만료 시간
                .signWith(SignatureAlgorithm.HS256, encodedSecret) // 서명
                .compact();
    }

    // JWT 검증
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(encodedSecret)
                    .parseClaimsJws(token);
            return true; // 예외 안나면 유효
        } catch (JwtException | IllegalArgumentException e) {
            return false; // 만료, 변조 등 문제 발생 시 false
        }
    }


    // JWT에서 userId 추출
    public String getUserIdFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(encodedSecret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
