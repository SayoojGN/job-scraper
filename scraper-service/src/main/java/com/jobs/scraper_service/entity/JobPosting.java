package com.jobs.scraper_service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_postings")
@Data
public class JobPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;

    @Column(name = "external_id")
    private String externalId;

    private String title;

    private String location;

    private String department;

    @Column(name = "employment_type")
    private String employmentType;

    @Column(name = "job_url", columnDefinition = "TEXT")
    private String jobUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "posted_at")
    private LocalDateTime postedAt;

    @Column(name = "scraped_at")
    private LocalDateTime scrapedAt;

    @Column(columnDefinition = "JSONB")
    private String rawData;  // store additional scraped fields as JSON
}
