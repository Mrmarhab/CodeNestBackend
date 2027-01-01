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
@Table(name = "youtube_courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class YouTubeCourse {

    @Id
    @Column(length = 80)
    private String id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, length = 30)
    private String tag;

    @Column(name = "accent_class", nullable = false, length = 80)
    private String accentClass;

    @Column(name = "badge_classes", nullable = false, length = 180)
    private String badgeClasses;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 120)
    private String instructor;

    @Column(nullable = false, length = 40)
    private String duration;

    @Column(name = "youtube_url", nullable = false, columnDefinition = "TEXT")
    private String youtubeUrl;

    @Column(name = "tutorial_id", length = 100)
    private String tutorialId;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;
}
