package org.example.marketmate.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.example.marketmate.entity.Users;
import org.example.marketmate.repository.UserRepository;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class LoginNaverService {

    private final String CLIENT_ID = "rTijHl7VTBJnBHtOIpPr";
    private final String CLIENT_SECRET = "7JO5Ak1ygx";
    private final String REDIRECT_URI = "http://localhost:8080/auth/naver/callback";

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    private final UserRepository userRepository;

    public LoginNaverService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    // 1. 네이버에서 access token 받기
    public String getAccessToken(String code, String state) throws IOException {
        String tokenUrl = "https://nid.naver.com/oauth2.0/token" +
                "?grant_type=authorization_code" +
                "&client_id=" + CLIENT_ID +
                "&client_secret=" + CLIENT_SECRET +
                "&redirect_uri=" + URLEncoder.encode(REDIRECT_URI, StandardCharsets.UTF_8) +
                "&code=" + code +
                "&state=" + state;
        System.out.println("Code:"+code);
        ResponseEntity<String> tokenResponse;
        try {
            tokenResponse = restTemplate.getForEntity(tokenUrl, String.class);
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("네이버 토큰 요청 실패: " + e.getResponseBodyAsString(), e);
        }

        JsonNode tokenNode = mapper.readTree(tokenResponse.getBody());
        JsonNode accessNode = tokenNode.get("access_token");
        System.out.println("성공!!!");

        if (accessNode == null) {
            throw new RuntimeException("네이버 토큰 요청 실패: " + tokenResponse.getBody());
        }

        return accessNode.asText();
    }

    // 2. access token으로 사용자 정보 가져오기
    public JsonNode getUserInfo(String accessToken) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", "Bearer " + accessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> userInfoResponse = restTemplate.exchange(
                "https://openapi.naver.com/v1/nid/me",
                HttpMethod.GET,
                entity,
                String.class
        );

        return mapper.readTree(userInfoResponse.getBody());
    }

    public Users signupOrLogin(JsonNode userInfo) {
        JsonNode response = userInfo.get("response");

        String userId = response.get("id").asText();
        String email = response.has("email") ? response.get("email").asText() : null;
        String username = response.has("name") ? response.get("name").asText() : null;
        String mobile = response.has("mobile") ? response.get("mobile").asText() : null;
        String gender = response.has("gender") ? response.get("gender").asText() : null;
        String age = response.has("age") ? response.get("age").asText() : null;
        System.out.println("id:"+userId);
        System.out.println("name:"+username);

        return userRepository.findByUserId(userId)
                .orElseGet(() -> {
                    // 2. 없으면 새로 생성 후 저장
                    Users newUser = new Users(userId, email, username, mobile, gender, age);
                    return userRepository.save(newUser);
                });
    }
}
