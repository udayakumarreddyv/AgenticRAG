package com.agenticrag.repository;

import com.agenticrag.entity.ChatSession;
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
 * Repository interface for ChatSession entity operations.
 */
@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, UUID> {
    
    /**
     * Find chat sessions by user.
     */
    Page<ChatSession> findByUserOrderByUpdatedAtDesc(User user, Pageable pageable);
    
    /**
     * Find recent chat sessions by user.
     */
    @Query("SELECT cs FROM ChatSession cs WHERE cs.user = :user " +
           "ORDER BY cs.updatedAt DESC")
    List<ChatSession> findRecentSessionsByUser(@Param("user") User user, Pageable pageable);
    
    /**
     * Search chat sessions by title.
     */
    @Query("SELECT cs FROM ChatSession cs WHERE cs.user = :user AND " +
           "LOWER(cs.title) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<ChatSession> searchByTitle(@Param("user") User user, 
                                   @Param("searchTerm") String searchTerm, 
                                   Pageable pageable);
    
    /**
     * Count sessions by user.
     */
    long countByUser(User user);
}
