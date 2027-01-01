package com.codenest.backend.repository;

import com.codenest.backend.entity.UserLearningProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserProgressRepository extends JpaRepository<UserLearningProgress, Long> {
    List<UserLearningProgress> findByUserId(Long userId);
    Optional<UserLearningProgress> findByUserIdAndPathId(Long userId, String pathId);
}
