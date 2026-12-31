package com.example.search_engine.crawler;

import com.example.search_engine.crawler.frontier.FrontierService;
import com.example.search_engine.crawler.frontier.FrontierUrl;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.util.*;

@Service
public class CrawlerService {

    private final HttpFetcher fetcher;
    private final HtmlParser parser;
    private final FrontierService frontierService;

    public CrawlerService(
            HttpFetcher fetcher,
            HtmlParser parser,
            FrontierService frontierService) {

        this.fetcher = fetcher;
        this.parser = parser;
        this.frontierService = frontierService;
    }

    public void crawl(String seedUrl, int maxPages) {

        String seed = normalize(seedUrl);

        URI origin = URI.create(seed);

        frontierService.enqueue(seed);

        int count = 0;

        while (count < maxPages) {

            Optional<FrontierUrl> next =
                    frontierService.nextUrl();

            if (next.isEmpty()) {
                break;
            }

            FrontierUrl entry = next.get();

            String url = entry.getUrl();

            if (!sameOrigin(origin, url)) {
                System.out.println("Pending URL outside crawl scope");
                break;
            }

            count++;

            try {

                System.out.println("Crawling: " + url);

                String html = fetcher.fetch(url);

                ParsedPage page = parser.parse(url, html);

                List<String> discoveredLinks = new ArrayList<>();

                for (String link : page.links()) {

                    try {

                        String normalized = normalize(link);

                        if (sameOrigin(origin, normalized)) {
                            discoveredLinks.add(normalized);
                        }

                    } catch (IllegalArgumentException ignored) {
                        // Skip invalid URLs
                    }
                }

                frontierService.complete(
                        entry,
                        page,
                        discoveredLinks
                );

                System.out.println("Completed: " + url);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;

            } catch (IOException e) {

                frontierService.markFailed(entry);

                System.out.println("Failed: " + url);
            }
        }

        System.out.println("URLs attempted: " + count);
    }

    private String normalize(String url) {

        return URI.create(url.split("#", 2)[0])
                .normalize()
                .toString();
    }

    private boolean sameOrigin(URI seed, String url) {

        URI target = URI.create(url);

        return Objects.equals(seed.getHost(), target.getHost())
                && Objects.equals(seed.getScheme(), target.getScheme())
                && seed.getPort() == target.getPort();
    }
}