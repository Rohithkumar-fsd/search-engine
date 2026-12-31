package com.example.search_engine.link;

import com.example.search_engine.document.Document;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "links",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"source_document_id", "target_url"}
        )
)
@Getter
@Setter
@NoArgsConstructor
public class PageLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "source_document_id")
    private Document sourceDocument;

    @Column(name = "target_url", nullable = false,
            columnDefinition = "TEXT")
    private String targetUrl;
}