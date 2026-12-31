package com.example.search_engine.link;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LinkRepository
        extends JpaRepository<PageLink, Long> {

    @Modifying(flushAutomatically = true)
    @Query("""
        DELETE FROM PageLink l
        WHERE l.sourceDocument.id = :documentId
        """)
    void deleteLinksByDocumentId(
            @Param("documentId") Long documentId
    );
}