package org.example.marketmate.controller;


// Java 기본
import java.util.Arrays;
import java.util.Map;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

// Spring
import jakarta.servlet.http.HttpServletResponse;
import org.example.marketmate.entity.Stores;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 프로젝트 내부
import org.example.marketmate.entity.Users;
import org.example.marketmate.repository.UserRepository;
import org.example.marketmate.repository.StoreRepository;
import org.example.marketmate.security.JwtUtil;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;

    public UserController(JwtUtil jwtUtil, UserRepository userRepository, StoreRepository storeRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.storeRepository = storeRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(HttpServletRequest request) {
        // 1. 쿠키에서 JWT 추출
        String jwt = Arrays.stream(request.getCookies() != null ? request.getCookies() : new Cookie[0])
                .filter(c -> c.getName().equals("Authorization"))
                .findFirst()
                .map(Cookie::getValue)
                .orElse(null);

        if (jwt == null || !jwtUtil.validateToken(jwt)) {
            throw new RuntimeException("Unauthorized"); // 프론트에서 catch로 처리
        }

        // 2. JWT에서 userId 추출
        String userId = jwtUtil.getUserIdFromToken(jwt);
        Users jwt_userid = userRepository.findByUserId(userId) .orElse(null);

        // 4. DB에서 사용자 정보 조회
        Stores jwt_store = storeRepository.findByUserId(userId) .orElse(null);



        // 4. 조건별 메시지 처리
        if (jwt_userid == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }
        if (jwt_store == null) {
            return ResponseEntity.ok(Map.of(
                    "message", "Store not found",
                    "user", jwt_userid
            ));
        }

        return ResponseEntity.ok(Map.of(
                "message", "User and Store found",
                "user", jwt_userid,
                "store", jwt_store
        ));
    }
}
