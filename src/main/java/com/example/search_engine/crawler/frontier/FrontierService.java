package com.example.search_engine.crawler.frontier;

import com.example.search_engine.crawler.ParsedPage;
import com.example.search_engine.document.Document;
import com.example.search_engine.document.DocumentService;

import com.example.search_engine.link.LinkService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class FrontierService {

    private final FrontierRepository repository;
    private final DocumentService documentService;
    private final LinkService linkService;

    public FrontierService(
            FrontierRepository repository,
            DocumentService documentService, LinkService linkService) {

        this.repository = repository;
        this.documentService = documentService;
        this.linkService = linkService;
    }

    @Transactional
    public void enqueue(String url) {

        if (repository.existsByUrl(url)) {
            return;
        }

        FrontierUrl entry = new FrontierUrl();

        entry.setUrl(url);
        entry.setStatus(CrawlStatus.PENDING);
        entry.setDiscoveredAt(Instant.now());

        repository.save(entry);
    }

    public Optional<FrontierUrl> nextUrl() {

        return repository
                .findFirstByStatusOrderByIdAsc(
                        CrawlStatus.PENDING
                );
    }

    @Transactional
    public void complete(
            FrontierUrl entry,
            ParsedPage page,
            List<String> discoveredLinks) {

        Document document = documentService.saveDocument(page);
        linkService.saveLinks(document, discoveredLinks);

        for (String link : discoveredLinks) {
            enqueue(link);
        }

        entry.setStatus(CrawlStatus.COMPLETED);

        repository.save(entry);
    }

    @Transactional
    public void markFailed(FrontierUrl entry) {

        entry.setStatus(CrawlStatus.FAILED);

        repository.save(entry);
    }
}