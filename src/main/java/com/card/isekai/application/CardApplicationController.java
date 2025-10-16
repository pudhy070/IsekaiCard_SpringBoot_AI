package com.card.isekai.application;

import com.card.isekai.application.dto.CardApplicationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CardApplicationController {

    private final CardApplicationService cardApplicationService;

    // POST /api/apply : 카드 신청 접수
    @PostMapping("/apply")
    public ResponseEntity<?> applyForCard(@RequestBody CardApplicationDto.CreateRequest requestDto) {
        cardApplicationService.createApplication(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "카드 신청이 성공적으로 접수되었습니다."));
    }

    // GET /api/applications : 전체 신청 목록 조회 (관리자용)
    @GetMapping("/applications")
    public ResponseEntity<List<CardApplicationDto.Response>> getAllApplications() {
        return ResponseEntity.ok(cardApplicationService.findAllApplications());
    }

    // GET /api/applications/status : 이메일로 신청 현황 조회
    @GetMapping("/applications/status")
    public ResponseEntity<List<CardApplicationDto.Response>> getApplicationStatus(@RequestParam String email) {
        return ResponseEntity.ok(cardApplicationService.findApplicationsByEmail(email));
    }

    // DELETE /api/applications/{id} : 신청 내역 삭제 (관리자용)
    @DeleteMapping("/applications/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        cardApplicationService.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }
}