package com.codenest.backend.repository;

import com.codenest.backend.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LanguageRepository extends JpaRepository<Language, String> {
    List<Language> findAllByOrderBySortOrderAsc();
}
