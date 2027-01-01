package com.codenest.backend.dto;

import com.fasterxml.jackson.databind.JsonNode;

public record TutorialDto(
        String id,
        String slug,
        String title,
        String shortTag,
        String shortTagColor,
        String difficulty,
        String category,
        String description,
        String fullDescription,
        Integer lessonCount,
        String duration,
        Integer durationMinutes,
        Integer popularity,
        Integer createdOrder,
        Boolean featured,
        String artworkKey,
        String defaultLessonId,
        JsonNode chapters,
        JsonNode lessons
) {
}
