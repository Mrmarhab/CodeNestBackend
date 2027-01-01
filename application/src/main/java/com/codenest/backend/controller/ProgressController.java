package com.codenest.backend.controller;

import com.codenest.backend.dto.ProgressDto;
import com.codenest.backend.dto.SaveProgressRequest;
import com.codenest.backend.entity.User;
import com.codenest.backend.service.ProgressService;
import com.codenest.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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
    private final UserService userService;

    @GetMapping("/me")
    public List<ProgressDto> getMyProgress(@AuthenticationPrincipal Jwt jwt) {
        User user = userService.getOrCreateFromJwt(jwt);
        return progressService.findByUserId(user.getId());
    }

    @GetMapping("/me/{pathId}")
    public ProgressDto getMyPathProgress(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String pathId
    ) {
        User user = userService.getOrCreateFromJwt(jwt);
        return progressService.findByUserAndPath(user.getId(), pathId);
    }

    @PutMapping("/me/{pathId}")
    public ProgressDto saveMyPathProgress(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String pathId,
            @RequestBody SaveProgressRequest req
    ) {
        User user = userService.getOrCreateFromJwt(jwt);
        ProgressDto dto = new ProgressDto(
                user.getId(),
                pathId,
                req.startedLessons(),
                req.completedLessons(),
                req.completedProjects(),
                req.completedAssessments(),
                req.bookmarkedLessons(),
                req.quizScores(),
                req.lastLesson()
        );
        return progressService.saveProgress(dto);
    }
}