package com.codenest.backend.repository;

import com.codenest.backend.entity.YouTubeCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface YouTubeCourseRepository extends JpaRepository<YouTubeCourse, String> {
    List<YouTubeCourse> findAllByOrderBySortOrderAsc();
}
