package com.codenest.backend.dto;

public record CheatSheetDto(
        String id,
        String title,
        String language,
        String description,
        String snippet
) {
}
