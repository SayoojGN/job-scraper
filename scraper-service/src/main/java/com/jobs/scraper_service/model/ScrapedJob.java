package com.jobs.scraper_service.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ScrapedJob {
    private String externalId;
    private String title;
    private String location;
    private String department;
    private String employmentType;
    private String jobUrl;
    private String description;
    private LocalDateTime postedAt;
    private Map<String, Object> rawData;
}
