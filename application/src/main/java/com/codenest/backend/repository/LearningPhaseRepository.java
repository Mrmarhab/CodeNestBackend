package com.codenest.backend.repository;

import com.codenest.backend.entity.LearningPhase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LearningPhaseRepository extends JpaRepository<LearningPhase, String> {
    List<LearningPhase> findByPathIdOrderByPhaseNumberAsc(String pathId);
}
