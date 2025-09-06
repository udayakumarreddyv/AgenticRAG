package com.agenticrag.repository;

import com.agenticrag.entity.ChatMessage;
import com.agenticrag.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for ChatMessage entity operations.
 */
@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, UUID> {
    
    /**
     * Find messages by chat session ordered by creation time.
     */
    List<ChatMessage> findByChatSessionOrderByCreatedAtAsc(ChatSession chatSession);
    
    /**
     * Find messages by chat session ID ordered by creation time.
     */
    List<ChatMessage> findByChatSessionIdOrderByCreatedAtAsc(UUID sessionId);
    
    /**
     * Find recent messages by chat session.
     */
    @Query("SELECT cm FROM ChatMessage cm WHERE cm.chatSession = :session " +
           "ORDER BY cm.createdAt DESC")
    List<ChatMessage> findRecentMessagesBySession(@Param("session") ChatSession session, 
                                                 org.springframework.data.domain.Pageable pageable);
    
    /**
     * Count messages by chat session.
     */
    long countByChatSession(ChatSession chatSession);
    
    /**
     * Find messages by role in a session.
     */
    List<ChatMessage> findByChatSessionAndRoleOrderByCreatedAtAsc(ChatSession chatSession, 
                                                                 ChatMessage.MessageRole role);
}
