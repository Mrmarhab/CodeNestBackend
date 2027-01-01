package com.codenest.backend.repository;

import com.codenest.backend.entity.CheatSheet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CheatSheetRepository extends JpaRepository<CheatSheet, String> {
    List<CheatSheet> findAllByOrderBySortOrderAsc();
}
