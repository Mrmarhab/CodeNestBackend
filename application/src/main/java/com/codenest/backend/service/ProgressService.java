package com.codenest.backend.service;

import com.codenest.backend.dto.ProgressDto;
import com.codenest.backend.entity.UserLearningProgress;
import com.codenest.backend.repository.UserProgressRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final UserProgressRepository progressRepository;
    private final ObjectMapper objectMapper;

    @Transactional(readOnly = true)
    public List<ProgressDto> findByUserId(Long userId) {
        return progressRepository.findByUserId(userId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProgressDto findByUserAndPath(Long userId, String pathId) {
        return progressRepository.findByUserIdAndPathId(userId, pathId)
                .map(this::toDto)
                .orElseGet(() -> new ProgressDto(
                        userId,
                        pathId,
                        objectMapper.createArrayNode(),
                        objectMapper.createArrayNode(),
                        objectMapper.createArrayNode(),
                        objectMapper.createArrayNode(),
                        objectMapper.createArrayNode(),
                        objectMapper.createObjectNode(),
                        null
                ));
    }

    @Transactional
    public ProgressDto saveProgress(ProgressDto dto) {
        UserLearningProgress entity = progressRepository
                .findByUserIdAndPathId(dto.userId(), dto.pathId())
                .orElseGet(() -> UserLearningProgress.builder()
                        .userId(dto.userId())
                        .pathId(dto.pathId())
                        .build());

        entity.setStartedLessons(dto.startedLessons() != null ? dto.startedLessons() : objectMapper.createArrayNode());
        entity.setCompletedLessons(dto.completedLessons() != null ? dto.completedLessons() : objectMapper.createArrayNode());
        entity.setCompletedProjects(dto.completedProjects() != null ? dto.completedProjects() : objectMapper.createArrayNode());
        entity.setCompletedAssessments(dto.completedAssessments() != null ? dto.completedAssessments() : objectMapper.createArrayNode());
        entity.setBookmarkedLessons(dto.bookmarkedLessons() != null ? dto.bookmarkedLessons() : objectMapper.createArrayNode());
        entity.setQuizScores(dto.quizScores() != null ? dto.quizScores() : objectMapper.createObjectNode());
        entity.setLastLesson(dto.lastLesson());
        entity.setUpdatedAt(OffsetDateTime.now());

        return toDto(progressRepository.save(entity));
    }

    private ProgressDto toDto(UserLearningProgress p) {
        return new ProgressDto(
                p.getUserId(),
                p.getPathId(),
                p.getStartedLessons(),
                p.getCompletedLessons(),
                p.getCompletedProjects(),
                p.getCompletedAssessments(),
                p.getBookmarkedLessons(),
                p.getQuizScores(),
                p.getLastLesson()
        );
    }
}
