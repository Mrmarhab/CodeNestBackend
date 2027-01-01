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
@Table(name = "tutorials")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tutorial {

    @Id
    @Column(length = 100)
    private String id;

    @Column(nullable = false, unique = true, length = 100)
    private String slug;

    @Column(nullable = false, length = 160)
    private String title;

    @Column(name = "short_tag", nullable = false, length = 40)
    private String shortTag;

    @Column(name = "short_tag_color", nullable = false, length = 100)
    private String shortTagColor;

    @Column(nullable = false, length = 30)
    private String difficulty;

    @Column(nullable = false, length = 40)
    private String category;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "full_description", nullable = false, columnDefinition = "TEXT")
    private String fullDescription;

    @Column(name = "lesson_count", nullable = false)
    private Integer lessonCount;

    @Column(nullable = false, length = 40)
    private String duration;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false)
    private Integer popularity;

    @Column(name = "created_order", nullable = false)
    private Integer createdOrder;

    @Column(nullable = false)
    private Boolean featured;

    @Column(name = "artwork_key", nullable = false, length = 30)
    private String artworkKey;

    @Column(name = "default_lesson_id", nullable = false, length = 100)
    private String defaultLessonId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private JsonNode chapters;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private JsonNode lessons;
}
