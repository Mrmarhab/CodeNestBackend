package com.codenest.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "phase_lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhaseLesson {

    @Id
    @Column(length = 180)
    private String id;

    @Column(name = "phase_id", nullable = false, length = 100)
    private String phaseId;

    @Column(name = "path_id", nullable = false, length = 50)
    private String pathId;

    @Column(name = "phase_number", nullable = false)
    private Integer phaseNumber;

    @Column(name = "lesson_number", nullable = false)
    private Integer lessonNumber;

    @Column(nullable = false, length = 160)
    private String slug;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 30)
    private String duration;

    @Column(nullable = false, length = 30)
    private String difficulty;

    @Column(name = "has_full_content", nullable = false)
    private Boolean hasFullContent;
}
