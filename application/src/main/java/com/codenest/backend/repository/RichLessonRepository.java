package com.codenest.backend.repository;

import com.codenest.backend.entity.RichLesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RichLessonRepository extends JpaRepository<RichLesson, String> {
    List<RichLesson> findByPathIdOrderByPhaseNumberAscLessonNumberAsc(String pathId);
}
