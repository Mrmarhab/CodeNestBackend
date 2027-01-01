package com.codenest.backend.controller;

import com.codenest.backend.dto.LearningPathSummaryDto;
import com.codenest.backend.dto.LearningTrackDto;
import com.codenest.backend.service.LearningPathService;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class LearningPathController {

    private final LearningPathService learningPathService;

    @GetMapping("/learningPathsSummary")
    public List<LearningPathSummaryDto> getLearningPathsSummary() {
        return learningPathService.findAllSummaries();
    }

    @GetMapping("/learningTracks")
    public List<LearningTrackDto> getLearningTracks() {
        return learningPathService.findAllTracks();
    }

    @GetMapping("/learningTracks/{pathId}")
    public LearningTrackDto getLearningTrackById(@PathVariable String pathId) {
        return learningPathService.findTrackById(pathId);
    }

    @GetMapping("/richLessons")
    public Map<String, JsonNode> getRichLessonsMap() {
        return learningPathService.findAllRichLessonsAsMap();
    }

    @GetMapping("/richLessons/{pathId}/{phaseNumber}/{slug}")
    public JsonNode getRichLesson(
            @PathVariable String pathId,
            @PathVariable String phaseNumber,
            @PathVariable String slug
    ) {
        return learningPathService.findRichLesson(pathId, phaseNumber, slug);
    }
}
