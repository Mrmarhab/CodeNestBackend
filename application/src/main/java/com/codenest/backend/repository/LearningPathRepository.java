package com.codenest.backend.repository;

import com.codenest.backend.entity.LearningPath;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LearningPathRepository extends JpaRepository<LearningPath, String> {
    List<LearningPath> findAllByOrderBySortOrderAsc();
}
