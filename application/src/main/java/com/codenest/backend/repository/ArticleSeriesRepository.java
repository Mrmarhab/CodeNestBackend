package com.codenest.backend.repository;

import com.codenest.backend.entity.ArticleSeries;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleSeriesRepository extends JpaRepository<ArticleSeries, String> {
}
