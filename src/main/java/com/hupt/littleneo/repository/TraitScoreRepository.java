package com.hupt.littleneo.repository;

import com.hupt.littleneo.model.TraitScore;
import com.hupt.littleneo.model.TraitType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TraitScoreRepository extends JpaRepository<TraitScore, Long> {
    Optional<TraitScore> findByProfileResultIdAndTraitTypeAndTraitCode(Long profileResultId, TraitType traitType, String traitCode);
    List<TraitScore> findAllByProfileResultId(Long profileResultId);

}