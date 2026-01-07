package com.jobs.scraper_service.repository;

import com.jobs.scraper_service.entity.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {

    Optional<JobPosting> findByExternalIdAndCompany(String externalId, String company);
}
