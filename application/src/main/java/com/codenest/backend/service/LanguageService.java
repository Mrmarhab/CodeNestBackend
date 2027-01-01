package com.codenest.backend.service;

import com.codenest.backend.dto.LanguageDto;
import com.codenest.backend.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LanguageService {

    private final LanguageRepository languageRepository;

    public List<LanguageDto> findAll() {
        return languageRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(l -> new LanguageDto(
                        l.getId(),
                        l.getSymbol(),
                        l.getName(),
                        l.getLessonCount(),
                        l.getCategory(),
                        l.getSearchTerm(),
                        l.getBadgeClasses(),
                        l.getTutorialId()
                ))
                .toList();
    }
}
