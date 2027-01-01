package com.codenest.backend.repository;

import com.codenest.backend.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, String> {
    List<Article> findAllByOrderBySortOrderAsc();
}
