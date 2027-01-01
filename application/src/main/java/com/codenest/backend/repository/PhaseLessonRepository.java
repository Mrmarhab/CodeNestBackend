package com.codenest.backend.repository;

import com.codenest.backend.entity.PhaseLesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PhaseLessonRepository extends JpaRepository<PhaseLesson, String> {
    List<PhaseLesson> findByPhaseIdOrderByLessonNumberAsc(String phaseId);
    List<PhaseLesson> findByPathIdOrderByPhaseNumberAscLessonNumberAsc(String pathId);
}
