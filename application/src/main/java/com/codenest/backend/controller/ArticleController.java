package com.codenest.backend.controller;

import com.codenest.backend.dto.ArticleDto;
import com.codenest.backend.dto.ArticleSeriesDto;
import com.codenest.backend.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping("/articlesCatalog")
    public List<ArticleDto> getArticlesCatalog() {
        return articleService.findAllArticles();
    }

    @GetMapping("/articleSeries")
    public Map<String, ArticleSeriesDto> getArticleSeriesMap() {
        return articleService.findAllSeriesAsMap();
    }

    @GetMapping("/articleSeries/{id}")
    public ArticleSeriesDto getArticleSeriesById(@PathVariable String id) {
        return articleService.findSeriesById(id);
    }
}
