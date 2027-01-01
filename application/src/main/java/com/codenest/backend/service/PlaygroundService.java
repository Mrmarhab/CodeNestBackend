package com.codenest.backend.service;

import com.codenest.backend.dto.CheatSheetDto;
import com.codenest.backend.dto.PlaygroundPresetDto;
import com.codenest.backend.dto.PracticeChallengeDto;
import com.codenest.backend.repository.CheatSheetRepository;
import com.codenest.backend.repository.PlaygroundPresetRepository;
import com.codenest.backend.repository.PracticeChallengeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlaygroundService {

    private final PlaygroundPresetRepository presetRepository;
    private final PracticeChallengeRepository challengeRepository;
    private final CheatSheetRepository cheatSheetRepository;

    public List<PlaygroundPresetDto> findAllPresets() {
        return presetRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(p -> new PlaygroundPresetDto(
                        p.getId(),
                        p.getLabel(),
                        p.getFilename(),
                        p.getLanguage(),
                        p.getCode()
                ))
                .toList();
    }

    public List<PracticeChallengeDto> findAllChallenges() {
        return challengeRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(c -> new PracticeChallengeDto(
                        c.getId(),
                        c.getTitle(),
                        c.getDifficulty(),
                        c.getCategory(),
                        c.getLanguage(),
                        c.getDuration(),
                        c.getPrompt(),
                        c.getStarterCode(),
                        c.getHint(),
                        c.getExpectedOutputContains(),
                        c.getSolution()
                ))
                .toList();
    }

    public List<CheatSheetDto> findAllCheatSheets() {
        return cheatSheetRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(s -> new CheatSheetDto(
                        s.getId(),
                        s.getTitle(),
                        s.getLanguage(),
                        s.getDescription(),
                        s.getSnippet()
                ))
                .toList();
    }
}
