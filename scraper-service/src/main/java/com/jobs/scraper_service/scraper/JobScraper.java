package com.jobs.scraper_service.scraper;

import com.jobs.scraper_service.model.ScrapedJob;
import java.util.List;

public interface JobScraper {
    List<ScrapedJob> scrape(String location) throws Exception;
}
