package com.codenest.backend.dto;

import com.fasterxml.jackson.databind.JsonNode;

public record SaveProgressRequest(
        JsonNode startedLessons,
        JsonNode completedLessons,
        JsonNode completedProjects,
        JsonNode completedAssessments,
        JsonNode bookmarkedLessons,
        JsonNode quizScores,
        JsonNode lastLesson
) {}