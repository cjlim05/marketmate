package org.example.marketmate.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.marketmate.entity.Menus;
import org.example.marketmate.entity.Stores;
import org.example.marketmate.entity.Users;
import org.example.marketmate.repository.MenuRepository;
import org.example.marketmate.repository.StoreRepository;
import org.example.marketmate.repository.UserRepository;
import org.example.marketmate.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class MenusController {
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final MenuRepository menuRepository;



    @GetMapping("/menus")
    public ResponseEntity<?> getProfile(HttpServletRequest request) {
        System.out.println("여기 왔음");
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

        // 3. userId로 Store 조회
        Stores store = storeRepository.findByUserId(userId).orElse(null);
        if (store == null) {
            return ResponseEntity.status(404).body("Store not found for userId: " + userId);
        }

        // 4. storeId로 메뉴 조회
        List<Menus> menus = menuRepository.findByStoreId(store.getStoreId());
        if (menus.isEmpty()) {
            return ResponseEntity.status(404).body("No menus found for storeId: " + store.getStoreId());
        }

        // 5. 반환
        return ResponseEntity.ok(menus);
    }
}