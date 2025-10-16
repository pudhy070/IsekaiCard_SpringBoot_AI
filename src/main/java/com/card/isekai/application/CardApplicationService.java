package com.card.isekai.application;

import com.card.isekai.application.dto.CardApplicationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CardApplicationService {

    private final CardApplicationRepository cardApplicationRepository;

    @Transactional
    public CardApplicationDto.Response createApplication(CardApplicationDto.CreateRequest requestDto) {
        CardApplication savedApplication = cardApplicationRepository.save(requestDto.toEntity());
        return new CardApplicationDto.Response(savedApplication);
    }

    public List<CardApplicationDto.Response> findAllApplications() {
        // 신청일 기준 내림차순 정렬
        Sort sort = Sort.by(Sort.Direction.DESC, "applicationDate");
        return cardApplicationRepository.findAll(sort).stream()
                .map(CardApplicationDto.Response::new)
                .collect(Collectors.toList());
    }

    public List<CardApplicationDto.Response> findApplicationsByEmail(String email) {
        return cardApplicationRepository.findByEmailOrderByApplicationDateDesc(email).stream()
                .map(CardApplicationDto.Response::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteApplication(Long id) {
        if (!cardApplicationRepository.existsById(id)) {
            throw new IllegalArgumentException("Invalid application Id: " + id);
        }
        cardApplicationRepository.deleteById(id);
    }
}