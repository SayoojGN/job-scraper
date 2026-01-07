package com.jobs.scraper_service.scraper.impl;

import com.jobs.scraper_service.model.ScrapedJob;
import com.jobs.scraper_service.scraper.JobScraper;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class FakeJobsScraper implements JobScraper {

    private static final String URL = "https://realpython.github.io/fake-jobs/";

    @Override
    public List<ScrapedJob> scrape(String location) throws Exception {

        List<ScrapedJob> results = new ArrayList<>();

        Document doc = Jsoup.connect(URL).get();

        Elements jobs = doc.select(".card-content");

        for (Element job : jobs) {

            ScrapedJob sj = new ScrapedJob();

            String title = job.select("h2.title").text();
            String companyName = job.select("h3.company").text();
            String jobLocation = job.select("p.location").text();
            String desc = job.select("div.description").text();
            String applyLink = job.select("a.card-footer-item").attr("href");

            // external ID example
            String externalId = UUID.randomUUID().toString();

            sj.setExternalId(externalId);
            sj.setTitle(title);
            sj.setLocation(jobLocation);
            sj.setDepartment(companyName);
            sj.setEmploymentType("Unknown");
            sj.setJobUrl(applyLink);
            sj.setDescription(desc);
            sj.setPostedAt(null);

            Map<String, Object> extra = new HashMap<>();
            extra.put("company", companyName);
            sj.setRawData(extra);

            results.add(sj);
        }

        return results;
    }
}
