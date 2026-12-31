
# Search Engine from Scratch

A search engine built from scratch using Java, Spring Boot, and PostgreSQL, focusing on information retrieval, web crawling, indexing, ranking algorithms, and backend system design.

The project implements core search engine functionality without relying on existing search platforms such as Elasticsearch or Apache Lucene.

## Current Features

- HTTP fetching using Java HttpClient.
- HTML parsing and hyperlink extraction using Jsoup.
- BFS-based web crawling.
- Basic URL normalization and deduplication.
- Persistent document storage using PostgreSQL.
- Database-backed URL frontier with restart recovery.
- Web graph construction through hyperlink relationships.
- Transactional consistency during crawl completion.
- Configurable crawling limits and same-origin restrictions.

## Technology Stack

| Component | Technology |
|---|---|
| Language | Java 21 |
| Backend | Spring Boot |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| HTTP Client | Java HttpClient |
| HTML Parser | Jsoup |
| Build Tool | Maven |
| Containerization | Docker |

## Current Architecture

```mermaid
flowchart TD
    A[Seed URL] --> B[Persistent URL Frontier]
    B --> C[Crawler Service]
    C --> D[HTTP Fetcher]
    D --> E[HTML Parser]
    E --> F[Document Storage]
    E --> G[Link Storage]
    E --> H[Discovered URLs]
    H --> B
    F --> I[(PostgreSQL)]
    G --> I
    B <--> I
```

## Database Design

| Table | Responsibility |
|---|---|
| documents | Stores crawled webpage content and metadata |
| url_frontier | Tracks discovered, pending, completed and failed URLs |
| links | Stores directed relationships between webpages |

## Project Structure

```text
src/main/java/com/searchengine/
├── crawler/
│   ├── HttpFetcher.java
│   ├── HtmlParser.java
│   ├── ParsedPage.java
│   ├── CrawlerService.java
│   └── frontier/
│       ├── CrawlStatus.java
│       ├── FrontierUrl.java
│       ├── FrontierRepository.java
│       └── FrontierService.java
├── document/
│   ├── Document.java
│   ├── DocumentRepository.java
│   └── DocumentService.java
├── link/
│   ├── PageLink.java
│   ├── LinkRepository.java
│   └── LinkService.java
└── SearchEngineApplication.java
```

## Getting Started

### Prerequisites

- Java 21
- Maven
- Docker Desktop

### Start PostgreSQL

```bash
docker run --name search-postgres -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=search_engine -p 127.0.0.1:5432:5432 -d postgres:17
```

Configure the database connection in `application.properties`.

### Run the Application

```bash
mvn spring-boot:run
```

The current crawler can be tested using the local HTML pages served by the Spring Boot application.

## Development Roadmap

### Phase 1 — Web Crawling

- [x] HTTP fetching
- [x] HTML parsing
- [x] BFS crawling
- [x] URL deduplication
- [x] Document persistence
- [x] Persistent URL frontier
- [x] Web graph storage
- [ ] Robots.txt compliance
- [ ] Per-host rate limiting
- [ ] Multithreaded crawling
- [ ] Atomic task claiming and worker leases
- [ ] Retry mechanisms

### Phase 2 — Indexing

- [ ] Text normalization
- [ ] Tokenization
- [ ] Stop word removal and stemming
- [ ] Custom inverted index
- [ ] Positional posting lists
- [ ] Persistent index storage

### Phase 3 — Search and Ranking

- [ ] Boolean query processing
- [ ] Phrase searching
- [ ] TF-IDF
- [ ] BM25 ranking
- [ ] PageRank
- [ ] Combined relevance scoring

### Phase 4 — API and Deployment

- [ ] Search REST API
- [ ] React frontend
- [ ] Crawler administration dashboard
- [ ] Performance benchmarking
- [ ] Docker Compose deployment

## Current Limitations

The crawler currently operates sequentially and is restricted to a single origin. Public web crawling will be expanded after implementing robots.txt compliance, rate limiting and additional URL safety checks.

## Project Objective

To understand how search engines work internally by implementing their fundamental components from scratch, with an emphasis on algorithms, concurrency, persistent storage, reliability and scalability.

## Project Status

Actively under development.
