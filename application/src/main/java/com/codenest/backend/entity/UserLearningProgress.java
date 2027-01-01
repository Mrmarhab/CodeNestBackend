package com.codenest.backend.entity;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;

@Entity
@Table(
        name = "user_learning_progress",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "path_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserLearningProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "path_id", nullable = false, length = 50)
    private String pathId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "started_lessons", nullable = false, columnDefinition = "jsonb")
    private JsonNode startedLessons;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "completed_lessons", nullable = false, columnDefinition = "jsonb")
    private JsonNode completedLessons;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "completed_projects", nullable = false, columnDefinition = "jsonb")
    private JsonNode completedProjects;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "completed_assessments", nullable = false, columnDefinition = "jsonb")
    private JsonNode completedAssessments;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "bookmarked_lessons", nullable = false, columnDefinition = "jsonb")
    private JsonNode bookmarkedLessons;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "quiz_scores", nullable = false, columnDefinition = "jsonb")
    private JsonNode quizScores;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "last_lesson", columnDefinition = "jsonb")
    private JsonNode lastLesson;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
