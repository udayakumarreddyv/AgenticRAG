package com.agenticrag.repository;

import com.agenticrag.entity.Document;
import com.agenticrag.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for Document entity operations.
 */
@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID> {
    
    /**
     * Find documents by user.
     */
    Page<Document> findByUser(User user, Pageable pageable);
    
    /**
     * Find documents by user and status.
     */
    List<Document> findByUserAndStatus(User user, Document.DocumentStatus status);
    
    /**
     * Find documents by status.
     */
    List<Document> findByStatus(Document.DocumentStatus status);
    
    /**
     * Search documents by filename containing text.
     */
    @Query("SELECT d FROM Document d WHERE d.user = :user AND " +
           "LOWER(d.originalFilename) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Document> searchByFilename(@Param("user") User user, 
                                   @Param("searchTerm") String searchTerm, 
                                   Pageable pageable);
    
    /**
     * Count documents by user and status.
     */
    long countByUserAndStatus(User user, Document.DocumentStatus status);
}
