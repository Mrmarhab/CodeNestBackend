package com.codenest.backend.dto;

public record PracticeChallengeDto(
        String id,
        String title,
        String difficulty,
        String category,
        String language,
        String duration,
        String prompt,
        String starterCode,
        String hint,
        String expectedOutputContains,
        String solution
) {
}
