package com.codenest.backend.service;

import com.codenest.backend.common.ResourceNotFoundException;
import com.codenest.backend.dto.TutorialDto;
import com.codenest.backend.dto.YouTubeCourseDto;
import com.codenest.backend.entity.Tutorial;
import com.codenest.backend.repository.TutorialRepository;
import com.codenest.backend.repository.YouTubeCourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TutorialService {

    private final YouTubeCourseRepository youTubeCourseRepository;
    private final TutorialRepository tutorialRepository;

    public List<YouTubeCourseDto> findAllYouTubeCourses() {
        return youTubeCourseRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(c -> new YouTubeCourseDto(
                        c.getId(),
                        c.getTitle(),
                        c.getTag(),
                        c.getAccentClass(),
                        c.getBadgeClasses(),
                        c.getDescription(),
                        c.getInstructor(),
                        c.getDuration(),
                        c.getYoutubeUrl(),
                        c.getTutorialId()
                ))
                .toList();
    }

    public List<TutorialDto> findAllTutorials() {
        return tutorialRepository.findAllByOrderByCreatedOrderAsc()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public TutorialDto findTutorialById(String id) {
        Tutorial t = tutorialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tutorial not found: " + id));
        return toDto(t);
    }

    private TutorialDto toDto(Tutorial t) {
        return new TutorialDto(
                t.getId(),
                t.getSlug(),
                t.getTitle(),
                t.getShortTag(),
                t.getShortTagColor(),
                t.getDifficulty(),
                t.getCategory(),
                t.getDescription(),
                t.getFullDescription(),
                t.getLessonCount(),
                t.getDuration(),
                t.getDurationMinutes(),
                t.getPopularity(),
                t.getCreatedOrder(),
                t.getFeatured(),
                t.getArtworkKey(),
                t.getDefaultLessonId(),
                t.getChapters(),
                t.getLessons()
        );
    }
}
