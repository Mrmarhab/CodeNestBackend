package com.codenest.backend.dto;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProgressDto(
        @NotNull Long userId,
        @NotBlank String pathId,
        JsonNode startedLessons,
        JsonNode completedLessons,
        JsonNode completedProjects,
        JsonNode completedAssessments,
        JsonNode bookmarkedLessons,
        JsonNode quizScores,
        JsonNode lastLesson
) {
}
