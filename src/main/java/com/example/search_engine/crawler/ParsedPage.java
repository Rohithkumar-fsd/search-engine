package com.example.search_engine.crawler;

import java.util.List;

public record ParsedPage(
        String url,
        String title,
        String content,
        String description,
        List<String> links
) {}