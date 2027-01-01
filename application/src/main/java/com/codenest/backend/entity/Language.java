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
@Table(name = "languages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Language {

    @Id
    @Column(length = 50)
    private String id;

    @Column(nullable = false, length = 16)
    private String symbol;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(name = "lesson_count", nullable = false)
    private Integer lessonCount;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(name = "search_term", nullable = false, length = 80)
    private String searchTerm;

    @Column(name = "badge_classes", nullable = false, length = 180)
    private String badgeClasses;

    @Column(name = "tutorial_id", nullable = false, length = 100)
    private String tutorialId;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;
}
