package com.codenest.backend.controller;

import com.codenest.backend.dto.LanguageDto;
import com.codenest.backend.service.LanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class LanguageController {

    private final LanguageService languageService;

    @GetMapping("/languages")
    public List<LanguageDto> getLanguages() {
        return languageService.findAll();
    }
}
