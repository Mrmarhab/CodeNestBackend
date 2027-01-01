package com.codenest.backend.dto;

public record YouTubeCourseDto(
        String id,
        String title,
        String tag,
        String accentClass,
        String badgeClasses,
        String description,
        String instructor,
        String duration,
        String youtubeUrl,
        String tutorialId
) {
}
