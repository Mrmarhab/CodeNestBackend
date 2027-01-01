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
@Table(name = "practice_challenges")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PracticeChallenge {

    @Id
    @Column(length = 80)
    private String id;

    @Column(nullable = false, length = 160)
    private String title;

    @Column(nullable = false, length = 30)
    private String difficulty;

    @Column(nullable = false, length = 60)
    private String category;

    @Column(nullable = false, length = 30)
    private String language;

    @Column(nullable = false, length = 30)
    private String duration;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String prompt;

    @Column(name = "starter_code", nullable = false, columnDefinition = "TEXT")
    private String starterCode;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String hint;

    @Column(name = "expected_output_contains", nullable = false, length = 255)
    private String expectedOutputContains;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String solution;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;
}
