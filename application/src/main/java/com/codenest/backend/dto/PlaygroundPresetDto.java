package com.codenest.backend.dto;

public record PlaygroundPresetDto(
        String id,
        String label,
        String filename,
        String language,
        String code
) {
}
