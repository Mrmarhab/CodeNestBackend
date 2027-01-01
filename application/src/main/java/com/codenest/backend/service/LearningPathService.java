package com.codenest.backend.service;

import com.codenest.backend.common.ResourceNotFoundException;
import com.codenest.backend.dto.LearningPathSummaryDto;
import com.codenest.backend.dto.LearningTrackDto;
import com.codenest.backend.entity.LearningPath;
import com.codenest.backend.entity.LearningPhase;
import com.codenest.backend.entity.PhaseLesson;
import com.codenest.backend.entity.RichLesson;
import com.codenest.backend.repository.LearningPathRepository;
import com.codenest.backend.repository.LearningPhaseRepository;
import com.codenest.backend.repository.PhaseLessonRepository;
import com.codenest.backend.repository.RichLessonRepository;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LearningPathService {

    private final LearningPathRepository pathRepository;
    private final LearningPhaseRepository phaseRepository;
    private final PhaseLessonRepository phaseLessonRepository;
    private final RichLessonRepository richLessonRepository;

    public List<LearningPathSummaryDto> findAllSummaries() {
        return pathRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(p -> new LearningPathSummaryDto(
                        p.getId(),
                        p.getTitle(),
                        p.getDescription(),
                        p.getIconKey(),
                        p.getBadgeClasses(),
                        p.getMilestoneCount(),
                        p.getEstimatedDuration(),
                        Collections.emptyList()
                ))
                .toList();
    }

    public List<LearningTrackDto> findAllTracks() {
        return pathRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(this::buildTrackDto)
                .toList();
    }

    public LearningTrackDto findTrackById(String pathId) {
        LearningPath path = pathRepository.findById(pathId)
                .orElseThrow(() -> new ResourceNotFoundException("Learning path not found: " + pathId));
        return buildTrackDto(path);
    }

    public Map<String, JsonNode> findAllRichLessonsAsMap() {
        Map<String, JsonNode> map = new LinkedHashMap<>();
        for (RichLesson lesson : richLessonRepository.findAll()) {
            map.put(lesson.getLessonKey(), lesson.getContent());
        }
        return map;
    }

    public JsonNode findRichLesson(String pathId, String phaseNumber, String slug) {
        String key = pathId + "/" + phaseNumber + "/" + slug;
        RichLesson lesson = richLessonRepository.findById(key)
                .orElseThrow(() -> new ResourceNotFoundException("Rich lesson not found: " + key));
        return lesson.getContent();
    }

    private LearningTrackDto buildTrackDto(LearningPath path) {
        List<LearningPhase> phases = phaseRepository.findByPathIdOrderByPhaseNumberAsc(path.getId());
        Map<String, List<PhaseLesson>> lessonsByPhase = phaseLessonRepository
                .findByPathIdOrderByPhaseNumberAscLessonNumberAsc(path.getId())
                .stream()
                .collect(Collectors.groupingBy(PhaseLesson::getPhaseId));

        List<LearningTrackDto.PhaseDto> phaseDtos = phases.stream()
                .map(phase -> {
                    List<LearningTrackDto.PhaseLessonDto> lessonDtos = lessonsByPhase
                            .getOrDefault(phase.getId(), Collections.emptyList())
                            .stream()
                            .map(l -> new LearningTrackDto.PhaseLessonDto(
                                    l.getId(),
                                    l.getPhaseId(),
                                    l.getPhaseNumber(),
                                    l.getLessonNumber(),
                                    l.getSlug(),
                                    l.getTitle(),
                                    l.getDuration(),
                                    l.getDifficulty(),
                                    l.getHasFullContent()
                            ))
                            .toList();

                    return new LearningTrackDto.PhaseDto(
                            phase.getId(),
                            phase.getPathId(),
                            phase.getPhaseNumber(),
                            phase.getSlug(),
                            phase.getTitle(),
                            phase.getDescription(),
                            phase.getDifficulty(),
                            phase.getEstimatedDuration(),
                            lessonDtos,
                            phase.getMiniProject(),
                            phase.getAssessmentTopic(),
                            phase.getRevisionNotes()
                    );
                })
                .toList();

        return new LearningTrackDto(
                path.getId(),
                path.getSlug(),
                path.getTitle(),
                path.getShortTitle(),
                path.getDescription(),
                path.getAccent(),
                path.getDifficultyRange(),
                path.getEstimatedDuration(),
                path.getIntroduction(),
                path.getObjectives(),
                path.getPrerequisites(),
                phaseDtos,
                path.getFinalProject()
        );
    }
}
