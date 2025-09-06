package com.agenticrag.repository;

import com.agenticrag.entity.DocumentChunk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for DocumentChunk entity operations.
 */
@Repository
public interface DocumentChunkRepository extends JpaRepository<DocumentChunk, UUID> {
    
    /**
     * Find chunks by document.
     */
    List<DocumentChunk> findByDocumentIdOrderByChunkIndex(UUID documentId);
    
    /**
     * Find chunks with embeddings for similarity search.
     * This would typically use a vector similarity function in PostgreSQL with pgvector.
     */
    @Query(value = "SELECT * FROM document_chunks " +
                   "WHERE embedding IS NOT NULL " +
                   "ORDER BY embedding <-> CAST(:embedding AS vector) " +
                   "LIMIT :limit", nativeQuery = true)
    List<DocumentChunk> findSimilarChunks(@Param("embedding") String embedding, 
                                         @Param("limit") int limit);
    
    /**
     * Find chunks with embeddings above similarity threshold.
     */
    @Query(value = "SELECT * FROM document_chunks " +
                   "WHERE embedding IS NOT NULL " +
                   "AND 1 - (embedding <=> CAST(:embedding AS vector)) > :threshold " +
                   "ORDER BY embedding <-> CAST(:embedding AS vector) " +
                   "LIMIT :limit", nativeQuery = true)
    List<DocumentChunk> findSimilarChunksWithThreshold(@Param("embedding") String embedding,
                                                       @Param("threshold") double threshold,
                                                       @Param("limit") int limit);
    
    /**
     * Count chunks by document.
     */
    long countByDocumentId(UUID documentId);
}
