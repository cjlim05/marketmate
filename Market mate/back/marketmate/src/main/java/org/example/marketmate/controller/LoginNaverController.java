package org.example.marketmate.controller;

// Spring / Jakarta
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

// Jackson
import com.fasterxml.jackson.databind.JsonNode;

// Spring MVC
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

// 프로젝트 내부
import org.example.marketmate.entity.Users;
import org.example.marketmate.security.JwtUtil;
import org.example.marketmate.service.LoginNaverService;

// Java 기본
import java.io.IOException;

@Controller
@RequestMapping("/auth")
public class LoginNaverController {

    private final LoginNaverService loginNaverService;
    private final JwtUtil jwtUtil;
    public LoginNaverController(LoginNaverService loginNaverService, JwtUtil jwtUtil) {
        this.loginNaverService = loginNaverService;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("naver/callback")
    public void naverCallback(@RequestParam String code,
                              @RequestParam String state,
                              HttpServletResponse response) throws IOException {

        // 1. 토큰 받기
        String accessToken = loginNaverService.getAccessToken(code, state);
        System.out.println("Access Token: " + accessToken);

        // 2. 사용자 정보 가져오기
        JsonNode userInfo = loginNaverService.getUserInfo(accessToken);
        System.out.println("✅ 네이버 사용자 정보: " + userInfo);

        // 3. 저장 또는 로그인
        Users user = loginNaverService.signupOrLogin(userInfo);

        // TODO: DB 저장 또는 JWT 발급
        String jwt = jwtUtil.generateToken(user.getUserId());
        System.out.println("jwt이다:"+jwt);

        // 5. JWT를 HttpOnly 쿠키로 담기
        Cookie jwtCookie = new Cookie("Authorization", jwt); // ← 생성
        jwtCookie.setHttpOnly(true);
        jwtCookie.setSecure(false);  // HTTPS 환경이면 true
        jwtCookie.setPath("/");
        jwtCookie.setMaxAge(60 * 60 * 24); // 1일
        response.addCookie(jwtCookie);

        // 3. 프론트 리디렉션
        response.sendRedirect("http://localhost:5173/store-register");
    }
}
