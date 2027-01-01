package com.codenest.backend.dto;

import com.fasterxml.jackson.databind.JsonNode;

public record ArticleDto(
        String id,
        String tag,
        String badgeClasses,
        String readTime,
        String title,
        String summary,
        String author,
        String date,
        String bannerKey,
        JsonNode sections
) {
}
