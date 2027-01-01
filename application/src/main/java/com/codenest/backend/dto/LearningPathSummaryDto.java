package com.codenest.backend.dto;

import java.util.List;

public record LearningPathSummaryDto(
        String id,
        String title,
        String description,
        String iconKey,
        String badgeClasses,
        Integer milestoneCount,
        String estimatedHours,
        List<Object> milestones
) {
}
