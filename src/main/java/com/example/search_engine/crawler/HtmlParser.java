package com.example.search_engine.crawler;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HtmlParser {

    public ParsedPage parse(String url, String html) {

        Document doc = Jsoup.parse(html, url);

        String title = doc.title();

        String description = doc
                .select("meta[name=description]")
                .attr("content");

        List<String> links = doc.select("a[href]")
                .stream()
                .map(link -> link.absUrl("href"))
                .filter(link -> link.startsWith("http://")
                        || link.startsWith("https://"))
                .distinct()
                .toList();

        doc.select(
                "script, style, nav, footer, noscript"
        ).remove();

        String content = doc.body().text();

        return new ParsedPage(
                url,
                title,
                content,
                description,
                links
        );
    }
}