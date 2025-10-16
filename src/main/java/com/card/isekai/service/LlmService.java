package com.card.isekai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class LlmService {

    private final WebClient webClient;

    public Mono<String> getCardRecommendation(String userQuery) {
        // Flask 서버로 보낼 요청 본문(Body) 생성
        Map<String, String> requestBody = Map.of("query", userQuery);

        return webClient.post()
                .uri("/api/recommend-card") // Flask 서버의 엔드포인트
                .bodyValue(requestBody)
                .retrieve() // 응답을 받아옴
                .bodyToMono(Map.class) // 응답 본문을 Map 형태로 변환
                .map(responseMap -> (String) responseMap.get("recommendation")); // "recommendation" 키의 값을 추출
    }
}