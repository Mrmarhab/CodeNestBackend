package com.codenest.backend.dto;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

public record LearningTrackDto(
        String id,
        String slug,
        String title,
        String shortTitle,
        String description,
        String accent,
        String difficultyRange,
        String estimatedDuration,
        String introduction,
        JsonNode objectives,
        JsonNode prerequisites,
        List<PhaseDto> phases,
        JsonNode finalProject
) {
    public record PhaseDto(
            String id,
            String pathId,
            Integer number,
            String slug,
            String title,
            String description,
            String difficulty,
            String estimatedDuration,
            List<PhaseLessonDto> lessons,
            JsonNode miniProject,
            String assessmentTopic,
            JsonNode revisionNotes
    ) {
    }

    public record PhaseLessonDto(
            String id,
            String phaseId,
            Integer phaseNumber,
            Integer lessonNumber,
            String slug,
            String title,
            String duration,
            String difficulty,
            Boolean hasFullContent
    ) {
    }
}
