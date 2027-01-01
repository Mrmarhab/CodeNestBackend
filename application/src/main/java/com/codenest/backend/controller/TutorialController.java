package com.codenest.backend.controller;

import com.codenest.backend.dto.TutorialDto;
import com.codenest.backend.dto.YouTubeCourseDto;
import com.codenest.backend.service.TutorialService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TutorialController {

    private final TutorialService tutorialService;

    @GetMapping("/youtubeCourses")
    public List<YouTubeCourseDto> getYouTubeCourses() {
        return tutorialService.findAllYouTubeCourses();
    }

    @GetMapping("/tutorials")
    public List<TutorialDto> getTutorials() {
        return tutorialService.findAllTutorials();
    }

    @GetMapping("/tutorials/{id}")
    public TutorialDto getTutorialById(@PathVariable String id) {
        return tutorialService.findTutorialById(id);
    }
}
