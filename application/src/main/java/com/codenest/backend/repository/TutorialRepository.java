package com.codenest.backend.repository;

import com.codenest.backend.entity.Tutorial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TutorialRepository extends JpaRepository<Tutorial, String> {
    List<Tutorial> findAllByOrderByCreatedOrderAsc();
}
