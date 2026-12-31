package com.example.search_engine.document;

import com.example.search_engine.document.Document;
import com.example.search_engine.document.DocumentRepository;
import com.example.search_engine.crawler.ParsedPage;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class DocumentService {

    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Document saveDocument(ParsedPage page) {

        Document document = repository
                .findByUrl(page.url())
                .orElseGet(Document::new);

        document.setUrl(page.url());
        document.setTitle(page.title());
        document.setContent(page.content());
        document.setDescription(page.description());
        document.setCrawledAt(Instant.now());

        return repository.save(document);
    }
}