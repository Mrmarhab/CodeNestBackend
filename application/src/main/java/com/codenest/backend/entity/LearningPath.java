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
@Table(name = "learning_paths")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LearningPath {

    @Id
    @Column(length = 50)
    private String id;

    @Column(nullable = false, unique = true, length = 50)
    private String slug;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(name = "short_title", nullable = false, length = 60)
    private String shortTitle;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "icon_key", nullable = false, length = 40)
    private String iconKey;

    @Column(name = "badge_classes", nullable = false, length = 180)
    private String badgeClasses;

    @Column(nullable = false, length = 20)
    private String accent;

    @Column(name = "difficulty_range", nullable = false, length = 60)
    private String difficultyRange;

    @Column(name = "estimated_duration", nullable = false, length = 40)
    private String estimatedDuration;

    @Column(name = "milestone_count", nullable = false)
    private Integer milestoneCount;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String introduction;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private JsonNode objectives;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private JsonNode prerequisites;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "final_project", nullable = false, columnDefinition = "jsonb")
    private JsonNode finalProject;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;
}
