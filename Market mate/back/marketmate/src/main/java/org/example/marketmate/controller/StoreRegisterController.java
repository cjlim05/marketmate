package org.example.marketmate.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.marketmate.dto.StoreRegisterDto;
import org.example.marketmate.service.StoreRegisterService;
import org.example.marketmate.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@RequestMapping("/api/store")
@RequiredArgsConstructor
public class StoreRegisterController {

    private final StoreRegisterService storeRegisterService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<String> registerStore(
            @RequestBody StoreRegisterDto storeRegisterDto,
            HttpServletRequest request
    ) {
        // 1️⃣ 쿠키에서 JWT 가져오기
        String jwt = Arrays.stream(request.getCookies() != null ? request.getCookies() : new Cookie[0])
                .filter(c -> c.getName().equals("Authorization"))
                .findFirst()
                .map(Cookie::getValue)
                .orElse(null);

        if (jwt == null) {
            return ResponseEntity.status(401).body("JWT가 없습니다.");
        }

        // 2️⃣ JWT 유효성 검사
        if (!jwtUtil.validateToken(jwt)) {
            return ResponseEntity.status(401).body("JWT가 유효하지 않습니다.");
        }

        // 3️⃣ JWT에서 userId 추출
        String userId = jwtUtil.getUserIdFromToken(jwt);

        // 4️⃣ 서비스 호출 → DB에 가게 등록
        storeRegisterService.saveUser(storeRegisterDto, userId);

        return ResponseEntity.ok("가게 등록 성공");
    }
}
