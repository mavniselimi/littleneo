package com.hupt.littleneo.analysis;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AnalysisRepository extends JpaRepository<Analysis, Long> {
    Optional<Analysis> findTopByProfileResultIdOrderByIdDesc(Long profileResultId);

}