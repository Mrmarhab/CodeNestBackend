package com.codenest.backend.controller;

import com.codenest.backend.dto.ProgressDto;
import com.codenest.backend.service.ProgressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @GetMapping("/{userId}")
    public List<ProgressDto> getUserProgress(@PathVariable Long userId) {
        return progressService.findByUserId(userId);
    }

    @GetMapping("/{userId}/{pathId}")
    public ProgressDto getUserPathProgress(
            @PathVariable Long userId,
            @PathVariable String pathId
    ) {
        return progressService.findByUserAndPath(userId, pathId);
    }

    @PutMapping
    public ProgressDto saveProgress(@Valid @RequestBody ProgressDto dto) {
        return progressService.saveProgress(dto);
    }
}
