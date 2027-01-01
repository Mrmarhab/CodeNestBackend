package com.codenest.backend.repository;

import com.codenest.backend.entity.PlaygroundPreset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaygroundPresetRepository extends JpaRepository<PlaygroundPreset, String> {
    List<PlaygroundPreset> findAllByOrderBySortOrderAsc();
}
