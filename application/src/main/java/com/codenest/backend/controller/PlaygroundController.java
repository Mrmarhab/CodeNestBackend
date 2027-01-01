package com.codenest.backend.controller;

import com.codenest.backend.dto.CheatSheetDto;
import com.codenest.backend.dto.PlaygroundPresetDto;
import com.codenest.backend.dto.PracticeChallengeDto;
import com.codenest.backend.service.PlaygroundService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PlaygroundController {

    private final PlaygroundService playgroundService;

    @GetMapping("/playgroundPresets")
    public List<PlaygroundPresetDto> getPlaygroundPresets() {
        return playgroundService.findAllPresets();
    }

    @GetMapping("/practiceChallenges")
    public List<PracticeChallengeDto> getPracticeChallenges() {
        return playgroundService.findAllChallenges();
    }

    @GetMapping("/cheatSheets")
    public List<CheatSheetDto> getCheatSheets() {
        return playgroundService.findAllCheatSheets();
    }
}
