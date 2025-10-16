package com.card.isekai.controller;

import com.card.isekai.service.LlmService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/llm") // ◀◀ /api/llm 으로 들어오는 요청을 처리
@RequiredArgsConstructor
public class LlmController {

    private final LlmService llmService;

    @PostMapping("/recommend") // ◀◀ /recommend 로 들어오는 POST 요청을 처리
    public Mono<ResponseEntity<Map<String, String>>> recommendCard(@RequestBody Map<String, String> payload) {
        String query = payload.get("query");
        return llmService.getCardRecommendation(query)
                .map(recommendation -> ResponseEntity.ok(Map.of("recommendation", recommendation)));
    }
}