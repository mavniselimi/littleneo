package com.hupt.littleneo.repository;

import com.hupt.littleneo.model.ProfileResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProfileResultRepository extends JpaRepository<ProfileResult, Long> {
    Optional<ProfileResult> findFirstByUserIdAndFinishedFalseOrderByStartedAtDesc(Long userId);
    List<ProfileResult> findAllByUserIdAndFinishedTrueOrderByFinishedAtDesc(Long userId);

}