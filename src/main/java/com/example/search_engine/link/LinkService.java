package com.example.search_engine.link;

import com.example.search_engine.link.LinkRepository;
import com.example.search_engine.document.Document;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LinkService {

    private final LinkRepository repository;

    public LinkService(LinkRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void saveLinks(
            Document document,
            List<String> urls) {

        repository.deleteLinksByDocumentId(
                document.getId()
        );

        for (String url : urls.stream().distinct().toList()) {

            PageLink link = new PageLink();

            link.setSourceDocument(document);
            link.setTargetUrl(url);

            repository.save(link);
        }
    }
}