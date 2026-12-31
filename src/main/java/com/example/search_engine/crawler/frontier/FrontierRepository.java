package com.example.search_engine.crawler.frontier;

import com.example.search_engine.crawler.frontier.CrawlStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FrontierRepository
        extends JpaRepository<FrontierUrl, Long> {

    boolean existsByUrl(String url);

    Optional<FrontierUrl>
    findFirstByStatusOrderByIdAsc(CrawlStatus status);
}