package com.jobs.scraper_service.controller;

import com.jobs.scraper_service.model.ScrapedJob;
import com.jobs.scraper_service.scraper.impl.FakeJobsScraper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scrape")
public class ScraperController {

    private final FakeJobsScraper scraper;

    public ScraperController(FakeJobsScraper scraper) {
        this.scraper = scraper;
    }

    @GetMapping("/test")
    public List<ScrapedJob> testScrape() throws Exception {
        return scraper.scrape("any");
    }
}
