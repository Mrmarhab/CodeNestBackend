package com.codenest.backend.dto;

import com.fasterxml.jackson.databind.JsonNode;

public record ArticleSeriesDto(
        String id,
        String title,
        String subtitle,
        String tag,
        String badgeClasses,
        JsonNode chapters
) {
}
