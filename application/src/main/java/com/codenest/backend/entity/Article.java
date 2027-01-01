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
@Table(name = "articles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Article {

    @Id
    @Column(length = 100)
    private String id;

    @Column(nullable = false, length = 60)
    private String tag;

    @Column(name = "badge_classes", nullable = false, length = 180)
    private String badgeClasses;

    @Column(name = "read_time", nullable = false, length = 40)
    private String readTime;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String summary;

    @Column(nullable = false, length = 100)
    private String author;

    @Column(name = "published_date", nullable = false, length = 40)
    private String publishedDate;

    @Column(name = "banner_key", length = 60)
    private String bannerKey;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private JsonNode sections;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;
}
