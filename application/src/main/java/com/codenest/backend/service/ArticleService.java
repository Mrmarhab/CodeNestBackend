package com.codenest.backend.service;

import com.codenest.backend.common.ResourceNotFoundException;
import com.codenest.backend.dto.ArticleDto;
import com.codenest.backend.dto.ArticleSeriesDto;
import com.codenest.backend.entity.ArticleSeries;
import com.codenest.backend.repository.ArticleRepository;
import com.codenest.backend.repository.ArticleSeriesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final ArticleSeriesRepository articleSeriesRepository;

    public List<ArticleDto> findAllArticles() {
        return articleRepository.findAllByOrderBySortOrderAsc()
                .stream()
                .map(a -> new ArticleDto(
                        a.getId(),
                        a.getTag(),
                        a.getBadgeClasses(),
                        a.getReadTime(),
                        a.getTitle(),
                        a.getSummary(),
                        a.getAuthor(),
                        a.getPublishedDate(),
                        a.getBannerKey(),
                        a.getSections()
                ))
                .toList();
    }

    public Map<String, ArticleSeriesDto> findAllSeriesAsMap() {
        Map<String, ArticleSeriesDto> map = new LinkedHashMap<>();
        for (ArticleSeries s : articleSeriesRepository.findAll()) {
            map.put(s.getId(), toSeriesDto(s));
        }
        return map;
    }

    public ArticleSeriesDto findSeriesById(String id) {
        ArticleSeries s = articleSeriesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article series not found: " + id));
        return toSeriesDto(s);
    }

    private ArticleSeriesDto toSeriesDto(ArticleSeries s) {
        return new ArticleSeriesDto(
                s.getId(),
                s.getTitle(),
                s.getSubtitle(),
                s.getTag(),
                s.getBadgeClasses(),
                s.getChapters()
        );
    }
}
