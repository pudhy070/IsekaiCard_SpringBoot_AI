package com.card.isekai.application;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CardApplicationRepository extends JpaRepository<CardApplication, Long> {
    List<CardApplication> findByEmailOrderByApplicationDateDesc(String email);
}