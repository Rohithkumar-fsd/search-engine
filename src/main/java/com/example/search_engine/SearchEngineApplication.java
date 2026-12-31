package com.example.search_engine;

import com.example.search_engine.crawler.CrawlerService;
import com.example.search_engine.crawler.HtmlParser;
import com.example.search_engine.crawler.HttpFetcher;
import com.example.search_engine.crawler.ParsedPage;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SearchEngineApplication {

	public static void main(String[] args) {
        SpringApplication.run(SearchEngineApplication.class, args);
	}
//    @Bean
//    CommandLineRunner testCrawler(
//            HttpFetcher fetcher,
//            HtmlParser parser) {
//
//        return args -> {
//
//            String url = "https://example.com";
//
//            String html = fetcher.fetch(url);
//
//            ParsedPage page = parser.parse(url, html);
//
//            System.out.println("URL: " + page.url());
//            System.out.println("TITLE: " + page.title());
//            System.out.println("CONTENT: " + page.content());
//            System.out.println("DESCRIPTION: " + page.description());
//
//            System.out.println("LINKS:");
//
//            for (String link : page.links()) {
//                System.out.println(link);
//            }
//        };
//    }
    @Bean
    CommandLineRunner testCrawler(CrawlerService crawler) {

        return args -> {

            crawler.crawl(
                    "http://localhost:8080/home.html",
                    1
            );
        };
    }

}
