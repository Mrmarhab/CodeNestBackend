package com.codenest.backend.dto;

public record LanguageDto(
        String id,
        String symbol,
        String name,
        Integer lessonCount,
        String category,
        String searchTerm,
        String badgeClasses,
        String tutorialId
) {
}
