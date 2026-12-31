package com.example.search_engine.crawler.frontier;

import com.example.search_engine.crawler.frontier.CrawlStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "url_frontier")
@Getter
@Setter
@NoArgsConstructor
public class FrontierUrl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true,
            columnDefinition = "TEXT")
    private String url;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CrawlStatus status;

    private Instant discoveredAt;
}