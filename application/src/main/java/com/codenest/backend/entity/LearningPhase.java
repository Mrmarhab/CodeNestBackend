package com.codenest.backend.entity;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "learning_phases")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LearningPhase {

    @Id
    @Column(length = 100)
    private String id;

    @Column(name = "path_id", nullable = false, length = 50)
    private String pathId;

    @Column(name = "phase_number", nullable = false)
    private Integer phaseNumber;

    @Column(nullable = false, length = 60)
    private String slug;

    @Column(nullable = false, length = 160)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 30)
    private String difficulty;

    @Column(name = "estimated_duration", nullable = false, length = 40)
    private String estimatedDuration;

    @Column(name = "assessment_topic", nullable = false, columnDefinition = "TEXT")
    private String assessmentTopic;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "revision_notes", nullable = false, columnDefinition = "jsonb")
    private JsonNode revisionNotes;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "mini_project", columnDefinition = "jsonb")
    private JsonNode miniProject;
}
